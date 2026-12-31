package net.zif_tech.more_tools.client;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.DebugRenderer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;
import net.zif_tech.more_tools.MoreTools;
import net.zif_tech.more_tools.item.custom.ModHammerItem;

@EventBusSubscriber(modid = MoreTools.MOD_ID, value = Dist.CLIENT)
public final class ModAreaPreview {

  private static final float FILL_ALPHA = 0.12F;
  private static final float OUTLINE_ALPHA = 0.95F;
  private static final float OUTLINE_WIDTH = 3.0F;

  @SubscribeEvent
  public static void onRenderLevel(RenderLevelStageEvent event) {
    if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_TRIPWIRE_BLOCKS) {
      return;
    }

    Minecraft minecraft = Minecraft.getInstance();
    if (minecraft.level == null || minecraft.player == null
      || minecraft.options.hideGui || minecraft.player.isShiftKeyDown()) {
      return;
    }

    ItemStack stack = minecraft.player.getMainHandItem();
    if (!(stack.getItem() instanceof ModHammerItem hammer)
      || !(minecraft.hitResult instanceof BlockHitResult hit)
      || hit.getType() != HitResult.Type.BLOCK) {
      return;
    }

    int size = Math.max(0, hammer.getSize(stack));
    int deep = Math.max(0, hammer.getDeep(stack));
    AABB bounds = getBounds(hit.getBlockPos(), hit.getDirection(), size, deep);

    var poseStack = event.getPoseStack();
    if (poseStack == null) {
      return;
    }

    var camera = event.getCamera().getPosition();
    poseStack.pushPose();
    poseStack.translate(-camera.x, -camera.y, -camera.z);

    var buffers = minecraft.renderBuffers().bufferSource();
    try {
      DebugRenderer.renderFilledBox(
        poseStack, buffers, bounds,
        1.0F, 1.0F, 1.0F, FILL_ALPHA
      );
      buffers.endBatch();

      RenderSystem.lineWidth(OUTLINE_WIDTH);
      LevelRenderer.renderLineBox(
        poseStack,
        buffers.getBuffer(RenderType.lines()),
        bounds,
        1.0F, 1.0F, 1.0F, OUTLINE_ALPHA
      );
      buffers.endBatch();
    } finally {
      RenderSystem.lineWidth(1.0F);
      poseStack.popPose();
    }
  }

  private static AABB getBounds(BlockPos origin, Direction face, int size, int deep) {
    boolean sideFace = face.getAxis() != Direction.Axis.Y;
    BlockPos center = sideFace && size > 0
      ? origin.above(size - 1)
      : origin;

    Direction left = getLeft(face);
    Direction up = sideFace ? Direction.UP : Direction.NORTH;
    Direction forward = face.getOpposite();

    int minX = Integer.MAX_VALUE;
    int minY = Integer.MAX_VALUE;
    int minZ = Integer.MAX_VALUE;
    int maxX = Integer.MIN_VALUE;
    int maxY = Integer.MIN_VALUE;
    int maxZ = Integer.MIN_VALUE;

    for (int leftOffset : new int[]{-size, size}) {
      for (int upOffset : new int[]{-size, size}) {
        for (int depthOffset : new int[]{0, deep}) {
          BlockPos corner = center.relative(left, leftOffset)
            .relative(up, upOffset)
            .relative(forward, depthOffset);

          minX = Math.min(minX, corner.getX());
          minY = Math.min(minY, corner.getY());
          minZ = Math.min(minZ, corner.getZ());
          maxX = Math.max(maxX, corner.getX());
          maxY = Math.max(maxY, corner.getY());
          maxZ = Math.max(maxZ, corner.getZ());
        }
      }
    }

    return new AABB(minX, minY, minZ, maxX + 1.0D, maxY + 1.0D, maxZ + 1.0D);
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
