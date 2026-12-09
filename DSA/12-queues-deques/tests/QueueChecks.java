import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.OptionalInt;
import java.util.Random;

public final class QueueChecks {
    private static int checks;
    private QueueChecks() { }
    private static void check(boolean condition) { checks++; if (!condition) throw new AssertionError("check " + checks); }
    private static void rejects(Runnable action) {
        boolean failed = false; try { action.run(); } catch (IllegalArgumentException | ArithmeticException e) { failed = true; } check(failed);
    }
    private static OptionalInt first(List<Integer> model) { return model.isEmpty() ? OptionalInt.empty() : OptionalInt.of(model.get(0)); }
    private static OptionalInt last(List<Integer> model) { return model.isEmpty() ? OptionalInt.empty() : OptionalInt.of(model.get(model.size() - 1)); }
    private static List<OptionalInt> uniqueOracle(int[] stream) {
        List<OptionalInt> answer = new ArrayList<>();
        for (int end = 0; end < stream.length; end++) {
            OptionalInt unique = OptionalInt.empty();
            for (int i = 0; i <= end; i++) {
                int count = 0; for (int j = 0; j <= end; j++) if (stream[j] == stream[i]) count++;
                if (count == 1) { unique = OptionalInt.of(stream[i]); break; }
            }
            answer.add(unique);
        }
        return answer;
    }
    private static List<QueueApplications.Execution> scheduleOracle(List<QueueApplications.Task> input) {
        List<QueueApplications.Task> todo = new ArrayList<>(input); List<QueueApplications.Execution> output = new ArrayList<>(); long time = 0;
        while (!todo.isEmpty()) {
            int best = -1;
            for (int i = 0; i < todo.size(); i++) if (todo.get(i).arrival() <= time) {
                QueueApplications.Task a = todo.get(i), b = best < 0 ? null : todo.get(best);
                if (b == null || a.duration() < b.duration() || a.duration() == b.duration() &&
                        (a.arrival() < b.arrival() || a.arrival() == b.arrival() && a.id() < b.id())) best = i;
            }
            if (best < 0) { time = todo.stream().mapToLong(QueueApplications.Task::arrival).min().orElseThrow(); continue; }
            QueueApplications.Task task = todo.remove(best); output.add(new QueueApplications.Execution(task.id(), time, time + task.duration())); time += task.duration();
        }
        return output;
    }
    public static void main(String[] args) {
        Random random = new Random(1201);
        for (int capacity = 0; capacity <= 9; capacity++) {
            QueueStructures.Linear linear = new QueueStructures.Linear(capacity); QueueStructures.RingDeque ring = new QueueStructures.RingDeque(capacity); List<Integer> a = new ArrayList<>(), b = new ArrayList<>();
            for (int op = 0; op < 4000; op++) {
                int value = random.nextInt(), kind = random.nextInt(3);
                if (kind == 0) { boolean ok = a.size() < capacity; check(linear.offer(value) == ok); if (ok) a.add(value); }
                else if (kind == 1) { check(linear.poll().equals(first(a))); if (!a.isEmpty()) a.remove(0); }
                else check(linear.peek().equals(first(a)));
                check(linear.size() == a.size());
                kind = random.nextInt(6);
                if (kind < 2) {
                    boolean ok = b.size() < capacity; check((kind == 0 ? ring.offerFirst(value) : ring.offerLast(value)) == ok);
                    if (ok) b.add(kind == 0 ? 0 : b.size(), value);
                } else if (kind == 2) { check(ring.pollFirst().equals(first(b))); if (!b.isEmpty()) b.remove(0); }
                else if (kind == 3) { check(ring.pollLast().equals(last(b))); if (!b.isEmpty()) b.remove(b.size() - 1); }
                else check((kind == 4 ? ring.peekFirst() : ring.peekLast()).equals(kind == 4 ? first(b) : last(b)));
                check(ring.size() == b.size()); check(ring.capacity() == capacity); check(ring.peekFirst().equals(first(b))); check(ring.peekLast().equals(last(b)));
            }
        }
        QueueStructures.Linked linked = new QueueStructures.Linked(); QueueStructures.TwoStackQueue two = new QueueStructures.TwoStackQueue(); QueueStructures.OneQueueStack stack = new QueueStructures.OneQueueStack(); List<Integer> fifo = new ArrayList<>(), lifo = new ArrayList<>();
        for (int op = 0; op < 20000; op++) {
            int value = random.nextInt();
            if (random.nextBoolean()) { linked.offer(value); two.offer(value); fifo.add(value); }
            else { check(linked.poll().equals(first(fifo))); check(two.poll().equals(first(fifo))); if (!fifo.isEmpty()) fifo.remove(0); }
            check(linked.size() == fifo.size()); check(two.size() == fifo.size()); check(linked.peek().equals(first(fifo))); check(two.peek().equals(first(fifo)));
            if (random.nextBoolean()) { stack.push(value); lifo.add(value); }
            else { check(stack.pop().equals(last(lifo))); if (!lifo.isEmpty()) lifo.remove(lifo.size() - 1); }
            check(stack.size() == lifo.size()); check(stack.peek().equals(last(lifo)));
        }
        rejects(() -> new QueueStructures.Linear(-1)); rejects(() -> new QueueStructures.RingDeque(-1));
        QueueStructures.Linked reset = new QueueStructures.Linked(); reset.offer(Integer.MIN_VALUE); check(reset.poll().orElseThrow() == Integer.MIN_VALUE); reset.offer(Integer.MAX_VALUE); check(reset.poll().orElseThrow() == Integer.MAX_VALUE); check(reset.poll().isEmpty());
        for (int trial = 0; trial < 2000; trial++) {
            int[] stream = new int[random.nextInt(25)]; for (int i = 0; i < stream.length; i++) stream[i] = random.nextInt(11) - 5;
            int[] saved = stream.clone(); check(QueueApplications.firstUnique(stream).equals(uniqueOracle(stream))); check(Arrays.equals(stream, saved));
            List<QueueApplications.Task> tasks = new ArrayList<>(); for (int i = 0, n = random.nextInt(15); i < n; i++) tasks.add(new QueueApplications.Task(i - 7, random.nextInt(12), 1 + random.nextInt(8)));
            List<QueueApplications.Task> before = List.copyOf(tasks); check(QueueApplications.shortestAvailable(tasks).equals(scheduleOracle(tasks))); check(tasks.equals(before));
        }
        rejects(() -> QueueApplications.shortestAvailable(List.of(new QueueApplications.Task(0,-1,1)))); rejects(() -> QueueApplications.shortestAvailable(List.of(new QueueApplications.Task(0,0,0))));
        rejects(() -> QueueApplications.shortestAvailable(List.of(new QueueApplications.Task(0,0,1),new QueueApplications.Task(0,1,2))));
        rejects(() -> QueueApplications.shortestAvailable(List.of(new QueueApplications.Task(0,Long.MAX_VALUE,1))));
        check(QueueApplications.shortestAvailable(List.of(new QueueApplications.Task(1,Long.MAX_VALUE - 1,1))).get(0).end() == Long.MAX_VALUE);
        System.out.println("Queue / circular deque / adapter / stream / scheduling reference-model checks passed: " + checks);
    }
}
