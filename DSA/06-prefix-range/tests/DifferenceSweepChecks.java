import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public final class DifferenceSweepChecks {
    private static int checks;
    private DifferenceSweepChecks() { }
    private static void equal(Object actual, Object expected) { checks++; if (!actual.equals(expected)) throw new AssertionError(actual + " != " + expected); }
    public static void main(String[] args) {
        Random random = new Random(7602);
        for (int trial = 0; trial < 300; trial++) {
            int length = random.nextInt(16); DifferenceUpdates.Array difference = new DifferenceUpdates.Array(length); long[] expected = new long[length];
            for (int update = 0; update < 30; update++) {
                int a = random.nextInt(length + 1), b = random.nextInt(length + 1), left = Math.min(a, b), right = Math.max(a, b), delta = random.nextInt(21) - 10;
                difference.add(left, right, delta); for (int i = left; i < right; i++) expected[i] += delta;
                equal(Arrays.equals(difference.materialize(), expected), true);
            }
            int rows = random.nextInt(6), columns = random.nextInt(6); DifferenceUpdates.Grid grid = new DifferenceUpdates.Grid(rows, columns); long[][] reference = new long[rows][columns];
            for (int update = 0; update < 20; update++) {
                int a = random.nextInt(rows + 1), b = random.nextInt(rows + 1), c = random.nextInt(columns + 1), d = random.nextInt(columns + 1);
                int top = Math.min(a, b), bottom = Math.max(a, b), left = Math.min(c, d), right = Math.max(c, d), delta = random.nextInt(21) - 10;
                grid.add(top, left, bottom, right, delta);
                for (int r = top; r < bottom; r++) for (int col = left; col < right; col++) reference[r][col] += delta;
                equal(Arrays.deepEquals(grid.materialize(), reference), true);
            }
            List<SweepLine.Interval> intervals = new ArrayList<>();
            for (int i = random.nextInt(16); i > 0; i--) { int a = random.nextInt(11) - 5, b = random.nextInt(11) - 5; intervals.add(new SweepLine.Interval(Math.min(a, b), Math.max(a, b))); }
            long union = 0, maximum = 0; SweepLine.Result result = SweepLine.coverage(intervals);
            for (int point = -5; point < 5; point++) {
                long active = 0; for (SweepLine.Interval interval : intervals) if (interval.start() <= point && point < interval.end()) active++;
                if (active > 0) union++; maximum = Math.max(maximum, active);
                long represented = 0;
                for (SweepLine.Slab slab : result.positiveSlabs()) if (slab.start() <= point && point < slab.end()) represented += slab.active();
                equal(represented, active);
            }
            equal(result.unionLength(), BigInteger.valueOf(union)); equal(result.maximumOverlap(), maximum);
        }
        DifferenceUpdates.Array atomic = new DifferenceUpdates.Array(2); atomic.add(1, 2, Long.MIN_VALUE);
        try { atomic.add(0, 1, 1); throw new AssertionError(); } catch (ArithmeticException expected) { checks++; }
        equal(Arrays.equals(atomic.materialize(), new long[]{0, Long.MIN_VALUE}), true);
        atomic.add(0, 0, Long.MIN_VALUE); equal(Arrays.equals(atomic.materialize(), new long[]{0, Long.MIN_VALUE}), true);
        DifferenceUpdates.Grid atomicGrid = new DifferenceUpdates.Grid(1, 2); atomicGrid.add(0, 1, 1, 2, Long.MIN_VALUE);
        try { atomicGrid.add(0, 0, 1, 1, 1); throw new AssertionError(); } catch (ArithmeticException expected) { checks++; }
        equal(Arrays.deepEquals(atomicGrid.materialize(), new long[][]{{0, Long.MIN_VALUE}}), true);
        for (long value : new long[]{Long.MIN_VALUE, Long.MAX_VALUE}) {
            DifferenceUpdates.Grid whole = new DifferenceUpdates.Grid(2, 2); whole.add(0, 0, 2, 2, value);
            equal(Arrays.deepEquals(whole.materialize(), new long[][]{{value, value}, {value, value}}), true);
        }
        DifferenceUpdates.Array overflow = new DifferenceUpdates.Array(2); overflow.add(0, 2, Long.MAX_VALUE); overflow.add(1, 2, 1);
        try { overflow.materialize(); throw new AssertionError(); } catch (ArithmeticException expected) { checks++; }
        SweepLine.Result huge = SweepLine.coverage(List.of(new SweepLine.Interval(Long.MIN_VALUE, Long.MAX_VALUE)));
        equal(huge.unionLength(), BigInteger.ONE.shiftLeft(64).subtract(BigInteger.ONE)); equal(huge.maximumOverlap(), 1L);
        equal(SweepLine.coverage(List.of(new SweepLine.Interval(1, 3), new SweepLine.Interval(3, 5))).maximumOverlap(), 1L);
        equal(SweepLine.coverage(List.of(new SweepLine.Interval(0, 0))).unionLength(), BigInteger.ZERO);
        try { new SweepLine.Interval(2, 1); throw new AssertionError(); } catch (IllegalArgumentException expected) { checks++; }
        System.out.println("Difference update / sweep independent oracle checks passed: " + checks);
    }
}
