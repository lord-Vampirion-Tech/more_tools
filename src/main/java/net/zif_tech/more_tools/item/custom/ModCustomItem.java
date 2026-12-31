package net.zif_tech.more_tools.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.level.BlockEvent;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

public final class ModCustomItem {
    private static final Map<UUID, PendingBreak> PENDING_BREAKS = new ConcurrentHashMap<>();
    private static final ThreadLocal<Boolean> BREAKING_AREA = ThreadLocal.withInitial(() -> false);

    public static void onBlockBreak(BlockEvent.BreakEvent event) {
        if (BREAKING_AREA.get() || !(event.getPlayer() instanceof ServerPlayer player)) return;
        PendingBreak pending = PENDING_BREAKS.remove(player.getUUID());
        if (pending == null || player.isShiftKeyDown() || event.isCanceled() || !pending.pos().equals(event.getPos())) return;

        ItemStack initial = player.getMainHandItem();
        if (!(initial.getItem() instanceof ModAreaToolItem tool) || !tool.shouldBreakArea()
            || !(initial.getItem() instanceof DiggerItem digger)) return;

        BlockState initialState = player.level().getBlockState(event.getPos());
        if (!digger.isCorrectToolForDrops(initial, initialState)) return;

        List<BlockPos> positions = tool.getAreaPositions(event.getPos(), pending.face(), initial);
        BREAKING_AREA.set(true);
        try {
            for (BlockPos pos : positions) {
                if (pos.equals(event.getPos())) continue;
                ItemStack stack = player.getMainHandItem();
                if (stack.isEmpty() || stack.getItem() != initial.getItem()) break;
                BlockState state = player.level().getBlockState(pos);
                if (!state.isAir() && digger.isCorrectToolForDrops(stack, state)) {
                    player.gameMode.destroyBlock(pos);
                }
            }
        } finally {
            BREAKING_AREA.remove();
        }
    }

    public static InteractionResult useArea(UseOnContext context, Function<UseOnContext, InteractionResult> action) {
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

        return used ? InteractionResult.sidedSuccess(context.getLevel().isClientSide()) : InteractionResult.PASS;
    }

    public static void onLeftClickBlock(PlayerInteractEvent.LeftClickBlock event) {
        if (event.getLevel().isClientSide() || event.getHand() != InteractionHand.MAIN_HAND) return;
        UUID id = event.getEntity().getUUID();
        ItemStack stack = event.getEntity().getMainHandItem();

        if (event.getEntity().isShiftKeyDown() || !(stack.getItem() instanceof ModAreaToolItem tool)
            || !tool.shouldBreakArea()) {
            PENDING_BREAKS.remove(id);
            return;
        }
        PENDING_BREAKS.put(id, new PendingBreak(event.getPos().immutable(), event.getFace()));
    }

    public static void onPlayerLogout(PlayerEvent.PlayerLoggedOutEvent event) {
        PENDING_BREAKS.remove(event.getEntity().getUUID());
    }

    private record PendingBreak(BlockPos pos, Direction face) {
    }

    private ModCustomItem() {
    }
}
