package lab;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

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
        Reservation raced = new Reservation("r-race");
        CountDownLatch ready = new CountDownLatch(2);
        CountDownLatch start = new CountDownLatch(1);
        try (ExecutorService workers = Executors.newFixedThreadPool(2)) {
            Future<Boolean> confirm = workers.submit(() -> transition(raced, true, ready, start));
            Future<Boolean> cancel = workers.submit(() -> transition(raced, false, ready, start));
            ready.await();
            start.countDown();
            assert confirm.get() ^ cancel.get();
        } catch (Exception failure) {
            throw new AssertionError("concurrent lifecycle check failed", failure);
        }
        assert raced.status() == Reservation.Status.CONFIRMED || raced.status() == Reservation.Status.CANCELLED;
        System.out.println("reservation checks passed: 7");
    }

    private static boolean transition(Reservation reservation, boolean confirm,
                                      CountDownLatch ready, CountDownLatch start) {
        ready.countDown();
        try {
            start.await();
            if (confirm) reservation.confirm(); else reservation.cancel();
            return true;
        } catch (IllegalStateException expectedLoser) {
            return false;
        } catch (InterruptedException interrupted) {
            Thread.currentThread().interrupt();
            throw new AssertionError(interrupted);
        }
    }
}
