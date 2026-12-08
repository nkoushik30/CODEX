package handbook.fundamentals;

import java.io.PrintStream;

public final class ShelfCli {
    private ShelfCli() {}

    public static void main(String[] args) {
        int[][] fixture = {{0, -1, 3}, {}, {2, 8}};
        int status = run(args, fixture, System.out, System.err);
        if (status != 0) System.exit(status);
    }

    static int run(String[] args, int[][] room, PrintStream output, PrintStream errors) {
        if (args.length == 0) return usage(errors);
        return switch (args[0]) {
            case "summary", "sum" -> {
                if (args.length != 1) yield usage(errors);
                var totals = ShelfScan.summarize(room);
                output.println("units=" + totals.units() + " empty=" + totals.emptyBins()
                        + " unavailable=" + totals.unavailableBins());
                yield 0;
            }
            case "locate" -> {
                if (args.length != 2 || args[1].length() > 10 || !args[1].matches("[0-9]+")) yield usage(errors);
                int minimum;
                try {
                    minimum = Integer.parseInt(args[1]);
                } catch (NumberFormatException invalid) {
                    yield usage(errors);
                }
                if (minimum < 1) yield usage(errors);
                var match = ShelfScan.firstAtLeast(room, minimum);
                if (match.isEmpty()) {
                    output.println("not found");
                } else {
                    var bin = match.orElseThrow();
                    output.println("row=" + bin.row() + " column=" + bin.column() + " units=" + bin.units());
                }
                yield 0;
            }
            default -> usage(errors);
        };
    }

    private static int usage(PrintStream errors) {
        errors.println("Usage: ShelfCli summary | locate <positive count>");
        return 2;
    }
}
