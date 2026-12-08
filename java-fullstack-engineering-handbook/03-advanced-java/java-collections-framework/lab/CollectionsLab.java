package lab;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public final class CollectionsLab {
    private CollectionsLab() {}
    public record Job(String id, int priority) {}
    public static List<String> stableDistinct(List<String> values) {
        return List.copyOf(new java.util.LinkedHashSet<>(values));
    }
    public static Map<String, Integer> counts(List<String> values) {
        Map<String, Integer> result = new HashMap<>();
        for (String value : values) result.merge(value, 1, Integer::sum);
        return Map.copyOf(result);
    }
    public static List<Job> byPriority(List<Job> jobs) {
        PriorityQueue<Job> queue = new PriorityQueue<>(Comparator.comparingInt(Job::priority).thenComparing(Job::id));
        queue.addAll(jobs);
        List<Job> ordered = new ArrayList<>();
        while (!queue.isEmpty()) ordered.add(queue.remove());
        return List.copyOf(ordered);
    }
    public static void main(String[] args) {
        System.out.println(stableDistinct(List.of("A", "B", "A")));
        System.out.println(counts(List.of("A", "B", "A")));
        System.out.println(byPriority(List.of(new Job("z", 2), new Job("a", 1))));
    }
}
