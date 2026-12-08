package handbook.fundamentals;

import java.util.Objects;
import java.util.Optional;

public final class ShelfScan {
    public static final int UNAVAILABLE = -1;

    private ShelfScan() {}

    public record Summary(long units, long emptyBins, long unavailableBins) {}
    public record Position(int row, int column, int units) {}

    public static long availableUnits(int[] shelf) {
        Objects.requireNonNull(shelf, "shelf");
        long units = 0;
        for (int count : shelf) {
            checkCount(count);
            if (count == UNAVAILABLE) continue;
            units = Math.addExact(units, count);
        }
        return units;
    }

    public static long availableUnits(int[][] room) {
        return summarize(room).units();
    }

    public static Summary summarize(int[][] room) {
        Objects.requireNonNull(room, "room");
        long units = 0;
        long empty = 0;
        long unavailable = 0;
        for (int[] shelf : room) {
            for (int count : Objects.requireNonNull(shelf, "shelf")) {
                checkCount(count);
                if (count == UNAVAILABLE) {
                    unavailable++;
                    continue;
                }
                if (count == 0) empty++;
                units = Math.addExact(units, count);
            }
        }
        return new Summary(units, empty, unavailable);
    }

    /** Checks the visited prefix only and returns the first row-major match. */
    public static Optional<Position> firstAtLeast(int[][] room, int minimum) {
        Objects.requireNonNull(room, "room");
        if (minimum < 1) throw new IllegalArgumentException("minimum must be positive");
        for (int row = 0; row < room.length; row++) {
            int[] shelf = Objects.requireNonNull(room[row], "shelf");
            for (int column = 0; column < shelf.length; column++) {
                int count = shelf[column];
                checkCount(count);
                if (count >= minimum) return Optional.of(new Position(row, column, count));
            }
        }
        return Optional.empty();
    }

    public static int nextAvailableIndex(int[] shelf, int start) {
        Objects.requireNonNull(shelf, "shelf");
        if (start < 0 || start > shelf.length) throw new IndexOutOfBoundsException(start);
        int index = start;
        while (index < shelf.length) {
            int count = shelf[index];
            checkCount(count);
            if (count > 0) return index;
            index++;
        }
        return -1;
    }

    private static void checkCount(int count) {
        if (count < UNAVAILABLE) throw new IllegalArgumentException("invalid bin count");
    }
}
