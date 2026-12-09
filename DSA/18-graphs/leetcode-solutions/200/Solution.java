import java.util.*;
import java.math.BigInteger;
public final class Solution {
public int numIslands(char[][] grid){int[][] binary=new int[grid.length][];for(int r=0;r<grid.length;r++){binary[r]=new int[grid[r].length];for(int c=0;c<grid[r].length;c++){if(grid[r][c]!='0'&&grid[r][c]!='1')throw new IllegalArgumentException("binary chars required");binary[r][c]=grid[r][c]-'0';}}return islands(binary);}
    private static final int[] DR={1,0,-1,0},DC={0,1,0,-1};
    private static int columns(int[][] grid,boolean binary){int cols=grid.length==0?0:grid[0].length;for(int[] row:grid){if(row.length!=cols)throw new IllegalArgumentException("rectangular grid required");if(binary)for(int value:row)if(value!=0&&value!=1)throw new IllegalArgumentException("binary grid required");}Math.multiplyExact(grid.length,cols);return cols;}
    private static boolean inside(int rows,int cols,int r,int c){return r>=0&&r<rows&&c>=0&&c<cols;}
    public static int islands(int[][] grid){int cols=columns(grid,true),count=0;boolean[][] seen=new boolean[grid.length][cols];ArrayDeque<Integer> queue=new ArrayDeque<>();for(int row=0;row<grid.length;row++)for(int column=0;column<cols;column++)if(grid[row][column]==1&&!seen[row][column]){count++;seen[row][column]=true;queue.add(row*cols+column);while(!queue.isEmpty()){int at=queue.remove(),r=at/cols,c=at%cols;for(int d=0;d<4;d++){int nr=r+DR[d],nc=c+DC[d];if(inside(grid.length,cols,nr,nc)&&grid[nr][nc]==1&&!seen[nr][nc]){seen[nr][nc]=true;queue.add(nr*cols+nc);}}}}return count;}
}
