package net.zif_tech.more_tools.client;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.DebugRenderer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;
import net.zif_tech.more_tools.MoreTools;
import net.zif_tech.more_tools.item.custom.ModHammerItem;

import java.util.ArrayList;
import java.util.List;

@EventBusSubscriber(modid = MoreTools.MOD_ID, value = Dist.CLIENT)
public final class ModAreaPreview {

  private static final float FILL_ALPHA = 0.12F;
  private static final float OUTLINE_ALPHA = 0.95F;
  private static final float OUTLINE_WIDTH = 3.0F;
  private static final float FADE_SPEED = 5.0F;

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

    boolean shouldShow = !minecraft.options.hideGui
      && !minecraft.player.isShiftKeyDown()
      && stack.getItem() instanceof ModHammerItem
      && hit != null;

    float target = shouldShow ? 1.0F : 0.0F;
    float step = Math.max(0.0F, minecraft.getDeltaFrameTime()) * FADE_SPEED;
    visibility = approach(visibility, target, step);

    if (shouldShow) {
      ModHammerItem hammer = (ModHammerItem) stack.getItem();
      updatePreview(minecraft, stack, hammer, hit);
    }

    if (visibility <= 0.001F || PREVIEW_BLOCKS.isEmpty()) {
      return;
    }

    PoseStack poseStack = event.getPoseStack();
    if (poseStack == null) {
      return;
    }

    var camera = event.getCamera().getPosition();
    poseStack.pushPose();
    poseStack.translate(-camera.x, -camera.y, -camera.z);

    var buffers = minecraft.renderBuffers().bufferSource();
    try {
      float fillAlpha = FILL_ALPHA * visibility;
      float outlineAlpha = OUTLINE_ALPHA * visibility;
      RenderSystem.lineWidth(OUTLINE_WIDTH);

      for (BlockPos pos : PREVIEW_BLOCKS) {
        AABB blockBounds = new AABB(pos);
        DebugRenderer.renderFilledBox(
          poseStack, buffers, blockBounds,
          1.0F, 1.0F, 1.0F, fillAlpha
        );
        LevelRenderer.renderLineBox(
          poseStack,
          buffers.getBuffer(RenderType.lines()),
          blockBounds,
          1.0F, 1.0F, 1.0F, outlineAlpha
        );
      }

      buffers.endBatch();
    } finally {
      RenderSystem.lineWidth(1.0F);
      poseStack.popPose();
    }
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
