import java.util.Comparator;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.PriorityQueue;

/** Educational in-memory scheduler; polling returns tasks, it executes no external work. */
public final class VersionedScheduler {
    public record Task(int id,long deadline,long version) { }
    private Map<Integer,Task> live=new HashMap<>();
    private static final Comparator<Task> ORDER=Comparator.comparingLong(Task::deadline).thenComparingLong(Task::version);
    private PriorityQueue<Task> heap=new PriorityQueue<>(ORDER);
    private int highWater;
    private long version;
    public int size(){return live.size();}
    public int physicalSize(){return heap.size();}
    public int allocationHighWater(){return highWater;}
    private void compact(){highWater=Math.max(highWater,heap.size());if((long)heap.size()>2L*live.size()+32||(long)highWater>4L*live.size()+64){Map<Integer,Task> nextLive=new HashMap<>(live);PriorityQueue<Task> nextHeap=new PriorityQueue<>(ORDER);nextHeap.addAll(nextLive.values());live=nextLive;heap=nextHeap;highWater=heap.size();}}
    public void schedule(int id,long deadline){long next=Math.incrementExact(version);Task task=new Task(id,deadline,next);live.put(id,task);heap.add(task);version=next;compact();}
    public boolean cancel(int id){boolean removed=live.remove(id)!=null;compact();return removed;}
    private void prune(){while(!heap.isEmpty()&&live.get(heap.element().id())!=heap.element())heap.remove();}
    public Optional<Task> peek(){prune();return Optional.ofNullable(heap.peek());}
    public Optional<Task> poll(){prune();if(heap.isEmpty())return Optional.empty();Task task=heap.remove();live.remove(task.id());compact();return Optional.of(task);}
    public Optional<Task> pollReady(long now){Optional<Task> next=peek();return next.isPresent()&&next.get().deadline()<=now?poll():Optional.empty();}
    /** O(physical+live) diagnostic; normal public mutations keep physical<=2*live+32. */
    public boolean valid(){IdentityHashMap<Task,Integer> counts=new IdentityHashMap<>();for(Task task:heap)counts.merge(task,1,Integer::sum);for(Task task:live.values())if(counts.getOrDefault(task,0)!=1)return false;return (long)heap.size()<=2L*live.size()+32&&highWater>=heap.size()&&(long)highWater<=4L*live.size()+64;}
    public static void main(String[] args){VersionedScheduler scheduler=new VersionedScheduler();scheduler.schedule(1,10);scheduler.schedule(2,5);scheduler.schedule(1,3);System.out.println(scheduler.peek());System.out.println(scheduler.pollReady(2));System.out.println(scheduler.pollReady(3));scheduler.cancel(2);System.out.println(scheduler.poll());}
}
