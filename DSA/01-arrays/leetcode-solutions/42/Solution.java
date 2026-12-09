import java.util.*;

class Solution {
    public int trap(int[] height) { return Math.toIntExact(trappedWater(height)); }

    public static long trappedWater(int[] heights){
        for(int height:heights)if(height<0)throw new IllegalArgumentException("negative height");
        int left=0,right=heights.length-1,leftMax=0,rightMax=0;long water=0;
        while(left<=right){
            if(leftMax<=rightMax){leftMax=Math.max(leftMax,heights[left]);water+=(long)leftMax-heights[left++];}
            else {rightMax=Math.max(rightMax,heights[right]);water+=(long)rightMax-heights[right--];}
        }return water;
    }
}
