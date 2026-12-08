package lab;

public final class RetryConfigChecks {
    private RetryConfigChecks() {}
    public static void main(String[] args) {
        RetryConfig config = new RetryConfig(4, 100, 350);
        assert config.delayCeilingMillis(0) == 100;
        assert config.delayCeilingMillis(1) == 200;
        assert config.delayCeilingMillis(2) == 350;
        assert config.delayCeilingMillis(3) == 350;
        boolean invalid = false;
        try { new RetryConfig(0, 100, 100); } catch (IllegalArgumentException expected) { invalid = true; }
        assert invalid;
        System.out.println("design-principle checks passed: 5");
    }
}
