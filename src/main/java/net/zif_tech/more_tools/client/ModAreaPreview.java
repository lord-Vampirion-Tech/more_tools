package net.zif_tech.more_tools.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.debug.DebugRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;
import net.minecraft.world.item.DiggerItem;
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

  @SubscribeEvent
  public static void onRenderLevel(RenderLevelStageEvent event) {
    if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_TRIPWIRE_BLOCKS) {
      return;
    }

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
    boolean validTarget = areaTool != null && digger != null && hit != null
      && isValidTarget(minecraft, stack, digger, hit);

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

    PoseStack poseStack = event.getPoseStack();

    var camera = event.getCamera().getPosition();
    poseStack.pushPose();
    poseStack.translate(-camera.x, -camera.y, -camera.z);

    var buffers = minecraft.renderBuffers().bufferSource();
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
                                       DiggerItem digger, BlockHitResult hit) {
    assert minecraft.level != null;
    BlockState state = minecraft.level.getBlockState(hit.getBlockPos());
    return !state.isAir() && digger.isCorrectToolForDrops(stack, state);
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
      // Coplanar face seams have only one normal and are intentionally hidden.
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
        0.0F, 0.5843F, 0.9137F, ModAreaPreview.OUTLINE_ALPHA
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
                                    ModAreaToolItem areaTool, DiggerItem digger, BlockHitResult hit) {
    PREVIEW_BLOCKS.clear();

    int size = Math.max(0, areaTool.getSize(stack));
    int deep = Math.max(0, areaTool.getDeep(stack));
    Direction face = hit.getDirection();
    BlockPos center = getCenter(hit.getBlockPos(), face, size);
    Direction left = getLeft(face);
    Direction up = face.getAxis() == Direction.Axis.Y ? Direction.NORTH : Direction.UP;
    Direction forward = face.getOpposite();

    for (int leftOffset = -size; leftOffset <= size; leftOffset++) {
      for (int upOffset = -size; upOffset <= size; upOffset++) {
        for (int depthOffset = 0; depthOffset <= deep; depthOffset++) {
          BlockPos pos = center.relative(left, leftOffset)
            .relative(up, upOffset)
            .relative(forward, depthOffset);

          assert minecraft.level != null;
          BlockState state = minecraft.level.getBlockState(pos);
          if (!state.isAir() && digger.isCorrectToolForDrops(stack, state)) {
            PREVIEW_BLOCKS.add(pos.immutable());
          }
        }
      }
    }
  }


  private static BlockPos getCenter(BlockPos origin, Direction face, int size) {
    boolean sideFace = face.getAxis() != Direction.Axis.Y;
    return sideFace && size > 0 ? origin.above(size - 1) : origin;
  }

  private static Direction getLeft(Direction face) {
    return switch (face) {
      case NORTH, UP, DOWN -> Direction.WEST;
      case SOUTH -> Direction.EAST;
      case EAST -> Direction.NORTH;
      case WEST -> Direction.SOUTH;
    };
  }

  private ModAreaPreview() {
  }
}
