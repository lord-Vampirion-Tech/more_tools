package net.zif_tech.more_tools.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.event.level.BlockEvent;

public final class ModCustomItem {

    private static final ThreadLocal<Boolean> BREAKING_AREA =
            ThreadLocal.withInitial(() -> false);

    public static void onBlockBreak(BlockEvent.BreakEvent event) {
        if (BREAKING_AREA.get()
                || !(event.getPlayer() instanceof ServerPlayer player)
                || player.isShiftKeyDown()) {
            return;
        }

        ItemStack stack = player.getMainHandItem();
        if (!(stack.getItem() instanceof ModHammerItem hammer)) {
            return;
        }

        BlockPos origin = event.getPos();
        Direction face = player.getDirection();
        int size = hammer.getSize(stack);
        int deep = hammer.getDeep(stack);

        if (face.getAxis() != Direction.Axis.Y) {
            origin = origin.above();
        }

        BREAKING_AREA.set(true);
        try {
            BlockPos.MutableBlockPos target = new BlockPos.MutableBlockPos();

            if (face.getAxis() == Direction.Axis.Y) {
                int depthDirection = face == Direction.UP ? -1 : 1;
                for (int x = -size; x <= size; x++) {
                    for (int z = -size; z <= size; z++) {
                        for (int depth = 0; depth <= deep; depth++) {
                            if (x == 0 && z == 0 && depth == 0) continue;
                            target.set(origin.getX() + x, origin.getY() + depth * depthDirection,
                                    origin.getZ() + z);
                            destroyBlock(player, hammer, stack, target);
                        }
                    }
                }
                return;
            }

            if (face.getAxis() == Direction.Axis.Z) {
                int depthDirection = face == Direction.NORTH ? 1 : -1;
                for (int x = -size; x <= size; x++) {
                    for (int y = -size; y <= size; y++) {
                        for (int depth = 0; depth <= deep; depth++) {
                            if (x == 0 && y == 0 && depth == 0) continue;
                            target.set(origin.getX() + x, origin.getY() + y,
                                    origin.getZ() + depth * depthDirection);
                            destroyBlock(player, hammer, stack, target);
                        }
                    }
                }
                return;
            }

            int depthDirection = face == Direction.WEST ? 1 : -1;
            for (int y = -size; y <= size; y++) {
                for (int z = -size; z <= size; z++) {
                    for (int depth = 0; depth <= deep; depth++) {
                        if (y == 0 && z == 0 && depth == 0) continue;
                        target.set(origin.getX() + depth * depthDirection, origin.getY() + y,
                                origin.getZ() + z);
                        destroyBlock(player, hammer, stack, target);
                    }
                }
            }
        } finally {
            BREAKING_AREA.set(false);
        }
    }

    private static void destroyBlock(ServerPlayer player, ModHammerItem hammer,
                                     ItemStack stack, BlockPos pos) {
        BlockState state = player.level().getBlockState(pos);
        if (!state.isAir() && hammer.isCorrectToolForDrops(stack, state)) {
            player.gameMode.destroyBlock(pos);
        }
    }

    private ModCustomItem() {
    }
}
