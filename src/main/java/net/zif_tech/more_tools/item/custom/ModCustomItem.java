package net.zif_tech.more_tools.item.custom;

import net.fabricmc.fabric.api.event.player.AttackBlockCallback;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

public final class ModCustomItem {
    private static final Map<UUID, PendingBreak> PENDING_BREAKS = new ConcurrentHashMap<>();
    private static final ThreadLocal<Boolean> BREAKING_AREA = ThreadLocal.withInitial(() -> false);

    public static void initialize() {
        AttackBlockCallback.EVENT.register((player, level, hand, pos, face) -> {
            onLeftClickBlock(player, level, hand, pos, face);
            return InteractionResult.PASS;
        });

        PlayerBlockBreakEvents.BEFORE.register((level, player, pos, state, blockEntity) -> {
            if (player instanceof ServerPlayer serverPlayer) {
                onBlockBreak(serverPlayer, pos, state);
            }
            return true;
        });

        ServerPlayConnectionEvents.DISCONNECT.register((handler, server) ->
            PENDING_BREAKS.remove(handler.player.getUUID())
        );
    }

    private static void onBlockBreak(ServerPlayer player, BlockPos pos, BlockState initialState) {
        if (BREAKING_AREA.get()) return;

        PendingBreak pending = PENDING_BREAKS.remove(player.getUUID());
        if (pending == null || player.isShiftKeyDown() || !pending.pos().equals(pos)) return;

        ItemStack initial = player.getMainHandItem();
        if (!(initial.getItem() instanceof ModAreaToolItem tool) || !tool.shouldBreakArea()
            || !(initial.getItem() instanceof DiggerItem digger)) return;

        if (!digger.isCorrectToolForDrops(initial, initialState)) return;

        List<BlockPos> positions = tool.getAreaPositions(pos, pending.face(), initial);
        BREAKING_AREA.set(true);
        try {
            for (BlockPos areaPos : positions) {
                if (areaPos.equals(pos)) continue;
                ItemStack stack = player.getMainHandItem();
                if (stack.isEmpty() || stack.getItem() != initial.getItem()) break;

                BlockState state = player.level().getBlockState(areaPos);
                if (!state.isAir() && digger.isCorrectToolForDrops(stack, state)) {
                    player.gameMode.destroyBlock(areaPos);
                }
            }
        } finally {
            BREAKING_AREA.remove();
        }
    }

    public static InteractionResult useArea(
        UseOnContext context,
        Function<UseOnContext, InteractionResult> action
    ) {
        ItemStack stack = context.getItemInHand();
        if (!(stack.getItem() instanceof ModAreaToolItem tool) || !tool.shouldUseArea()) {
            return action.apply(context);
        }

        List<BlockPos> positions = tool.getAreaPositions(
            context.getClickedPos(), context.getClickedFace(), stack
        );
        boolean used = false;

        for (BlockPos pos : positions) {
            BlockHitResult hit = new BlockHitResult(
                Vec3.atCenterOf(pos), context.getClickedFace(), pos, false
            );
            InteractionResult result = action.apply(
                new UseOnContext(context.getPlayer(), context.getHand(), hit)
            );
            used |= result.consumesAction();
        }

        return used
            ? InteractionResult.sidedSuccess(context.getLevel().isClientSide())
            : InteractionResult.PASS;
    }

    private static void onLeftClickBlock(
        Player player,
        Level level,
        InteractionHand hand,
        BlockPos pos,
        Direction face
    ) {
        if (level.isClientSide() || hand != InteractionHand.MAIN_HAND) return;

        UUID id = player.getUUID();
        ItemStack stack = player.getMainHandItem();

        if (player.isShiftKeyDown() || !(stack.getItem() instanceof ModAreaToolItem tool)
            || !tool.shouldBreakArea()) {
            PENDING_BREAKS.remove(id);
            return;
        }

        PENDING_BREAKS.put(id, new PendingBreak(pos.immutable(), face));
    }

    private record PendingBreak(BlockPos pos, Direction face) {
    }

    private ModCustomItem() {
    }
}
