import java.util.*;
class Solution {
    public int[] dailyTemperatures(int[] temperatures) {int[] next=nearest(temperatures,true,true);for(int i=0;i<next.length;i++)next[i]=next[i]<0?0:next[i]-i;return next;}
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
}
