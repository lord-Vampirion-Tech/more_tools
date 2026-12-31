package net.zif_tech.more_tools.item.custom;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import java.util.ArrayList;
import java.util.List;
public final class ModAreaShape {
 public static List<BlockPos> get(BlockPos origin,Direction face,int size,int deep){int radius=Math.max(0,size),depth=Math.max(0,deep);boolean side=face.getAxis()!=Direction.Axis.Y;BlockPos center=side&&radius>0?origin.above(radius-1):origin;Direction left=getLeft(face),up=side?Direction.UP:Direction.NORTH,forward=face.getOpposite();List<BlockPos> positions=new ArrayList<>((radius*2+1)*(radius*2+1)*(depth+1));for(int l=-radius;l<=radius;l++)for(int u=-radius;u<=radius;u++)for(int d=0;d<=depth;d++)positions.add(center.relative(left,l).relative(up,u).relative(forward,d).immutable());return positions;}
 private static Direction getLeft(Direction face){return switch(face){case NORTH,UP,DOWN->Direction.WEST;case SOUTH->Direction.EAST;case EAST->Direction.NORTH;case WEST->Direction.SOUTH;};}
 private ModAreaShape(){}
}
