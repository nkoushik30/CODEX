import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

/** Half-open interval coverage, grouping equal coordinates before the next slab. */
public final class SweepLine {
    private SweepLine() { }
    public record Interval(long start, long end) {
        public Interval { if (start > end) throw new IllegalArgumentException("reversed interval"); }
    }
    public record Slab(long start, long end, long active) { }
    public record Result(BigInteger unionLength, long maximumOverlap, List<Slab> positiveSlabs) { }
    public static Result coverage(List<Interval> intervals) {
        TreeMap<Long,Long> events = new TreeMap<>();
        for (Interval interval : intervals) if (interval.start() < interval.end()) {
            events.merge(interval.start(), 1L, Long::sum); events.merge(interval.end(), -1L, Long::sum);
        }
        BigInteger length = BigInteger.ZERO; long active = 0, maximum = 0; Long previous = null;
        List<Slab> slabs = new ArrayList<>();
        for (var event : events.entrySet()) {
            long coordinate = event.getKey();
            if (previous != null && active > 0) {
                length = length.add(BigInteger.valueOf(coordinate).subtract(BigInteger.valueOf(previous)));
                slabs.add(new Slab(previous, coordinate, active));
            }
            active += event.getValue(); maximum = Math.max(maximum, active); previous = coordinate;
        }
        return new Result(length, maximum, List.copyOf(slabs));
    }
    public static void main(String[] args) {
        System.out.println(coverage(List.of(new Interval(1, 4), new Interval(2, 5), new Interval(5, 7))));
        System.out.println(coverage(List.of(new Interval(Long.MIN_VALUE, Long.MAX_VALUE))).unionLength());
    }
}
