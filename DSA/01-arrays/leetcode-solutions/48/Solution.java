import java.util.*;

class Solution {
    public void rotate(int[][] matrix) { rotateClockwise(matrix); }

    public static void rotateClockwise(int[][] matrix){
        int n=matrix.length;if(columns(matrix)!=n)throw new IllegalArgumentException("square matrix required");
        for(int r=0;r<n;r++)for(int c=r+1;c<n;c++){int t=matrix[r][c];matrix[r][c]=matrix[c][r];matrix[c][r]=t;}
        for(int[] row:matrix)for(int l=0,r=n-1;l<r;l++,r--)swap(row,l,r);
    }

    private static int columns(int[][] matrix){
        if(matrix.length==0)return 0;if(matrix[0]==null)throw new IllegalArgumentException();int columns=matrix[0].length;
        for(int[] row:matrix)if(row==null||row.length!=columns)throw new IllegalArgumentException("ragged matrix");return columns;
    }

    private static void swap(int[] values,int a,int b){int temp=values[a];values[a]=values[b];values[b]=temp;}
}
