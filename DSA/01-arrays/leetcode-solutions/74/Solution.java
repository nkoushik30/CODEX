import java.util.*;

class Solution {
    public boolean searchMatrix(int[][] matrix,int target) { return searchRowMajor(matrix,target); }

    public static boolean searchRowMajor(int[][] matrix,int target){
        int cols=columns(matrix);if(cols==0)return false;long lo=0,hi=(long)matrix.length*cols;
        while(lo<hi){long mid=lo+(hi-lo)/2;int value=matrix[(int)(mid/cols)][(int)(mid%cols)];if(value<target)lo=mid+1;else hi=mid;}
        return lo<(long)matrix.length*cols&&matrix[(int)(lo/cols)][(int)(lo%cols)]==target;
    }

    private static int columns(int[][] matrix){
        if(matrix.length==0)return 0;if(matrix[0]==null)throw new IllegalArgumentException();int columns=matrix[0].length;
        for(int[] row:matrix)if(row==null||row.length!=columns)throw new IllegalArgumentException("ragged matrix");return columns;
    }
}
