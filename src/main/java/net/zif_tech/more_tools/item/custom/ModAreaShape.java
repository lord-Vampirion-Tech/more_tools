package net.zif_tech.more_tools.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

import java.util.ArrayList;
import java.util.List;

public final class ModAreaShape {
    public static List<BlockPos> get(BlockPos origin, Direction face, int size, int deep) {
        int radius = Math.max(0, size);
        int depth = Math.max(0, deep);
        boolean side = face.getAxis() != Direction.Axis.Y;
        BlockPos center = side && radius > 0 ? origin.above(radius - 1) : origin;
        Direction left = getLeft(face);
        Direction up = side ? Direction.UP : Direction.NORTH;
        Direction forward = face.getOpposite();

        List<BlockPos> positions = new ArrayList<>((radius * 2 + 1) * (radius * 2 + 1) * (depth + 1));
        for (int l = -radius; l <= radius; l++) {
            for (int u = -radius; u <= radius; u++) {
                for (int d = 0; d <= depth; d++) {
                    positions.add(center.relative(left, l).relative(up, u).relative(forward, d).immutable());
                }
            }
        }
        return positions;
    }

    /**
     * Hoe area is always a horizontal XZ plane centered on the clicked block.
     * The depth follows the vertical face when one was clicked; side clicks
     * behave like an UP-face interaction and extend downwards.
     */
    public static List<BlockPos> getHoe(BlockPos origin, Direction face, int size, int deep) {
        int radius = Math.max(0, size);
        int depth = Math.max(0, deep);
        int verticalStep = face == Direction.DOWN ? 1 : -1;
        List<BlockPos> positions = new ArrayList<>((radius * 2 + 1) * (radius * 2 + 1) * (depth + 1));

        for (int x = -radius; x <= radius; x++) {
            for (int z = -radius; z <= radius; z++) {
                for (int d = 0; d <= depth; d++) {
                    positions.add(origin.offset(x, verticalStep * d, z).immutable());
                }
            }
        }
        return positions;
    }

    private static Direction getLeft(Direction face) {
        return switch (face) {
            case NORTH, UP, DOWN -> Direction.WEST;
            case SOUTH -> Direction.EAST;
            case EAST -> Direction.NORTH;
            case WEST -> Direction.SOUTH;
        };
    }

    private ModAreaShape() {
    }
}
