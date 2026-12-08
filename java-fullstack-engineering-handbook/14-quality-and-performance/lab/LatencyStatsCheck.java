public final class LatencyStatsCheck {
    public static void main(String[] args) {
        check(LatencyStats.percentile(new double[]{9, 1, 5, 3}, 50) == 3, "p50 nearest rank");
        check(LatencyStats.percentile(new double[]{9, 1, 5, 3}, 100) == 9, "p100");
        try { LatencyStats.percentile(new double[]{1}, 0); throw new AssertionError("invalid percentile accepted"); }
        catch (IllegalArgumentException expected) { }
    }
    private static void check(boolean ok, String message) { if (!ok) throw new AssertionError(message); }
}
