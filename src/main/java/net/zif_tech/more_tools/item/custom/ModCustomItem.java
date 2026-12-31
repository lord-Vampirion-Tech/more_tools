package net.zif_tech.more_tools.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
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

        UUID playerId = event.getEntity().getUUID();
        if (event.getEntity().isShiftKeyDown()
                || !(event.getEntity().getMainHandItem().getItem() instanceof ModHammerItem)) {
            PENDING_BREAKS.remove(playerId);
            return;
        }

        PENDING_BREAKS.put(playerId,
                new PendingBreak(event.getPos().immutable(), event.getFace()));
    }

    public static void onPlayerLogout(PlayerEvent.PlayerLoggedOutEvent event) {
        PENDING_BREAKS.remove(event.getEntity().getUUID());
    }

    public static void onBlockBreak(BlockEvent.BreakEvent event) {
        if (BREAKING_AREA.get() || !(event.getPlayer() instanceof ServerPlayer player)) {
            return;
        }

        PendingBreak pending = PENDING_BREAKS.remove(player.getUUID());
        if (pending == null || player.isShiftKeyDown() || event.isCanceled()
                || pending.face() == null || !pending.pos().equals(event.getPos())) {
            return;
        }

        ItemStack initialStack = player.getMainHandItem();
        if (!(initialStack.getItem() instanceof ModHammerItem hammer)) {
            return;
        }

        int size = Math.max(0, hammer.getSize(initialStack));
        int deep = Math.max(0, hammer.getDeep(initialStack));
        Direction face = pending.face();

        boolean horizontalFace = face.getAxis() != Direction.Axis.Y;
        // For side mining, keep the reference row one block above the lower edge.
        BlockPos center = horizontalFace && size > 0
                ? event.getPos().below(size - 1)
                : event.getPos();

        Direction left = getLeft(face);
        Direction up = horizontalFace ? Direction.UP : Direction.NORTH;
        Direction forward = face.getOpposite();

        Offset start = horizontalFace && size > 0
                ? new Offset(0, size - 1, 0)
                : new Offset(0, 0, 0);

        ArrayDeque<Offset> queue = new ArrayDeque<>();
        Set<Offset> visited = new HashSet<>();
        queue.addLast(start);
        visited.add(start);

        BREAKING_AREA.set(true);
        try {
            while (!queue.isEmpty()) {
                ItemStack stack = player.getMainHandItem();
                if (stack.isEmpty() || stack.getItem() != hammer) {
                    break;
                }

                Offset current = queue.removeFirst();
                if (!current.equals(start)) {
                    BlockPos target = center.relative(left, current.left())
                            .relative(up, current.up())
                            .relative(forward, current.depth());

                    destroyBlock(player, hammer, stack, target);
                }

                // Preserve the requested BFS order: left, up, right, down, then forward.
                add(queue, visited, current.move(1, 0, 0), size, deep, horizontalFace);
                add(queue, visited, current.move(0, 1, 0), size, deep, horizontalFace);
                add(queue, visited, current.move(-1, 0, 0), size, deep, horizontalFace);
                add(queue, visited, current.move(0, -1, 0), size, deep, horizontalFace);
                add(queue, visited, current.move(0, 0, 1), size, deep, horizontalFace);
            }
        } finally {
            BREAKING_AREA.remove();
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
                            Offset offset, int size, int deep, boolean horizontalFace) {
        int minUp = horizontalFace && size > 0 ? -1 : -size;
        int maxUp = horizontalFace && size > 0 ? size * 2 - 1 : size;

        if (Math.abs(offset.left()) <= size
                && offset.up() >= minUp && offset.up() <= maxUp
                && offset.depth() >= 0
                && offset.depth() <= deep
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
