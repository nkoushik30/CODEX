import java.util.*;

class Solution {
    public List<Integer> spiralOrder(int[][] matrix) { return spiral(matrix); }

    public static List<Integer> spiral(int[][] matrix){
        int cols=columns(matrix),top=0,bottom=matrix.length-1,left=0,right=cols-1;List<Integer> result=new ArrayList<>();
        while(top<=bottom&&left<=right){
            for(int c=left;c<=right;c++)result.add(matrix[top][c]);top++;
            for(int r=top;r<=bottom;r++)result.add(matrix[r][right]);right--;
            if(top<=bottom){for(int c=right;c>=left;c--)result.add(matrix[bottom][c]);bottom--;}
            if(left<=right){for(int r=bottom;r>=top;r--)result.add(matrix[r][left]);left++;}
        }return result;
    }

    private static int columns(int[][] matrix){
        if(matrix.length==0)return 0;if(matrix[0]==null)throw new IllegalArgumentException();int columns=matrix[0].length;
        for(int[] row:matrix)if(row==null||row.length!=columns)throw new IllegalArgumentException("ragged matrix");return columns;
    }
}
