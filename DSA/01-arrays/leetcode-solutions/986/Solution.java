import java.util.*;

class Solution {
    public int[][] intervalIntersection(int[][] firstList,int[][] secondList) { return intersectIntervals(firstList,secondList); }

    private static void validateIntervals(int[][] intervals,boolean disjoint){
        for(int i=0;i<intervals.length;i++){
            int[] interval=intervals[i];if(interval==null||interval.length!=2||interval[0]>interval[1])throw new IllegalArgumentException();
            if(disjoint&&i>0&&intervals[i-1][1]>=interval[0])throw new IllegalArgumentException("requires sorted disjoint closed intervals");
        }
    }

    public static int[][] intersectIntervals(int[][] a,int[][] b){
        validateIntervals(a,true);validateIntervals(b,true);List<int[]> out=new ArrayList<>();int i=0,j=0;
        while(i<a.length&&j<b.length){int start=Math.max(a[i][0],b[j][0]),end=Math.min(a[i][1],b[j][1]);
            if(start<=end)out.add(new int[]{start,end});if(a[i][1]<b[j][1])i++;else j++;
        }return out.toArray(int[][]::new);
    }
}
