package net.zif_tech.more_tools.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.level.BlockEvent;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public final class ModCustomItem {

    private static final Map<UUID, PendingBreak> PENDING_BREAKS = new ConcurrentHashMap<>();
    private static final ThreadLocal<Boolean> BREAKING_AREA = ThreadLocal.withInitial(() -> false);

    public static void onLeftClickBlock(PlayerInteractEvent.LeftClickBlock event) {
        if (event.getLevel().isClientSide()
                || event.getHand() != InteractionHand.MAIN_HAND) {
            return;
        }

        PENDING_BREAKS.put(event.getEntity().getUUID(),
                new PendingBreak(event.getPos().immutable(), event.getFace()));
    }

    public static void onBlockBreak(BlockEvent.BreakEvent event) {
        if (BREAKING_AREA.get() || !(event.getPlayer() instanceof ServerPlayer player)
                || player.isShiftKeyDown()) {
            return;
        }

        PendingBreak pending = PENDING_BREAKS.remove(player.getUUID());
        if (pending == null || !pending.pos().equals(event.getPos())) {
            return;
        }

        ItemStack stack = player.getMainHandItem();
        if (!(stack.getItem() instanceof ModHammerItem hammer)) {
            return;
        }

        Direction face = pending.face();
        int size = hammer.getSize(stack);
        int deep = hammer.getDeep(stack);
        BlockPos origin = event.getPos();
        BlockPos center = face.getAxis() == Direction.Axis.Y ? origin : origin.above();

        Direction left = getLeft(face);
        Direction up = face.getAxis() == Direction.Axis.Y ? Direction.NORTH : Direction.UP;
        Direction right = left.getOpposite();
        Direction down = up.getOpposite();
        Direction forward = face.getOpposite();

        ArrayDeque<Offset> queue = new ArrayDeque<>();
        Set<Offset> visited = new HashSet<>();
        Offset start = face.getAxis() == Direction.Axis.Y
                ? new Offset(0, 0, 0)
                : new Offset(0, -1, 0);

        queue.add(start);
        visited.add(start);

        BREAKING_AREA.set(true);
        try {
            while (!queue.isEmpty() && !stack.isEmpty() && stack.getItem() == hammer) {
                Offset current = queue.removeFirst();

                if (!current.equals(start)) {
                    BlockPos target = center.relative(left, current.left())
                            .relative(up, current.up())
                            .relative(forward, current.depth());

                    destroyBlock(player, hammer, stack, target);
                }

                add(queue, visited, current.move(1, 0, 0), size, deep);
                add(queue, visited, current.move(0, 1, 0), size, deep);
                add(queue, visited, current.move(-1, 0, 0), size, deep);
                add(queue, visited, current.move(0, -1, 0), size, deep);
                add(queue, visited, current.move(0, 0, 1), size, deep);
            }
        } finally {
            BREAKING_AREA.set(false);
        }
    }

    private static Direction getLeft(Direction face) {
        return switch (face) {
            case NORTH -> Direction.WEST;
            case SOUTH -> Direction.EAST;
            case EAST -> Direction.NORTH;
            case WEST -> Direction.SOUTH;
            case UP, DOWN -> Direction.WEST;
        };
    }

    private static void add(ArrayDeque<Offset> queue, Set<Offset> visited,
                            Offset offset, int size, int deep) {
        if (Math.abs(offset.left()) <= size
                && Math.abs(offset.up()) <= size
                && offset.depth() >= 0 && offset.depth() <= deep
                && visited.add(offset)) {
            queue.addLast(offset);
        }
    }

    private static void destroyBlock(ServerPlayer player, ModHammerItem hammer,
                                     ItemStack stack, BlockPos pos) {
        BlockState state = player.level().getBlockState(pos);
        if (!state.isAir() && hammer.isCorrectToolForDrops(stack, state)) {
            player.gameMode.destroyBlock(pos);
        }
    }

    private record PendingBreak(BlockPos pos, Direction face) {
    }

    private record Offset(int left, int up, int depth) {
        private Offset move(int left, int up, int depth) {
            return new Offset(this.left + left, this.up + up, this.depth + depth);
        }
    }

    private ModCustomItem() {
    }
}
