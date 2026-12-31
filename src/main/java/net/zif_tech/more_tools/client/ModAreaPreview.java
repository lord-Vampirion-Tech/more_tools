package net.zif_tech.more_tools.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.debug.DebugRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.zif_tech.more_tools.item.custom.ModAreaToolItem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class ModAreaPreview {
    private static final float FILL_ALPHA = 0.12F;
    private static final float OUTLINE_ALPHA = 0.95F;
    private static final float OUTLINE_THICKNESS = 0.03F;

    private static final List<BlockPos> PREVIEW_BLOCKS = new ArrayList<>();

    public static void initialize() {
        WorldRenderEvents.AFTER_ENTITIES.register(ModAreaPreview::onRenderLevel);
    }

    private static void onRenderLevel(WorldRenderContext context) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null || minecraft.player == null) {
            PREVIEW_BLOCKS.clear();
            return;
        }

        ItemStack stack = minecraft.player.getMainHandItem();
        BlockHitResult hit = minecraft.hitResult instanceof BlockHitResult blockHit
            && blockHit.getType() == HitResult.Type.BLOCK ? blockHit : null;

        ModAreaToolItem areaTool = stack.getItem() instanceof ModAreaToolItem item ? item : null;
        DiggerItem digger = stack.getItem() instanceof DiggerItem item ? item : null;
        boolean validTarget = areaTool != null && hit != null
            && isValidTarget(minecraft, stack, areaTool, digger, hit);

        boolean shouldShow = !minecraft.options.hideGui
            && !minecraft.player.isShiftKeyDown()
            && validTarget;

        if (!shouldShow) {
            PREVIEW_BLOCKS.clear();
            return;
        }

        updatePreview(minecraft, stack, areaTool, digger, hit);
        if (PREVIEW_BLOCKS.isEmpty()) {
            return;
        }

        PoseStack poseStack = context.matrixStack();
        if (poseStack == null) {
            return;
        }

        Vec3 camera = context.camera().getPosition();
        poseStack.pushPose();
        poseStack.translate(-camera.x, -camera.y, -camera.z);

        MultiBufferSource.BufferSource buffers = minecraft.renderBuffers().bufferSource();
        try {
            for (BlockPos pos : PREVIEW_BLOCKS) {
                DebugRenderer.renderFilledBox(
                    poseStack, buffers,
                    new AABB(pos),
                    0.0F, 0.5843F, 0.9137F, FILL_ALPHA
                );
            }
            renderOutline(poseStack, buffers);
            buffers.endBatch();
        } finally {
            poseStack.popPose();
        }
    }

    private static boolean isValidTarget(Minecraft minecraft, ItemStack stack,
                                         ModAreaToolItem areaTool, DiggerItem digger,
                                         BlockHitResult hit) {
        return isPreviewBlockValid(minecraft, stack, areaTool, digger, hit);
    }

    private static boolean isPreviewBlockValid(Minecraft minecraft, ItemStack stack,
                                               ModAreaToolItem areaTool, DiggerItem digger,
                                               BlockHitResult hit) {
        assert minecraft.level != null;
        BlockState state = minecraft.level.getBlockState(hit.getBlockPos());
        if (state.isAir()) {
            return false;
        }

        boolean canBreak = areaTool.shouldBreakArea()
            && digger != null
            && digger.isCorrectToolForDrops(stack, state);
        boolean canUse = areaTool.shouldUseArea()
            && areaTool.canUseAreaOn(new UseOnContext(
                minecraft.player,
                InteractionHand.MAIN_HAND,
                hit
            ));

        return canBreak || canUse;
    }

    private static void renderOutline(PoseStack poseStack, MultiBufferSource.BufferSource buffers) {
        Set<BlockPos> blocks = new HashSet<>(PREVIEW_BLOCKS);
        Map<Edge, Set<Direction>> edges = new HashMap<>();

        for (BlockPos pos : PREVIEW_BLOCKS) {
            int x = pos.getX();
            int y = pos.getY();
            int z = pos.getZ();

            for (Direction face : Direction.values()) {
                if (blocks.contains(pos.relative(face))) {
                    continue;
                }

                Point[] corners = switch (face) {
                    case DOWN -> new Point[]{
                        new Point(x, y, z), new Point(x + 1, y, z),
                        new Point(x + 1, y, z + 1), new Point(x, y, z + 1)
                    };
                    case UP -> new Point[]{
                        new Point(x, y + 1, z), new Point(x + 1, y + 1, z),
                        new Point(x + 1, y + 1, z + 1), new Point(x, y + 1, z + 1)
                    };
                    case NORTH -> new Point[]{
                        new Point(x, y, z), new Point(x + 1, y, z),
                        new Point(x + 1, y + 1, z), new Point(x, y + 1, z)
                    };
                    case SOUTH -> new Point[]{
                        new Point(x, y, z + 1), new Point(x + 1, y, z + 1),
                        new Point(x + 1, y + 1, z + 1), new Point(x, y + 1, z + 1)
                    };
                    case WEST -> new Point[]{
                        new Point(x, y, z), new Point(x, y, z + 1),
                        new Point(x, y + 1, z + 1), new Point(x, y + 1, z)
                    };
                    case EAST -> new Point[]{
                        new Point(x + 1, y, z), new Point(x + 1, y, z + 1),
                        new Point(x + 1, y + 1, z + 1), new Point(x + 1, y + 1, z)
                    };
                };

                for (int i = 0; i < 4; i++) {
                    Edge edge = new Edge(corners[i], corners[(i + 1) % 4]);
                    edges.computeIfAbsent(edge, ignored -> new HashSet<>()).add(face);
                }
            }
        }

        for (Map.Entry<Edge, Set<Direction>> entry : edges.entrySet()) {
            if (entry.getValue().size() < 2) {
                continue;
            }

            Edge edge = entry.getKey();
            double half = OUTLINE_THICKNESS * 0.5;
            double minX = Math.min(edge.first.x, edge.second.x);
            double minY = Math.min(edge.first.y, edge.second.y);
            double minZ = Math.min(edge.first.z, edge.second.z);
            double maxX = Math.max(edge.first.x, edge.second.x);
            double maxY = Math.max(edge.first.y, edge.second.y);
            double maxZ = Math.max(edge.first.z, edge.second.z);

            if (minX == maxX) {
                minX -= half;
                maxX += half;
            }
            if (minY == maxY) {
                minY -= half;
                maxY += half;
            }
            if (minZ == maxZ) {
                minZ -= half;
                maxZ += half;
            }

            DebugRenderer.renderFilledBox(
                poseStack, buffers,
                new AABB(minX, minY, minZ, maxX, maxY, maxZ),
                0.0F, 0.5843F, 0.9137F, OUTLINE_ALPHA
            );
        }
    }

    private record Point(int x, int y, int z) implements Comparable<Point> {
        @Override
        public int compareTo(Point other) {
            int result = Integer.compare(x, other.x);
            if (result == 0) result = Integer.compare(y, other.y);
            if (result == 0) result = Integer.compare(z, other.z);
            return result;
        }
    }

    private record Edge(Point first, Point second) {
        private Edge {
            if (first.compareTo(second) > 0) {
                Point temp = first;
                first = second;
                second = temp;
            }
        }
    }

    private static void updatePreview(Minecraft minecraft, ItemStack stack,
                                      ModAreaToolItem areaTool, DiggerItem digger,
                                      BlockHitResult hit) {
        PREVIEW_BLOCKS.clear();
        assert minecraft.level != null;

        for (BlockPos pos : areaTool.getAreaPositions(
            hit.getBlockPos(), hit.getDirection(), stack
        )) {
            BlockHitResult areaHit = new BlockHitResult(
                Vec3.atCenterOf(pos),
                hit.getDirection(),
                pos,
                false
            );

            if (isPreviewBlockValid(minecraft, stack, areaTool, digger, areaHit)) {
                PREVIEW_BLOCKS.add(pos.immutable());
            }
        }
    }

    private ModAreaPreview() {
    }
}
