import java.util.*;
public final class Solution {
public int eraseOverlapIntervals(int[][] intervals){List<Interval> values=new ArrayList<>();for(int i=0;i<intervals.length;i++){if(intervals[i].length!=2)throw new IllegalArgumentException("two endpoints required");values.add(new Interval(i,intervals[i][0],intervals[i][1]));}return intervals.length-maximumActivities(values).size();}
    public record Interval(int id,long start,long end){public Interval {if(start>=end)throw new IllegalArgumentException("start<end required");}}
    public static List<Interval> maximumActivities(List<Interval> intervals){List<Interval> sorted=new ArrayList<>(intervals);sorted.sort(Comparator.comparingLong(Interval::end).thenComparingLong(Interval::start).thenComparingInt(Interval::id));List<Interval> chosen=new ArrayList<>();boolean first=true;long end=0;for(Interval interval:sorted)if(first||interval.start()>=end){chosen.add(interval);end=interval.end();first=false;}return List.copyOf(chosen);}
}
