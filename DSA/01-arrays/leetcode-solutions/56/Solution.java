import java.util.*;

class Solution {
    public int[][] merge(int[][] intervals) { return mergeIntervals(intervals); }

    private static void validateIntervals(int[][] intervals,boolean disjoint){
        for(int i=0;i<intervals.length;i++){
            int[] interval=intervals[i];if(interval==null||interval.length!=2||interval[0]>interval[1])throw new IllegalArgumentException();
            if(disjoint&&i>0&&intervals[i-1][1]>=interval[0])throw new IllegalArgumentException("requires sorted disjoint closed intervals");
        }
    }

    public static int[][] mergeIntervals(int[][] input){
        validateIntervals(input,false);int[][] sorted=new int[input.length][];
        for(int i=0;i<input.length;i++)sorted[i]=input[i].clone();Arrays.sort(sorted,Comparator.comparingInt(a->a[0]));
        List<int[]> result=new ArrayList<>();
        for(int[] interval:sorted){
            if(result.isEmpty()||result.get(result.size()-1)[1]<interval[0])result.add(interval);
            else result.get(result.size()-1)[1]=Math.max(result.get(result.size()-1)[1],interval[1]);
        }
        return result.toArray(int[][]::new);
    }
}
