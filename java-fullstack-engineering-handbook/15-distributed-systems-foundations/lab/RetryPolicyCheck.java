public final class RetryPolicyCheck {
    public static void main(String[] args) {
        check(RetryPolicy.delayMillis(1, 100, 5000, 0, .5) == 100, "first retry");
        check(RetryPolicy.delayMillis(4, 100, 500, 0, .5) == 500, "cap");
        check(RetryPolicy.delayMillis(2, 100, 5000, .25, 0) < RetryPolicy.delayMillis(2, 100, 5000, .25, 1), "jitter");
        try { RetryPolicy.delayMillis(0, 1, 10, 0, .5); throw new AssertionError("invalid attempt accepted"); }
        catch (IllegalArgumentException expected) { }
    }
    private static void check(boolean ok, String message) { if (!ok) throw new AssertionError(message); }
}
