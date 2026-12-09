import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.List;

/** Rectangular grids, four-neighbor adjacency, no source mutation. */
public final class GridGraphs {
    private GridGraphs() { }
    public record Cell(int row,int column) { }
    private static final int[] DR={1,0,-1,0},DC={0,1,0,-1};
    private static int columns(int[][] grid,boolean binary){int cols=grid.length==0?0:grid[0].length;for(int[] row:grid){if(row.length!=cols)throw new IllegalArgumentException("rectangular grid required");if(binary)for(int value:row)if(value!=0&&value!=1)throw new IllegalArgumentException("binary grid required");}Math.multiplyExact(grid.length,cols);return cols;}
    private static boolean inside(int rows,int cols,int r,int c){return r>=0&&r<rows&&c>=0&&c<cols;}
    public static int[][] floodFill(int[][] image,int row,int column,int replacement){int cols=columns(image,false);if(!inside(image.length,cols,row,column))throw new IllegalArgumentException("invalid start");int[][] result=new int[image.length][];for(int r=0;r<image.length;r++)result[r]=image[r].clone();int old=image[row][column];if(old==replacement)return result;ArrayDeque<Integer> queue=new ArrayDeque<>();queue.add(row*cols+column);result[row][column]=replacement;while(!queue.isEmpty()){int at=queue.remove(),r=at/cols,c=at%cols;for(int d=0;d<4;d++){int nr=r+DR[d],nc=c+DC[d];if(inside(image.length,cols,nr,nc)&&result[nr][nc]==old){result[nr][nc]=replacement;queue.add(nr*cols+nc);}}}return result;}
    /** One component per 4-connected group of ones. Empty/zero-column grid has zero. */
    public static int islands(int[][] grid){int cols=columns(grid,true),count=0;boolean[][] seen=new boolean[grid.length][cols];ArrayDeque<Integer> queue=new ArrayDeque<>();for(int row=0;row<grid.length;row++)for(int column=0;column<cols;column++)if(grid[row][column]==1&&!seen[row][column]){count++;seen[row][column]=true;queue.add(row*cols+column);while(!queue.isEmpty()){int at=queue.remove(),r=at/cols,c=at%cols;for(int d=0;d<4;d++){int nr=r+DR[d],nc=c+DC[d];if(inside(grid.length,cols,nr,nc)&&grid[nr][nc]==1&&!seen[nr][nc]){seen[nr][nc]=true;queue.add(nr*cols+nc);}}}}return count;}
    /** 1 walkable,0 blocked; sources must be valid walkable cells. -1 means blocked/unreachable. */
    public static int[][] nearestSources(int[][] grid,List<Cell> sources){int cols=columns(grid,true);for(Cell cell:sources)if(!inside(grid.length,cols,cell.row(),cell.column())||grid[cell.row()][cell.column()]!=1)throw new IllegalArgumentException("walkable source required");int[][] distance=new int[grid.length][cols];for(int[] row:distance)Arrays.fill(row,-1);ArrayDeque<Integer> queue=new ArrayDeque<>();for(Cell cell:sources)if(distance[cell.row()][cell.column()]<0){distance[cell.row()][cell.column()]=0;queue.add(cell.row()*cols+cell.column());}while(!queue.isEmpty()){int at=queue.remove(),r=at/cols,c=at%cols;for(int d=0;d<4;d++){int nr=r+DR[d],nc=c+DC[d];if(inside(grid.length,cols,nr,nc)&&grid[nr][nc]==1&&distance[nr][nc]<0){distance[nr][nc]=distance[r][c]+1;queue.add(nr*cols+nc);}}}return distance;}
    public static void main(String[] args){int[][] grid={{1,1,0},{0,1,1},{1,0,1}};System.out.println(islands(grid));System.out.println(Arrays.deepToString(nearestSources(grid,List.of(new Cell(0,0),new Cell(2,2)))));System.out.println(Arrays.deepToString(floodFill(grid,0,0,7)));}
}
