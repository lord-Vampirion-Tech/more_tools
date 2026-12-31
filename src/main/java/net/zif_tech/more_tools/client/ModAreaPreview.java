package net.zif_tech.more_tools.client;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.RenderType;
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
import net.zif_tech.more_tools.item.custom.ModHammerItem;

import java.util.ArrayList;
import java.util.List;
public final class ModAreaPreview {

  private static final float FILL_ALPHA = 0.12F;
  private static final float OUTLINE_ALPHA = 0.95F;
  private static final float OUTLINE_WIDTH = 3.0F;
  private static final float FADE_SPEED = 0.2F;

  private static float visibility;
  private static final List<BlockPos> PREVIEW_BLOCKS = new ArrayList<>();

  @SubscribeEvent
  public static void onRenderLevel(RenderLevelStageEvent event) {
    if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_TRIPWIRE_BLOCKS) {
      return;
    }

    Minecraft minecraft = Minecraft.getInstance();
    if (minecraft.level == null || minecraft.player == null) {
      visibility = 0.0F;
      PREVIEW_BLOCKS.clear();
      return;
    }

    ItemStack stack = minecraft.player.getMainHandItem();
    BlockHitResult hit = minecraft.hitResult instanceof BlockHitResult blockHit
      && blockHit.getType() == HitResult.Type.BLOCK ? blockHit : null;

    ModHammerItem hammer = stack.getItem() instanceof ModHammerItem item ? item : null;
    boolean validTarget = hammer != null && hit != null
      && isValidTarget(minecraft, stack, hammer, hit);

    // Never leave a stale preview visible while aiming at a block the hammer
    // cannot mine. Other hide conditions still use the fade-out animation.
    if (hit != null && hammer != null && !validTarget) {
      visibility = 0.0F;
      PREVIEW_BLOCKS.clear();
      return;
    }

    boolean shouldShow = !minecraft.options.hideGui
      && !minecraft.player.isShiftKeyDown()
      && validTarget;

    float target = shouldShow ? 1.0F : 0.0F;
    float step = Math.max(0.0F, event.getPartialTick().getRealtimeDeltaTicks()) * FADE_SPEED;
    visibility = approach(visibility, target, step);

    if (shouldShow) {
      updatePreview(minecraft, stack, hammer, hit);
    }

    if (visibility <= 0.001F || PREVIEW_BLOCKS.isEmpty()) {
      return;
    }

    PoseStack poseStack = event.getPoseStack();

    var camera = event.getCamera().getPosition();
    poseStack.pushPose();
    poseStack.translate(-camera.x, -camera.y, -camera.z);

    var buffers = minecraft.renderBuffers().bufferSource();
    try {
      float fillAlpha = FILL_ALPHA * visibility;
      float outlineAlpha = OUTLINE_ALPHA * visibility;
      RenderSystem.lineWidth(OUTLINE_WIDTH);

      AABB previewBounds = getPreviewBounds();
      if (previewBounds != null) {
        DebugRenderer.renderFilledBox(
          poseStack, buffers, previewBounds,
          1.0F, 1.0F, 1.0F, fillAlpha
        );
        LevelRenderer.renderLineBox(
          poseStack,
          buffers.getBuffer(RenderType.lines()),
          previewBounds,
          1.0F, 1.0F, 1.0F, outlineAlpha
        );
      }

      buffers.endBatch();
    } finally {
      RenderSystem.lineWidth(1.0F);
      poseStack.popPose();
    }
  }

  private static boolean isValidTarget(Minecraft minecraft, ItemStack stack,
                                       ModHammerItem hammer, BlockHitResult hit) {
    BlockState state = minecraft.level.getBlockState(hit.getBlockPos());
    return !state.isAir() && hammer.isCorrectToolForDrops(stack, state);
  }

  private static AABB getPreviewBounds() {
    if (PREVIEW_BLOCKS.isEmpty()) {
      return null;
    }

    int minX = Integer.MAX_VALUE;
    int minY = Integer.MAX_VALUE;
    int minZ = Integer.MAX_VALUE;
    int maxX = Integer.MIN_VALUE;
    int maxY = Integer.MIN_VALUE;
    int maxZ = Integer.MIN_VALUE;

    for (BlockPos pos : PREVIEW_BLOCKS) {
      minX = Math.min(minX, pos.getX());
      minY = Math.min(minY, pos.getY());
      minZ = Math.min(minZ, pos.getZ());
      maxX = Math.max(maxX, pos.getX());
      maxY = Math.max(maxY, pos.getY());
      maxZ = Math.max(maxZ, pos.getZ());
    }

    return new AABB(minX, minY, minZ, maxX + 1.0, maxY + 1.0, maxZ + 1.0);
  }

  private static void updatePreview(Minecraft minecraft, ItemStack stack,
                                    ModHammerItem hammer, BlockHitResult hit) {
    PREVIEW_BLOCKS.clear();

    int size = Math.max(0, hammer.getSize(stack));
    int deep = Math.max(0, hammer.getDeep(stack));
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
          if (!state.isAir() && hammer.isCorrectToolForDrops(stack, state)) {
            PREVIEW_BLOCKS.add(pos.immutable());
          }
        }
      }
    }
  }

  private static float approach(float value, float target, float amount) {
    if (value < target) {
      return Math.min(target, value + amount);
    }
    return Math.max(target, value - amount);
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
