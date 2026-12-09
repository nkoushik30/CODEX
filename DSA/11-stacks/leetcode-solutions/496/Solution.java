import java.util.*;
class Solution {
    public int[] nextGreaterElement(int[] nums1,int[] nums2) {int[] next=nearest(nums2,true,true);Map<Integer,Integer> answers=new HashMap<>();for(int i=0;i<nums2.length;i++)answers.put(nums2[i],next[i]<0?-1:nums2[next[i]]);int[] result=new int[nums1.length];for(int i=0;i<nums1.length;i++)result[i]=answers.get(nums1[i]);return result;}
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
