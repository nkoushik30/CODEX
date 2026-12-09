import java.util.*;

class Solution {
    public boolean searchMatrix(int[][] matrix,int target) { return searchRowsAndColumns(matrix,target); }

    public static boolean searchRowsAndColumns(int[][] matrix,int target){
        int cols=columns(matrix),row=0,col=cols-1;
        while(row<matrix.length&&col>=0){
            int value=matrix[row][col];if(value==target)return true;if(value>target)col--;else row++;
        }
        return false;
    }

    private static int columns(int[][] matrix){
        if(matrix.length==0)return 0;if(matrix[0]==null)throw new IllegalArgumentException();int columns=matrix[0].length;
        for(int[] row:matrix)if(row==null||row.length!=columns)throw new IllegalArgumentException("ragged matrix");return columns;
    }
}
