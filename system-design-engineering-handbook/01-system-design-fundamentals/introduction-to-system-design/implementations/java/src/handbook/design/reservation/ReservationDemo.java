package handbook.design.reservation;

import java.util.Locale;
import java.util.Map;

import handbook.design.reservation.Reservation.Request;

public final class ReservationDemo {
    private ReservationDemo() {
    }

    public static void main(String[] args) {
        InMemoryReservationStore store = new InMemoryReservationStore(Map.of("book", 3));
        Request original = new Request("reader-a", "order-1", "book", 2);
        System.out.println("first=" + store.reserve(original).status());
        System.out.println("replay=" + store.reserve(original).status());
        System.out.println("changed=" + store.reserve(new Request("reader-a", "order-1", "book", 1)).status());
        System.out.println("other=" + store.reserve(new Request("reader-b", "order-1", "book", 2)).status());
        System.out.println("remaining=" + store.remaining("book"));

        TrafficEnvelope.Envelope envelope = TrafficEnvelope.estimate(240_000, 10, 72_000, 400, 30, 3);
        System.out.printf(Locale.ROOT, "average_rps=%.2f peak_rps=%.2f retained_bytes=%s%n",
                envelope.averageRequestsPerSecond(), envelope.peakRequestsPerSecond(),
                envelope.retainedConfirmationBytes());
    }
}
