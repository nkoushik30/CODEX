import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.OptionalInt;
import java.util.PriorityQueue;

public final class QueueApplications {
    private QueueApplications() { }
    /** First currently unique value after every event, without reserving an int sentinel. */
    public static List<OptionalInt> firstUnique(int[] stream) {
        Map<Integer, Integer> occurrences = new HashMap<>(); ArrayDeque<Integer> candidates = new ArrayDeque<>();
        List<OptionalInt> answer = new ArrayList<>(stream.length);
        for (int value : stream) {
            if (!occurrences.containsKey(value)) { occurrences.put(value, 1); candidates.addLast(value); }
            else occurrences.put(value, 2); // Saturation: only unique versus repeated matters.
            while (!candidates.isEmpty() && occurrences.get(candidates.peekFirst()) == 2) candidates.removeFirst();
            answer.add(candidates.isEmpty() ? OptionalInt.empty() : OptionalInt.of(candidates.peekFirst()));
        }
        return List.copyOf(answer);
    }
    public record Task(int id, long arrival, long duration) { }
    public record Execution(int id, long start, long end) { }
    /** Nonpreemptive shortest-available-job; ties arrival then unique id. Not a starvation guarantee. */
    public static List<Execution> shortestAvailable(List<Task> input) {
        List<Task> arrivals = new ArrayList<>(input); Map<Integer, Boolean> ids = new HashMap<>();
        for (Task task : arrivals) {
            if (task.arrival() < 0 || task.duration() <= 0 || ids.put(task.id(), true) != null) throw new IllegalArgumentException("invalid task");
        }
        arrivals.sort(Comparator.comparingLong(Task::arrival).thenComparingInt(Task::id));
        PriorityQueue<Task> ready = new PriorityQueue<>(Comparator.comparingLong(Task::duration).thenComparingLong(Task::arrival).thenComparingInt(Task::id));
        List<Execution> answer = new ArrayList<>(arrivals.size()); int next = 0; long clock = 0;
        while (next < arrivals.size() || !ready.isEmpty()) {
            if (ready.isEmpty()) clock = Math.max(clock, arrivals.get(next).arrival());
            while (next < arrivals.size() && arrivals.get(next).arrival() <= clock) ready.offer(arrivals.get(next++));
            Task task = ready.remove(); long end = Math.addExact(clock, task.duration());
            answer.add(new Execution(task.id(), clock, end)); clock = end;
        }
        return List.copyOf(answer);
    }
    public static void main(String[] args) {
        System.out.println(firstUnique(new int[]{2,3,2,4,3,4}));
        System.out.println(shortestAvailable(List.of(new Task(0,0,5),new Task(1,1,3),new Task(2,2,1))));
    }
}
