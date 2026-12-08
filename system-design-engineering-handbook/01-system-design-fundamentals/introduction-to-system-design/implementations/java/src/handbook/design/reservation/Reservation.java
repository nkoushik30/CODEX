package handbook.design.reservation;

import java.util.Objects;

public final class Reservation {
    private Reservation() {
    }

    public record Request(String clientId, String requestKey, String sku, int quantity) {
        public Request {
            checkIdentifier(clientId, "clientId");
            checkIdentifier(requestKey, "requestKey");
            checkIdentifier(sku, "sku");
            if (quantity <= 0) {
                throw new IllegalArgumentException("quantity must be positive");
            }
        }
    }

    public enum Status {
        RESERVED, UNAVAILABLE, UNKNOWN_ITEM, KEY_CONFLICT
    }

    public record Result(Status status) {
        public Result {
            Objects.requireNonNull(status, "status");
        }
    }

    private static void checkIdentifier(String value, String field) {
        if (value == null || value.length() > 64 || !value.matches("[A-Za-z0-9_-]+")) {
            throw new IllegalArgumentException(field + " must be an identifier of 1 to 64 characters");
        }
    }
}
