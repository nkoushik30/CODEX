public final class CircuitBreaker {
    public enum State { CLOSED, OPEN, HALF_OPEN }
    private final int threshold;
    private final long cooldownMillis;
    private int failures;
    private long openedAt;
    private State state = State.CLOSED;

    public CircuitBreaker(int threshold, long cooldownMillis) {
        if (threshold < 1 || cooldownMillis < 0) throw new IllegalArgumentException();
        this.threshold = threshold; this.cooldownMillis = cooldownMillis;
    }
    public boolean allow(long nowMillis) {
        if (state == State.OPEN && nowMillis - openedAt >= cooldownMillis) state = State.HALF_OPEN;
        return state != State.OPEN;
    }
    public void success() { state = State.CLOSED; failures = 0; }
    public void failure(long nowMillis) {
        if (state == State.HALF_OPEN || ++failures >= threshold) { state = State.OPEN; openedAt = nowMillis; }
    }
    public State state() { return state; }
}
