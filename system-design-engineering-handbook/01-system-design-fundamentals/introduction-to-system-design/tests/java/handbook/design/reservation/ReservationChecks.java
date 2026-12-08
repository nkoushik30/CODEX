package handbook.design.reservation;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

import handbook.design.reservation.Reservation.Request;
import handbook.design.reservation.Reservation.Status;

public final class ReservationChecks {
    private ReservationChecks() {
    }

    public static void main(String[] args) throws Exception {
        check("first reservation changes stock", () -> {
            var store = new InMemoryReservationStore(Map.of("book", 3));
            equal(Status.RESERVED, store.reserve(new Request("a", "k", "book", 2)).status());
            equal(1, store.remaining("book"));
        });
        check("identical replay returns recorded result", () -> {
            var store = new InMemoryReservationStore(Map.of("book", 1));
            var request = new Request("a", "k", "book", 1);
            equal(store.reserve(request), store.reserve(request));
            equal(0, store.remaining("book"));
        });
        check("changed request conflicts", () -> {
            var store = new InMemoryReservationStore(Map.of("book", 2));
            store.reserve(new Request("a", "k", "book", 1));
            equal(Status.KEY_CONFLICT, store.reserve(new Request("a", "k", "book", 2)).status());
            equal(1, store.remaining("book"));
        });
        check("key scope is per client", () -> {
            var store = new InMemoryReservationStore(Map.of("book", 2));
            equal(Status.RESERVED, store.reserve(new Request("a", "k", "book", 1)).status());
            equal(Status.RESERVED, store.reserve(new Request("b", "k", "book", 1)).status());
            equal(0, store.remaining("book"));
        });
        check("rejected outcomes are stable", () -> {
            var store = new InMemoryReservationStore(Map.of("book", 1));
            var tooMany = new Request("a", "k", "book", 2);
            equal(Status.UNAVAILABLE, store.reserve(tooMany).status());
            equal(Status.UNAVAILABLE, store.reserve(tooMany).status());
            equal(Status.UNKNOWN_ITEM, store.reserve(new Request("a", "other", "pen", 1)).status());
            equal(1, store.remaining("book"));
        });
        check("invalid input is rejected", () -> {
            rejects(() -> new Request("a", "k", "book", 0));
            rejects(() -> new Request("a", " ", "book", 1));
            rejects(() -> new InMemoryReservationStore(Map.of("book", -1)));
        });
        check("inventory is copied at construction", () -> {
            Map<String, Integer> starting = new HashMap<>(Map.of("book", 1));
            var store = new InMemoryReservationStore(starting);
            starting.put("book", 9);
            equal(1, store.remaining("book"));
        });
        check("competing calls cannot oversell", () -> {
            var store = new InMemoryReservationStore(Map.of("book", 3));
            var results = race(i -> store.reserve(new Request("a", "key-" + i, "book", 1)).status());
            equal(3L, results.stream().filter(s -> s == Status.RESERVED).count());
            equal(5L, results.stream().filter(s -> s == Status.UNAVAILABLE).count());
            equal(0, store.remaining("book"));
        });
        check("concurrent replays apply one mutation", () -> {
            var store = new InMemoryReservationStore(Map.of("book", 3));
            var one = new Request("a", "k", "book", 1);
            var results = race(i -> store.reserve(one).status());
            equal(8L, results.stream().filter(s -> s == Status.RESERVED).count());
            equal(2, store.remaining("book"));
        });
        check("capacity units and multiplicative storage", () -> {
            var result = TrafficEnvelope.estimate(240_000, 10, 72_000, 400, 30, 3);
            equal(new BigInteger("2592000000"), result.retainedConfirmationBytes());
            closeTo("2.7777777778", result.averageRequestsPerSecond());
            closeTo("27.7777777778", result.peakRequestsPerSecond());
            equal(BigInteger.ZERO, TrafficEnvelope.estimate(0, 1, 0, 1, 1, 1).retainedConfirmationBytes());
            rejects(() -> TrafficEnvelope.estimate(1, 1, 2, 1, 1, 1));
        });
    }

    private static List<Status> race(IndexedStatus task) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(8);
        CountDownLatch ready = new CountDownLatch(8);
        CountDownLatch start = new CountDownLatch(1);
        try {
            List<Future<Status>> futures = new ArrayList<>();
            for (int i = 0; i < 8; i++) {
                int index = i;
                Callable<Status> call = () -> {
                    ready.countDown();
                    if (!start.await(5, TimeUnit.SECONDS)) {
                        throw new IllegalStateException("start timed out");
                    }
                    return task.apply(index);
                };
                futures.add(pool.submit(call));
            }
            if (!ready.await(5, TimeUnit.SECONDS)) {
                throw new AssertionError("workers did not become ready");
            }
            start.countDown();
            List<Status> results = new ArrayList<>();
            for (Future<Status> future : futures) {
                results.add(future.get(5, TimeUnit.SECONDS));
            }
            return results;
        } finally {
            start.countDown();
            pool.shutdownNow();
        }
    }

    private static void check(String name, Checked task) throws Exception {
        task.run();
        System.out.println("PASS " + name);
    }

    private static void equal(Object expected, Object actual) {
        if (!Objects.equals(expected, actual)) {
            throw new AssertionError("expected " + expected + " but got " + actual);
        }
    }

    private static void closeTo(String expected, BigDecimal actual) {
        if (actual.subtract(new BigDecimal(expected)).abs().compareTo(new BigDecimal("0.000000001")) > 0) {
            throw new AssertionError("expected approximately " + expected + " but got " + actual);
        }
    }

    private static void rejects(Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError("invalid input was accepted");
    }

    @FunctionalInterface
    private interface Checked {
        void run() throws Exception;
    }

    @FunctionalInterface
    private interface IndexedStatus {
        Status apply(int index);
    }
}
