package handbook.objects;

import java.util.Objects;
import java.util.Random;

public final class StockLotChecks {
    private StockLotChecks() {}

    public static void main(String[] args) {
        equal(new StockLot.Snapshot("BK-1", "A1", 0), new StockLot("BK-1", "A1").snapshot());
        equal(new StockLot.Snapshot("BK-1", "A1", 4), new StockLot("BK-1", "A1", 4).snapshot());
        fails(IllegalArgumentException.class, () -> new StockLot(null, "A1", 1));
        fails(IllegalArgumentException.class, () -> new StockLot("bk", "A1", 1));
        fails(IllegalArgumentException.class, () -> new StockLot("BK", "a1", 1));
        fails(IllegalArgumentException.class, () -> new StockLot("BK", "A1", -1));
        fails(IllegalArgumentException.class, () -> new StockLot("BK", "A1", StockLot.MAX_UNITS + 1));
        var lot = new StockLot("BK", "A1", StockLot.MAX_UNITS - 1);
        lot.add(1);
        equal(StockLot.MAX_UNITS, lot.snapshot().quantity());
        fails(IllegalStateException.class, () -> lot.add(Integer.MAX_VALUE));
        equal(StockLot.MAX_UNITS, lot.snapshot().quantity());
        equal(false, lot.take(StockLot.MAX_UNITS + 1));
        equal(StockLot.MAX_UNITS, lot.snapshot().quantity());
        equal(true, lot.take(StockLot.MAX_UNITS));
        equal(0, lot.snapshot().quantity());
        fails(IllegalArgumentException.class, () -> lot.take(0));
        fails(IllegalArgumentException.class, () -> lot.add(-1));
        var mirror = lot;
        var other = new StockLot("BK", "A1");
        var old = lot.snapshot();
        mirror.add(3);
        equal(3, lot.snapshot().quantity());
        equal(0, other.snapshot().quantity());
        equal(0, old.quantity());
        var random = new Random(121);
        var item = new StockLot("X", "B1");
        int expected = 0;
        for (int i = 0; i < 400; i++) {
            int amount = 1 + random.nextInt(500);
            if (random.nextBoolean()) {
                if (amount <= StockLot.MAX_UNITS - expected) {
                    item.add(amount);
                    expected += amount;
                } else {
                    fails(IllegalStateException.class, () -> item.add(amount));
                }
            } else {
                boolean accepted = amount <= expected;
                equal(accepted, item.take(amount));
                if (accepted) expected -= amount;
            }
            equal(expected, item.snapshot().quantity());
        }
        System.out.println("19 constructor, state and ownership checks; 400 deterministic transitions passed.");
    }

    private static void fails(Class<? extends RuntimeException> expected, Runnable work) {
        try {
            work.run();
        } catch (RuntimeException failure) {
            if (expected.isInstance(failure)) return;
            throw failure;
        }
        throw new AssertionError("Expected " + expected.getSimpleName());
    }

    private static void equal(Object expected, Object actual) {
        if (!Objects.equals(expected, actual)) throw new AssertionError("Expected " + expected + ", got " + actual);
    }
}
