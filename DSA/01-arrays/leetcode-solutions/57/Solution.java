import java.util.*;

class Solution {
    public int[][] insert(int[][] intervals,int[] newInterval) { return insertInterval(intervals,newInterval); }

    private static void validateIntervals(int[][] intervals,boolean disjoint){
        for(int i=0;i<intervals.length;i++){
            int[] interval=intervals[i];if(interval==null||interval.length!=2||interval[0]>interval[1])throw new IllegalArgumentException();
            if(disjoint&&i>0&&intervals[i-1][1]>=interval[0])throw new IllegalArgumentException("requires sorted disjoint closed intervals");
        }
    }

    public static int[][] insertInterval(int[][] sortedDisjoint,int[] inserted){
        validateIntervals(sortedDisjoint,true);validateIntervals(new int[][]{inserted},false);
        List<int[]> result=new ArrayList<>();int i=0,start=inserted[0],end=inserted[1];
        while(i<sortedDisjoint.length&&sortedDisjoint[i][1]<start)result.add(sortedDisjoint[i++].clone());
        while(i<sortedDisjoint.length&&sortedDisjoint[i][0]<=end){start=Math.min(start,sortedDisjoint[i][0]);end=Math.max(end,sortedDisjoint[i][1]);i++;}
        result.add(new int[]{start,end});while(i<sortedDisjoint.length)result.add(sortedDisjoint[i++].clone());
        return result.toArray(int[][]::new);
    }
}
