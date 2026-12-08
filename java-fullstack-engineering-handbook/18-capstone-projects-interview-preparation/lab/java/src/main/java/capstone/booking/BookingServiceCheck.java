package capstone.booking;

import java.time.Instant;

public final class BookingServiceCheck {
    public static void main(String[] args) {
        BookingService service = new BookingService();
        Instant start = Instant.parse("2026-12-10T10:00:00Z");
        Instant end = Instant.parse("2026-12-10T11:00:00Z");
        var first = service.book("request-1", "provider-1", "customer-1", start, end);
        check(first.created(), "first request creates booking");
        check(!service.book("request-1", "provider-1", "customer-1", start, end).created(), "retry is idempotent");
        try {
            service.book("request-2", "provider-1", "customer-2", start, end);
            throw new AssertionError("overlap was accepted");
        } catch (IllegalStateException expected) { }
        check(service.cancel(first.booking().id(), "customer-1").status() == BookingService.Status.CANCELLED,
                "owner cancels booking");
        check(service.book("request-3", "provider-1", "customer-2", start, end).created(),
                "cancelled slot can be booked");
    }
    private static void check(boolean ok, String message) {
        if (!ok) throw new AssertionError(message);
    }
}
