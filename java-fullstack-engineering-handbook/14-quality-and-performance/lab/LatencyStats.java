import java.util.Arrays;

public final class LatencyStats {
    private LatencyStats() {}
    public static double percentile(double[] samples, double percentile) {
        if (samples == null || samples.length == 0 || percentile <= 0 || percentile > 100) throw new IllegalArgumentException();
        double[] copy = samples.clone();
        for (double value : copy) if (!Double.isFinite(value) || value < 0) throw new IllegalArgumentException();
        Arrays.sort(copy);
        int rank = (int) Math.ceil(percentile / 100.0 * copy.length);
        return copy[Math.max(0, rank - 1)];
    }
}
