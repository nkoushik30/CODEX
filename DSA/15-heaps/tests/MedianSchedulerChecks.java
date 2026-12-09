import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;

public final class MedianSchedulerChecks {
    private static int checks;
    private MedianSchedulerChecks() { }
    private static void check(boolean condition){checks++;if(!condition)throw new AssertionError("check "+checks);}
    private static Optional<VersionedScheduler.Task> first(Map<Integer,VersionedScheduler.Task> model){return model.values().stream().min(Comparator.comparingLong(VersionedScheduler.Task::deadline).thenComparingLong(VersionedScheduler.Task::version));}
    public static void main(String[] args){
        Random random=new Random(1503);StreamingMedian median=new StreamingMedian();check(median.median().isEmpty());List<Integer> sorted=new ArrayList<>();
        for(int i=0;i<10000;i++){int value=i%29==0?Integer.MIN_VALUE:i%31==0?Integer.MAX_VALUE:random.nextInt();median.add(value);int at=java.util.Collections.binarySearch(sorted,value);sorted.add(at<0?-at-1:at,value);int n=sorted.size();double expected=n%2==1?sorted.get(n/2):((long)sorted.get(n/2-1)+sorted.get(n/2))/2.0;check(median.valid());check(median.size()==n);check(median.median().orElseThrow()==expected);}
        StreamingMedian extremes=new StreamingMedian();extremes.add(Integer.MAX_VALUE);extremes.add(Integer.MAX_VALUE);check(extremes.median().orElseThrow()==Integer.MAX_VALUE);extremes=new StreamingMedian();extremes.add(Integer.MIN_VALUE);extremes.add(Integer.MAX_VALUE);check(extremes.median().orElseThrow()==-0.5);
        VersionedScheduler scheduler=new VersionedScheduler();Map<Integer,VersionedScheduler.Task> model=new HashMap<>();long version=0;
        for(int op=0;op<20000;op++){
            int id=random.nextInt(101)-50,kind=random.nextInt(5);long deadline=random.nextInt(41)-20;
            if(kind<=1){scheduler.schedule(id,deadline);model.put(id,new VersionedScheduler.Task(id,deadline,++version));}
            else if(kind==2)check(scheduler.cancel(id)==(model.remove(id)!=null));
            else{Optional<VersionedScheduler.Task> expected=first(model);if(kind==4&&expected.isPresent()&&expected.get().deadline()>deadline)expected=Optional.empty();check((kind==3?scheduler.poll():scheduler.pollReady(deadline)).equals(expected));expected.ifPresent(task->model.remove(task.id()));}
            check(scheduler.peek().equals(first(model)));check(scheduler.size()==model.size());check(scheduler.valid());check((long)scheduler.physicalSize()<=2L*model.size()+32);check((long)scheduler.allocationHighWater()<=4L*model.size()+64);
        }
        for(int i=0;i<10000;i++)scheduler.schedule(777,i);check(scheduler.size()==model.size()+1||model.containsKey(777));check(scheduler.physicalSize()<=2*scheduler.size()+32);check(scheduler.valid());
        VersionedScheduler drain=new VersionedScheduler();for(int i=0;i<20000;i++)drain.schedule(i,i);for(int i=0;i<20000;i++){check(drain.poll().orElseThrow().id()==i);check(drain.size()==19999-i&&(long)drain.physicalSize()<=2L*drain.size()+32&&(long)drain.allocationHighWater()<=4L*drain.size()+64);if((i&127)==0)check(drain.valid());}check(drain.size()==0&&drain.physicalSize()==0&&drain.allocationHighWater()<=64);
        VersionedScheduler extremeTasks=new VersionedScheduler();extremeTasks.schedule(Integer.MIN_VALUE,Long.MAX_VALUE);extremeTasks.schedule(Integer.MAX_VALUE,Long.MIN_VALUE);check(extremeTasks.poll().orElseThrow().id()==Integer.MAX_VALUE);check(extremeTasks.pollReady(0).isEmpty());check(extremeTasks.cancel(Integer.MIN_VALUE)&&extremeTasks.poll().isEmpty());
        System.out.println("Two-heap median / scheduling scan / lazy version / compaction checks passed: "+checks);
    }
}
