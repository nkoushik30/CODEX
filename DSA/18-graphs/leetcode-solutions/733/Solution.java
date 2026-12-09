import java.util.*;
import java.math.BigInteger;
public final class Solution {
public int[][] floodFill(int[][] image,int sr,int sc,int color){int[][] result=fillCopy(image,sr,sc,color);for(int r=0;r<image.length;r++)System.arraycopy(result[r],0,image[r],0,image[r].length);return image;}
    private static final int[] DR={1,0,-1,0},DC={0,1,0,-1};
    private static int columns(int[][] grid,boolean binary){int cols=grid.length==0?0:grid[0].length;for(int[] row:grid){if(row.length!=cols)throw new IllegalArgumentException("rectangular grid required");if(binary)for(int value:row)if(value!=0&&value!=1)throw new IllegalArgumentException("binary grid required");}Math.multiplyExact(grid.length,cols);return cols;}
    private static boolean inside(int rows,int cols,int r,int c){return r>=0&&r<rows&&c>=0&&c<cols;}
    public static int[][] fillCopy(int[][] image,int row,int column,int replacement){int cols=columns(image,false);if(!inside(image.length,cols,row,column))throw new IllegalArgumentException("invalid start");int[][] result=new int[image.length][];for(int r=0;r<image.length;r++)result[r]=image[r].clone();int old=image[row][column];if(old==replacement)return result;ArrayDeque<Integer> queue=new ArrayDeque<>();queue.add(row*cols+column);result[row][column]=replacement;while(!queue.isEmpty()){int at=queue.remove(),r=at/cols,c=at%cols;for(int d=0;d<4;d++){int nr=r+DR[d],nc=c+DC[d];if(inside(image.length,cols,nr,nc)&&result[nr][nc]==old){result[nr][nc]=replacement;queue.add(nr*cols+nc);}}}return result;}
}
