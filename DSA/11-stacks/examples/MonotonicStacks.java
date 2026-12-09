import java.util.ArrayDeque;
import java.util.Arrays;

public final class MonotonicStacks {
    private MonotonicStacks() { }
    /** Nearest STRICTLY greater/smaller index on chosen side; missing=-1. Input unchanged. */
    public static int[] nearest(int[] a, boolean right, boolean greater) {
        int[] answer = new int[a.length];
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        for (int step = 0; step < a.length; step++) {
            int i = right ? a.length - 1 - step : step;
            while (!stack.isEmpty() && (greater ? a[stack.peek()] <= a[i] : a[stack.peek()] >= a[i])) stack.pop();
            answer[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }
        return answer;
    }
    /** Span includes today and preceding prices <= today's. */
    public static int[] stockSpan(int[] prices) {
        int[] previousGreater = nearest(prices, false, true);
        for (int i = 0; i < prices.length; i++) previousGreater[i] = i - previousGreater[i];
        return previousGreater;
    }
    public static int[] dailyTemperatures(int[] temperatures) {
        int[] nextGreater = nearest(temperatures, true, true);
        for (int i = 0; i < temperatures.length; i++) nextGreater[i] = nextGreater[i] < 0 ? 0 : nextGreater[i] - i;
        return nextGreater;
    }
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
    /** Rectangular binary int matrix, empty rows/columns allowed; no mutation. */
    public static long maximalRectangle(int[][] matrix) {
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
    public static void main(String[] args) {
        int[] a = {2, 1, 2, 4, 3};
        System.out.println("nextGreater=" + Arrays.toString(nearest(a, true, true)));
        System.out.println("span=" + Arrays.toString(stockSpan(new int[]{100,80,60,70,60,75,85})));
        System.out.println("histogram=" + histogram(new int[]{2,1,5,6,2,3}) + " equal=" + histogram(new int[]{2,2}));
    }
}
