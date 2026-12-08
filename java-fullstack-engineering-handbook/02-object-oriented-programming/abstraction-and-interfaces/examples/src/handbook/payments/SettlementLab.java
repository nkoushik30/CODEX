package handbook.payments;

import java.util.Objects;

public final class SettlementLab {
    private SettlementLab() {}

    public record PaymentRequest(String reference, long cents) {
        public PaymentRequest {
            if (reference == null || !reference.matches("[A-Z0-9-]{1,24}")) {
                throw new IllegalArgumentException("invalid payment reference");
            }
            if (cents < 1 || cents > 1_000_000_00L) {
                throw new IllegalArgumentException("invalid payment amount");
            }
        }
    }

    public record Receipt(String reference, String provider, String status) {}

    public sealed interface Result permits Accepted, Declined {
        String reference();
    }

    public record Accepted(String reference, Receipt receipt) implements Result {}
    public record Declined(String reference, String reason) implements Result {}

    @FunctionalInterface
    public interface PaymentGateway {
        Result charge(PaymentRequest request);

        static PaymentGateway validated(PaymentGateway gateway) {
            Objects.requireNonNull(gateway, "gateway");
            return request -> {
                PaymentRequest checked = Objects.requireNonNull(request, "request");
                Result result = Objects.requireNonNull(gateway.charge(checked), "gateway result");
                if (!checked.reference().equals(result.reference())) {
                    throw new IllegalStateException("gateway returned a different reference");
                }
                return result;
            };
        }

        default String describe(PaymentRequest request) {
            return request.reference() + ":" + request.cents();
        }
    }

    public abstract static class RecordingGateway implements PaymentGateway {
        private final String provider;
        private int calls;

        protected RecordingGateway(String provider) {
            this.provider = Objects.requireNonNull(provider, "provider");
        }

        protected abstract boolean approves(PaymentRequest request);

        @Override
        public final Result charge(PaymentRequest request) {
            Objects.requireNonNull(request, "request");
            calls++;
            if (!approves(request)) {
                return new Declined(request.reference(), "policy_declined");
            }
            return new Accepted(request.reference(),
                    new Receipt(request.reference(), provider, "accepted"));
        }

        public final int calls() {
            return calls;
        }
    }

    public static final class LocalGateway extends RecordingGateway {
        public LocalGateway() {
            super("local");
        }

        @Override
        protected boolean approves(PaymentRequest request) {
            return request.cents() <= 50_000;
        }
    }

    public static void main(String[] args) {
        PaymentGateway gateway = PaymentGateway.validated(new LocalGateway());
        Result result = gateway.charge(new PaymentRequest("ORDER-4", 2_500));
        System.out.println(result);
    }
}
