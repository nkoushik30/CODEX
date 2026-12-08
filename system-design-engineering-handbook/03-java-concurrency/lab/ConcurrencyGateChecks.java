package lab;

public final class ConcurrencyGateChecks {
    private ConcurrencyGateChecks() {}
    public static void main(String[] args) {
        ConcurrencyGate gate = new ConcurrencyGate(1);
        ConcurrencyGate.Permit first = gate.tryAcquire();
        assert first != null;
        assert gate.tryAcquire() == null;
        first.close();
        first.close();
        assert gate.tryAcquire() != null;
        boolean invalid = false;
        try { new ConcurrencyGate(0); } catch (IllegalArgumentException expected) { invalid = true; }
        assert invalid;
        System.out.println("concurrency gate checks passed: 4");
    }
}
