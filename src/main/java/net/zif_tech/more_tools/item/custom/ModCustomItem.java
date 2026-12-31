package net.zif_tech.more_tools.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import java.util.HashSet;
import java.util.Set;

public final class ModCustomItem {

    private static final Set<BlockPos> BREAKING_BLOCKS = new HashSet<>();

    public static void onBlockBreak(PlayerInteractEvent.LeftClickBlock event) {
        if (event.getLevel().isClientSide()
                || event.getHand() != InteractionHand.MAIN_HAND
                || !(event.getEntity() instanceof ServerPlayer player)
                || player.isShiftKeyDown()
                || !(player.getMainHandItem().getItem() instanceof ModHammerItem hammer)) {
            return;
        }

        BlockPos origin = event.getPos();
        Direction face = event.getFace();

        for (BlockPos target : getBlocksToBeDestroyed(origin, face, hammer.getSize(player.getMainHandItem()), hammer.getDeep(player.getMainHandItem()))) {
            if (target.equals(origin) || !BREAKING_BLOCKS.add(target.immutable())) {
                continue;
            }

            try {
                BlockState state = player.level().getBlockState(target);

                if (!state.isAir() && hammer.isCorrectToolForDrops(state)) {
                    player.gameMode.destroyBlock(target);
                }
            } finally {
                BREAKING_BLOCKS.remove(target);
            }
        }
    }

    private static Set<BlockPos> getBlocksToBeDestroyed(
            BlockPos origin,
            Direction face,
            int size,
            int deep
    ) {
        Set<BlockPos> positions = new HashSet<>();

        if (face.getAxis() == Direction.Axis.Y) {
            for (int x = -size; x <= size; x++) {
                for (int z = -size; z <= size; z++) {
                    for (int y = 0; y <= deep; y++) {
                        positions.add(origin.offset(x, face == Direction.UP ? -y : y, z));
                    }
                }
            }
        } else if (face.getAxis() == Direction.Axis.Z) {
            for (int x = -size; x <= size; x++) {
                for (int y = -size; y <= size; y++) {
                    for (int z = 0; z <= deep; z++) {
                        positions.add(origin.offset(x, y, face == Direction.NORTH ? z : -z));
                    }
                }
            }
        } else {
            for (int x = 0; x <= deep; x++) {
                for (int y = -size; y <= size; y++) {
                    for (int z = -size; z <= size; z++) {
                        positions.add(origin.offset(face == Direction.EAST ? -x : x, y, z));
                    }
                }
            }
        }

        return positions;
    }

    private ModCustomItem() {
    }
}
