import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.OptionalInt;
import java.util.Random;

public final class StackChecks {
    private static int checks;
    private StackChecks() { }
    private static void check(boolean condition) { checks++; if (!condition) throw new AssertionError("check " + checks); }
    private static void rejects(Runnable action) {
        boolean failed = false;
        try { action.run(); } catch (IllegalArgumentException | NoSuchElementException e) { failed = true; }
        check(failed);
    }
    private static OptionalInt last(List<Integer> list) { return list.isEmpty() ? OptionalInt.empty() : OptionalInt.of(list.get(list.size() - 1)); }
    private static boolean bracketOracle(String text) {
        String previous;
        do { previous = text; text = text.replace("()", "").replace("[]", "").replace("{}", ""); } while (!text.equals(previous));
        return text.isEmpty();
    }
    private static int neighbor(int[] a, int i, boolean right, boolean greater) {
        for (int j = i + (right ? 1 : -1); j >= 0 && j < a.length; j += right ? 1 : -1)
            if (greater ? a[j] > a[i] : a[j] < a[i]) return j;
        return -1;
    }
    private static long histogramOracle(int[] a) {
        long best = 0;
        for (int left = 0; left < a.length; left++) {
            int height = Integer.MAX_VALUE;
            for (int right = left; right < a.length; right++) { height = Math.min(height, a[right]); best = Math.max(best, (long) height * (right - left + 1)); }
        }
        return best;
    }
    private static long matrixOracle(int[][] a) {
        if (a.length == 0) return 0;
        long best = 0;
        for (int top = 0; top < a.length; top++) for (int bottom = top; bottom < a.length; bottom++)
            for (int left = 0; left < a[0].length; left++) for (int right = left; right < a[0].length; right++) {
                boolean ones = true;
                for (int r = top; r <= bottom; r++) for (int c = left; c <= right; c++) if (a[r][c] == 0) ones = false;
                if (ones) best = Math.max(best, (long) (bottom - top + 1) * (right - left + 1));
            }
        return best;
    }
    private static int[] asteroidOracle(int[] a) {
        List<Integer> values = new ArrayList<>(); for (int value : a) values.add(value);
        boolean changed;
        do {
            changed = false;
            for (int i = 0; i + 1 < values.size(); i++) if (values.get(i) > 0 && values.get(i + 1) < 0) {
                long right = values.get(i), left = -(long) values.get(i + 1);
                if (right <= left) values.remove(i);
                if (right >= left) values.remove(right == left ? i : i + 1);
                changed = true; break;
            }
        } while (changed);
        return values.stream().mapToInt(Integer::intValue).toArray();
    }
    public static void main(String[] args) {
        Random random = new Random(1101);
        for (int capacity = 0; capacity <= 8; capacity++) {
            StackStructures.Fixed fixed = new StackStructures.Fixed(capacity); List<Integer> model = new ArrayList<>();
            for (int op = 0; op < 3000; op++) {
                int kind = random.nextInt(3), value = random.nextInt();
                if (kind == 0) { boolean allowed = model.size() < capacity; check(fixed.push(value) == allowed); if (allowed) model.add(value); }
                else if (kind == 1) { check(fixed.pop().equals(last(model))); if (!model.isEmpty()) model.remove(model.size() - 1); }
                else check(fixed.peek().equals(last(model)));
                check(fixed.size() == model.size());
            }
        }
        StackStructures.Linked linked = new StackStructures.Linked(); StackStructures.MinStack minimum = new StackStructures.MinStack(); List<Integer> model = new ArrayList<>();
        for (int op = 0; op < 20000; op++) {
            if (model.isEmpty() || random.nextBoolean()) { int value = random.nextInt(11) - 5; linked.push(value); minimum.push(value); model.add(value); }
            else { check(linked.pop().equals(last(model))); check(minimum.pop() == model.remove(model.size() - 1)); }
            check(linked.size() == model.size()); check(minimum.size() == model.size()); check(linked.peek().equals(last(model)));
            if (!model.isEmpty()) { check(minimum.top() == model.get(model.size() - 1)); check(minimum.minimum() == model.stream().mapToInt(Integer::intValue).min().orElseThrow()); }
        }
        StackStructures.MinStack empty = new StackStructures.MinStack(); rejects(empty::pop); rejects(empty::top); rejects(empty::minimum); rejects(() -> new StackStructures.Fixed(-1));
        empty.push(Integer.MAX_VALUE); empty.push(Integer.MIN_VALUE); empty.push(Integer.MIN_VALUE); empty.pop(); check(empty.minimum() == Integer.MIN_VALUE); empty.pop(); check(empty.minimum() == Integer.MAX_VALUE);
        char[] brackets = {'(',')','[',']','{','}'};
        for (int length = 0; length <= 6; length++) {
            int count = (int) Math.pow(6, length);
            for (int mask = 0; mask < count; mask++) {
                int number = mask; StringBuilder text = new StringBuilder();
                for (int i = 0; i < length; i++) { text.append(brackets[number % 6]); number /= 6; }
                check(StackStructures.balanced(text.toString()) == bracketOracle(text.toString()));
            }
        }
        rejects(() -> StackStructures.balanced("a"));
        for (int trial = 0; trial < 2000; trial++) {
            int[] a = new int[random.nextInt(21)]; for (int i = 0; i < a.length; i++) a[i] = random.nextInt(9) - 4;
            int[] saved = a.clone();
            for (boolean right : new boolean[]{false,true}) for (boolean greater : new boolean[]{false,true}) {
                int[] got = MonotonicStacks.nearest(a, right, greater);
                for (int i = 0; i < a.length; i++) check(got[i] == neighbor(a, i, right, greater));
            }
            int[] spans = MonotonicStacks.stockSpan(a), days = MonotonicStacks.dailyTemperatures(a);
            for (int i = 0; i < a.length; i++) {
                int span = 1; while (i - span >= 0 && a[i - span] <= a[i]) span++;
                int warmer = neighbor(a, i, true, true); check(spans[i] == span); check(days[i] == (warmer < 0 ? 0 : warmer - i));
            }
            check(Arrays.equals(a, saved));
            for (int i = 0; i < a.length; i++) a[i] = random.nextInt(10);
            check(MonotonicStacks.histogram(a) == histogramOracle(a));
        }
        check(MonotonicStacks.histogram(new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE}) == 4294967294L);
        rejects(() -> MonotonicStacks.histogram(new int[]{1,-1}));
        for (int rows = 0; rows <= 4; rows++) for (int cols = 0; cols <= 4; cols++) for (int trial = 0; trial < 100; trial++) {
            int[][] matrix = new int[rows][cols]; for (int[] row : matrix) for (int c = 0; c < cols; c++) row[c] = random.nextInt(2);
            check(MonotonicStacks.maximalRectangle(matrix) == matrixOracle(matrix));
        }
        rejects(() -> MonotonicStacks.maximalRectangle(new int[][]{{1},{1,0}})); rejects(() -> MonotonicStacks.maximalRectangle(new int[][]{{2}}));
        for (int trial = 0; trial < 5000; trial++) {
            int[] a = new int[random.nextInt(20)];
            for (int i = 0; i < a.length; i++) { int v = 1 + random.nextInt(10); a[i] = random.nextBoolean() ? v : -v; }
            int[] saved = a.clone(); check(Arrays.equals(StackSimulations.asteroids(a), asteroidOracle(a))); check(Arrays.equals(a, saved));
        }
        check(Arrays.equals(StackSimulations.asteroids(new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE}), new int[]{Integer.MIN_VALUE})); rejects(() -> StackSimulations.asteroids(new int[]{0}));
        System.out.println("Stack structure / bracket reduction / nearest / rectangle / collision oracle checks passed: " + checks);
    }
}
