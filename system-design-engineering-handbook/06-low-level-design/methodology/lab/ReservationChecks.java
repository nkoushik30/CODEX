package lab;

public final class ReservationChecks {
    private ReservationChecks() {}
    public static void main(String[] args) {
        Reservation r = new Reservation("r-1");
        r.confirm();
        assert r.state() == Reservation.State.CONFIRMED;
        boolean rejected = false;
        try { r.cancel(); } catch (IllegalStateException expected) { rejected = true; }
        assert rejected;
        Reservation c = new Reservation("r-2"); c.cancel(); c.cancel();
        assert c.state() == Reservation.State.CANCELLED;
        System.out.println("LLD methodology checks passed: 3");
    }
}
