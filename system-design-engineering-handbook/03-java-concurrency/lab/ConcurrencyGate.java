package lab;

import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicBoolean;

public final class ConcurrencyGate {
    private final Semaphore permits;

    public ConcurrencyGate(int maximumConcurrent) {
        if (maximumConcurrent < 1) throw new IllegalArgumentException("maximumConcurrent must be positive");
        permits = new Semaphore(maximumConcurrent);
    }

    public Permit tryAcquire() {
        return permits.tryAcquire() ? new Permit() : null;
    }

    public final class Permit implements AutoCloseable {
        private final AtomicBoolean closed = new AtomicBoolean();
        private Permit() {}
        @Override public void close() {
            if (closed.compareAndSet(false, true)) permits.release();
        }
    }
}
