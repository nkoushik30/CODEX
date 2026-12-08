package capstone.booking;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/** In-memory teaching slice; a database transaction/constraint is needed in production. */
public final class BookingService {
    public enum Status { CONFIRMED, CANCELLED }
    public record Booking(String id, String providerId, String customerId,
                          Instant start, Instant end, Status status) {}
    public record Result(Booking booking, boolean created) {}
    private record Request(String providerId, String customerId, Instant start, Instant end) {}

    private final Map<String, Booking> bookings = new HashMap<>();
    private final Map<String, Request> idempotency = new HashMap<>();
    private final Map<String, String> idempotencyResults = new HashMap<>();

    public synchronized Result book(String key, String providerId, String customerId,
                                    Instant start, Instant end) {
        if (key == null || key.isBlank() || key.length() > 128)
            throw new IllegalArgumentException("idempotency key must contain 1..128 characters");
        if (providerId == null || providerId.isBlank() || customerId == null || customerId.isBlank())
            throw new IllegalArgumentException("provider and customer are required");
        Objects.requireNonNull(start, "start");
        Objects.requireNonNull(end, "end");
        if (!start.isBefore(end)) throw new IllegalArgumentException("start must precede end");

        Request request = new Request(providerId, customerId, start, end);
        Request prior = idempotency.get(key);
        if (prior != null) {
            if (!prior.equals(request)) throw new IllegalStateException("key reused with different request");
            return new Result(bookings.get(idempotencyResults.get(key)), false);
        }
        boolean conflict = bookings.values().stream().anyMatch(b ->
                b.status() == Status.CONFIRMED && b.providerId().equals(providerId)
                && start.isBefore(b.end()) && b.start().isBefore(end));
        if (conflict) throw new IllegalStateException("provider time is unavailable");
        Booking booking = new Booking(UUID.randomUUID().toString(), providerId, customerId,
                start, end, Status.CONFIRMED);
        bookings.put(booking.id(), booking);
        idempotency.put(key, request);
        idempotencyResults.put(key, booking.id());
        return new Result(booking, true);
    }

    public synchronized Booking cancel(String bookingId, String customerId) {
        Booking current = bookings.get(bookingId);
        if (current == null || !current.customerId().equals(customerId))
            throw new IllegalArgumentException("booking not found");
        if (current.status() == Status.CANCELLED) return current;
        Booking cancelled = new Booking(current.id(), current.providerId(), current.customerId(),
                current.start(), current.end(), Status.CANCELLED);
        bookings.put(bookingId, cancelled);
        return cancelled;
    }
}
