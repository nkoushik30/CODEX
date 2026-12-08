package lab;

import java.util.concurrent.atomic.AtomicLong;

public final class AspectChecks {
    private AspectChecks() {}
    public static void main(String[] args) {
        AtomicLong clock = new AtomicLong(10), elapsed = new AtomicLong(-1);
        TimedOperation<String> op = new TimedOperation<>(() -> { clock.addAndGet(7); return "ok"; }, elapsed::set, clock::get);
        assert op.get().equals("ok"); assert elapsed.get() == 7;
        boolean propagated = false;
        try { new TimedOperation<String>(() -> { throw new IllegalStateException("failure"); }, elapsed::set, clock::get).get(); }
        catch (IllegalStateException expected) { propagated = true; }
        assert propagated;
        System.out.println("AOP boundary checks passed: 3");
    }
}
