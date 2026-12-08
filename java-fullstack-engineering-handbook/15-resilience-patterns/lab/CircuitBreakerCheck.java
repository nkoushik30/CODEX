public final class CircuitBreakerCheck {
    public static void main(String[] args) {
        var breaker = new CircuitBreaker(2, 100);
        breaker.failure(0); breaker.failure(1);
        check(breaker.state() == CircuitBreaker.State.OPEN && !breaker.allow(50), "opens and rejects");
        check(breaker.allow(101) && breaker.state() == CircuitBreaker.State.HALF_OPEN, "cooldown probe");
        breaker.success(); check(breaker.state() == CircuitBreaker.State.CLOSED, "success closes");
        try { new CircuitBreaker(0, 1); throw new AssertionError("invalid threshold accepted"); }
        catch (IllegalArgumentException expected) { }
    }
    private static void check(boolean ok, String message) { if (!ok) throw new AssertionError(message); }
}
