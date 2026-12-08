package lab;

import java.util.Arrays;

public final class LatencySummary {
    private LatencySummary() {}

    public static long nearestRankPercentile(long[] observations, double percentile) {
        if (observations.length == 0 || percentile <= 0 || percentile > 1 || !Double.isFinite(percentile))
            throw new IllegalArgumentException("non-empty observations and percentile in (0,1] required");
        long[] sorted = observations.clone();
        for (long value : sorted) if (value < 0) throw new IllegalArgumentException("latency cannot be negative");
        Arrays.sort(sorted);
        int rank = (int) Math.ceil(percentile * sorted.length);
        return sorted[rank - 1];
    }
}
