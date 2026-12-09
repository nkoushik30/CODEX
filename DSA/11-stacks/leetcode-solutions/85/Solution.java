import java.util.*;
class Solution {
    public int maximalRectangle(char[][] matrix) {int[][] binary=new int[matrix.length][];for(int r=0;r<matrix.length;r++){binary[r]=new int[matrix[r].length];for(int c=0;c<matrix[r].length;c++)binary[r][c]=matrix[r][c]-'0';}return Math.toIntExact(h_maximalRectangle(binary));}
    public static long histogram(int[] heights) {
        for (int height : heights) if (height < 0) throw new IllegalArgumentException("negative height");
        ArrayDeque<Integer> increasing = new ArrayDeque<>();
        long best = 0;
        for (int i = 0; i <= heights.length; i++) {
            while (!increasing.isEmpty() && (i == heights.length || heights[increasing.peek()] >= heights[i])) {
                int height = heights[increasing.pop()];
                int left = increasing.isEmpty() ? -1 : increasing.peek();
                best = Math.max(best, (long) height * (i - left - 1));
            }
            if (i < heights.length) increasing.push(i);
        }
        return best;
    }
    public static long h_maximalRectangle(int[][] matrix) {
        int columns = matrix.length == 0 ? 0 : matrix[0].length;
        for (int[] row : matrix) {
            if (row.length != columns) throw new IllegalArgumentException("ragged matrix");
            for (int bit : row) if (bit != 0 && bit != 1) throw new IllegalArgumentException("not binary");
        }
        int[] heights = new int[columns]; long best = 0;
        for (int[] row : matrix) {
            for (int c = 0; c < columns; c++) heights[c] = row[c] == 0 ? 0 : Math.incrementExact(heights[c]);
            best = Math.max(best, histogram(heights));
        }
        return best;
    }
}
