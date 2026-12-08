package handbook.fundamentals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.Optional;
import java.util.Random;

public final class ShelfChecks {
    private ShelfChecks() {}

    public static void main(String[] args) {
        int[][] room = {{0, -1, 3}, {}, {2, 8}};
        equal(new ShelfScan.Summary(13, 1, 1), ShelfScan.summarize(room));
        equal(new ShelfScan.Summary(0, 0, 0), ShelfScan.summarize(new int[0][]));
        equal(new ShelfScan.Summary(0, 0, 2), ShelfScan.summarize(new int[][]{{-1}, {-1}}));
        equal(4_294_967_294L, ShelfScan.availableUnits(new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE}));
        equal(13L, ShelfScan.availableUnits(room));
        equal(Optional.of(new ShelfScan.Position(0, 2, 3)), ShelfScan.firstAtLeast(room, 3));
        equal(Optional.of(new ShelfScan.Position(2, 1, 8)), ShelfScan.firstAtLeast(room, 4));
        equal(Optional.empty(), ShelfScan.firstAtLeast(room, 9));
        equal(Optional.of(new ShelfScan.Position(0, 0, 7)), ShelfScan.firstAtLeast(new int[][]{{7}, {-2}}, 7));
        error(IllegalArgumentException.class, () -> ShelfScan.summarize(new int[][]{{7}, {-2}}));
        error(NullPointerException.class, () -> ShelfScan.summarize(new int[][]{null}));
        error(IllegalArgumentException.class, () -> ShelfScan.firstAtLeast(room, 0));
        equal(2, ShelfScan.nextAvailableIndex(room[0], 0));
        equal(-1, ShelfScan.nextAvailableIndex(room[0], 3));
        error(IndexOutOfBoundsException.class, () -> ShelfScan.nextAvailableIndex(room[0], 4));
        cli(room, new String[]{"summary"}, 0, "units=13 empty=1 unavailable=1");
        cli(room, new String[]{"locate", "4"}, 0, "row=2 column=1 units=8");
        cli(room, new String[]{"locate", "9999999999"}, 2, "");
        cli(room, new String[]{"locate", "0"}, 2, "");
        cli(room, new String[]{}, 2, "");
        Random random = new Random(81);
        for (int i = 0; i < 200; i++) {
            int[][] floor = new int[random.nextInt(8)][];
            long units = 0;
            for (int row = 0; row < floor.length; row++) {
                floor[row] = new int[random.nextInt(9)];
                for (int bin = 0; bin < floor[row].length; bin++) {
                    int count = random.nextInt(15) - 1;
                    floor[row][bin] = count;
                    units += Math.max(0, count);
                }
            }
            equal(units, ShelfScan.summarize(floor).units());
        }
        System.out.println("20 shelf cases and 200 generated matrix comparisons passed.");
    }

    private static void cli(int[][] room, String[] args, int status, String output) {
        var out = new ByteArrayOutputStream();
        var err = new ByteArrayOutputStream();
        equal(status, ShelfCli.run(args, room, new PrintStream(out, true, StandardCharsets.UTF_8),
                new PrintStream(err, true, StandardCharsets.UTF_8)));
        equal(output, out.toString(StandardCharsets.UTF_8).strip());
        equal(status == 0 ? "" : "Usage: ShelfCli summary | locate <positive count>",
                err.toString(StandardCharsets.UTF_8).strip());
    }

    private static void error(Class<? extends RuntimeException> expected, Runnable action) {
        try {
            action.run();
        } catch (RuntimeException failure) {
            if (expected.isInstance(failure)) return;
            throw failure;
        }
        throw new AssertionError("Expected " + expected.getSimpleName());
    }

    private static void equal(Object expected, Object actual) {
        if (!Objects.equals(expected, actual)) throw new AssertionError("Expected " + expected + " but got " + actual);
    }
}
