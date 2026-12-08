package lab;

public final class ConcurrencyLabChecks {
    private ConcurrencyLabChecks() {}
    public static void main(String[] args) throws InterruptedException {
        assert ConcurrencyLab.countTasks(1_000, 8) == 1_000;
        assert ConcurrencyLab.countTasks(0, 2) == 0;
        boolean invalid = false;
        try { ConcurrencyLab.countTasks(2, 0); } catch (IllegalArgumentException expected) { invalid = true; }
        assert invalid;
        System.out.println("concurrency checks passed: 3");
    }
}
