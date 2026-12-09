import java.util.*;

public class NumMatrix {
    private final long[][] prefix;
    public NumMatrix(int[][] matrix) { prefix=prefix2D(matrix); }
    public int sumRegion(int row1,int col1,int row2,int col2) { return Math.toIntExact(rectangleSum(prefix,row1,col1,Math.addExact(row2,1),Math.addExact(col2,1))); }

    public static long[][] prefix2D(int[][] matrix){
        int cols=columns(matrix);long[][] prefix=new long[matrix.length+1][cols+1];
        for(int r=0;r<matrix.length;r++){long rowSum=0;for(int c=0;c<cols;c++){rowSum=Math.addExact(rowSum,matrix[r][c]);prefix[r+1][c+1]=Math.addExact(prefix[r][c+1],rowSum);}}
        return prefix;
    }

    public static long rectangleSum(long[][] prefix,int r1,int c1,int r2,int c2){
        if(r1<0||r2<r1||r2>=prefix.length||c1<0||c2<c1||c2>=prefix[0].length)throw new IndexOutOfBoundsException();
        return Math.addExact(Math.subtractExact(Math.subtractExact(prefix[r2][c2],prefix[r1][c2]),prefix[r2][c1]),prefix[r1][c1]);
    }

    private static int columns(int[][] matrix){
        if(matrix.length==0)return 0;if(matrix[0]==null)throw new IllegalArgumentException();int columns=matrix[0].length;
        for(int[] row:matrix)if(row==null||row.length!=columns)throw new IllegalArgumentException("ragged matrix");return columns;
    }
}
