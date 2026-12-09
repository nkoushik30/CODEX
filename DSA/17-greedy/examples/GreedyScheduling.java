import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public final class GreedyScheduling {
    private GreedyScheduling() { }
    /** Half-open, nonempty interval. id is an arbitrary caller label, not required unique. */
    public record Interval(int id,long start,long end){public Interval {if(start>=end)throw new IllegalArgumentException("start<end required");}}
    public record Partition(int rooms,List<Integer> roomForInput){public Partition {roomForInput=List.copyOf(roomForInput);}}
    private record Indexed(int input,Interval value) { }
    private record Room(int id,long end) { }
    public static List<Interval> maximumActivities(List<Interval> intervals){List<Interval> sorted=new ArrayList<>(intervals);sorted.sort(Comparator.comparingLong(Interval::end).thenComparingLong(Interval::start).thenComparingInt(Interval::id));List<Interval> chosen=new ArrayList<>();boolean first=true;long end=0;for(Interval interval:sorted)if(first||interval.start()>=end){chosen.add(interval);end=interval.end();first=false;}return List.copyOf(chosen);}
    /** Minimum rooms and concrete nonoverlapping assignment in original input order. */
    public static Partition partition(List<Interval> intervals){List<Indexed> sorted=new ArrayList<>();for(int i=0;i<intervals.size();i++)sorted.add(new Indexed(i,intervals.get(i)));sorted.sort(Comparator.comparingLong((Indexed x)->x.value().start()).thenComparingInt(Indexed::input));PriorityQueue<Room> rooms=new PriorityQueue<>(Comparator.comparingLong(Room::end).thenComparingInt(Room::id));Integer[] assigned=new Integer[intervals.size()];int count=0;for(Indexed item:sorted){Room earliest=rooms.peek();int id;if(earliest!=null&&earliest.end()<=item.value().start())id=rooms.remove().id();else id=count++;assigned[item.input()]=id;rooms.add(new Room(id,item.value().end()));}return new Partition(count,Arrays.asList(assigned));}
    /** Arrival equal to departure conflicts when touchingConflicts=true; otherwise half-open. */
    public static int platforms(long[] arrivals,long[] departures,boolean touchingConflicts){if(arrivals.length!=departures.length)throw new IllegalArgumentException("equal lengths required");long[] a=arrivals.clone(),d=departures.clone();for(int i=0;i<a.length;i++)if(a[i]>=d[i])throw new IllegalArgumentException("arrival<departure required");Arrays.sort(a);Arrays.sort(d);int i=0,j=0,active=0,best=0;while(i<a.length){if(j==d.length||a[i]<d[j]||touchingConflicts&&a[i]==d[j]){active++;best=Math.max(best,active);i++;}else{active--;j++;}}return best;}
    /** One-slot jobs, deadline is latest positive 1-based slot; negative/zero profit omitted. */
    public record Job(int id,int deadline,long profit){public Job {if(deadline<=0)throw new IllegalArgumentException("positive deadline");}}
    public record Slotted(int slot,Job job) { }
    public record JobPlan(long profit,List<Slotted> jobs){public JobPlan {jobs=List.copyOf(jobs);}}
    public static JobPlan jobs(List<Job> input){List<Job> sorted=new ArrayList<>(input);sorted.sort(Comparator.comparingLong(Job::profit).reversed().thenComparingInt(Job::id));int n=sorted.size();int[] free=new int[n+1];for(int i=0;i<=n;i++)free[i]=i;List<Slotted> answer=new ArrayList<>();long profit=0;for(Job job:sorted){if(job.profit()<=0)continue;int slot=find(free,Math.min(n,job.deadline()));if(slot==0)continue;answer.add(new Slotted(slot,job));profit=Math.addExact(profit,job.profit());free[slot]=find(free,slot-1);}answer.sort(Comparator.comparingInt(Slotted::slot));return new JobPlan(profit,answer);}
    private static int find(int[] parent,int x){int root=x;while(parent[root]!=root)root=parent[root];while(parent[x]!=x){int next=parent[x];parent[x]=root;x=next;}return root;}
    public static void main(String[] args){List<Interval> intervals=List.of(new Interval(0,0,3),new Interval(1,1,2),new Interval(2,2,4),new Interval(3,4,5));System.out.println(maximumActivities(intervals));System.out.println(partition(intervals));System.out.println(platforms(new long[]{1,2},new long[]{2,3},true));System.out.println(jobs(List.of(new Job(0,2,100),new Job(1,1,19),new Job(2,2,27),new Job(3,1,25),new Job(4,3,15))));}
}
