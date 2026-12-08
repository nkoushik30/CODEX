package lab;

import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

public final class BehaviorPatterns {
    private BehaviorPatterns() {}
    public interface Discount { int apply(int cents); }
    public static final class BasisPointDiscount implements Discount {
        private final int basisPoints;
        public BasisPointDiscount(int basisPoints) {
            if (basisPoints < 0 || basisPoints > 10_000) throw new IllegalArgumentException("invalid basis points");
            this.basisPoints = basisPoints;
        }
        @Override public int apply(int cents) {
            if (cents < 0) throw new IllegalArgumentException("negative price");
            return Math.toIntExact((long)cents * (10_000 - basisPoints) / 10_000);
        }
    }
    public static final class PricePublisher {
        private final List<Consumer<Integer>> listeners;
        public PricePublisher(List<Consumer<Integer>> listeners) { this.listeners = List.copyOf(listeners); }
        public void publish(int cents) {
            if (cents < 0) throw new IllegalArgumentException("negative price");
            listeners.forEach(listener -> listener.accept(cents));
        }
    }
    public static Discount requireDiscount(Discount discount) { return Objects.requireNonNull(discount); }
}
