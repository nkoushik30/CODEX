package lab;

import java.util.Objects;
import java.util.function.LongConsumer;
import java.util.function.Supplier;

public final class TimedOperation<T> implements Supplier<T> {
    private final Supplier<T> delegate;
    private final LongConsumer durationSink;
    private final LongSupplier clock;

    @FunctionalInterface public interface LongSupplier { long getAsLong(); }
    public TimedOperation(Supplier<T> delegate, LongConsumer durationSink, LongSupplier clock) {
        this.delegate = Objects.requireNonNull(delegate);
        this.durationSink = Objects.requireNonNull(durationSink);
        this.clock = Objects.requireNonNull(clock);
    }
    @Override public T get() {
        long start = clock.getAsLong();
        try { return delegate.get(); }
        finally { durationSink.accept(Math.max(0, clock.getAsLong() - start)); }
    }
}
