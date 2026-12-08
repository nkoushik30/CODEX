package lab;

public final class LatencySummaryChecks {
    private LatencySummaryChecks() {}
    public static void main(String[] args) {
        long[] data = {10, 1, 4, 8, 2};
        assert LatencySummary.nearestRankPercentile(data, 0.5) == 4;
        assert LatencySummary.nearestRankPercentile(data, 0.95) == 10;
        assert data[0] == 10;
        boolean emptyRejected = false;
        try { LatencySummary.nearestRankPercentile(new long[0], 0.5); }
        catch (IllegalArgumentException expected) { emptyRejected = true; }
        assert emptyRejected;
        System.out.println("latency-summary checks passed: 4");
    }
}
