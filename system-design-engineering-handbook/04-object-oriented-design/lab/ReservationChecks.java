package lab;

public final class ReservationChecks {
    private ReservationChecks() {}
    public static void main(String[] args) {
        Reservation reservation = new Reservation("r-1");
        assert reservation.status() == Reservation.Status.PENDING;
        reservation.confirm();
        reservation.confirm();
        assert reservation.status() == Reservation.Status.CONFIRMED;
        boolean invalid = false;
        try { reservation.cancel(); } catch (IllegalStateException expected) { invalid = true; }
        assert invalid;
        Reservation cancelled = new Reservation("r-2");
        cancelled.cancel();
        cancelled.cancel();
        assert cancelled.status() == Reservation.Status.CANCELLED;
        System.out.println("reservation checks passed: 5");
    }
}
