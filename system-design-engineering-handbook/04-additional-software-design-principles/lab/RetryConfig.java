package lab;

public record RetryConfig(int maxAttempts, long baseDelayMillis, long maxDelayMillis) {
    public RetryConfig {
        if (maxAttempts < 1 || baseDelayMillis < 1 || maxDelayMillis < baseDelayMillis)
            throw new IllegalArgumentException("retry configuration is inconsistent");
    }

    public long delayCeilingMillis(int retryIndex) {
        if (retryIndex < 0 || retryIndex >= maxAttempts) throw new IllegalArgumentException("retry index out of range");
        long delay = baseDelayMillis;
        for (int i = 0; i < retryIndex && delay < maxDelayMillis; i++)
            delay = delay > maxDelayMillis / 2 ? maxDelayMillis : Math.min(maxDelayMillis, delay * 2);
        return delay;
    }
}
