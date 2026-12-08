public final class RetryPolicy {
    private RetryPolicy() {}
    public static long delayMillis(int attempt, long baseMillis, long capMillis, double jitterFraction, double randomUnit) {
        if (attempt < 1 || baseMillis <= 0 || capMillis <= 0 || jitterFraction < 0 || jitterFraction > 1 || randomUnit < 0 || randomUnit > 1) {
            throw new IllegalArgumentException("invalid retry policy");
        }
        int shift = Math.min(attempt - 1, 60);
        long raw = Math.min(capMillis, baseMillis > (Long.MAX_VALUE >> shift) ? capMillis : baseMillis << shift);
        double jittered = raw * (1 - jitterFraction + 2 * jitterFraction * randomUnit);
        return Math.min(capMillis, (long) jittered);
    }
}
