package handbook.fundamentals;

import java.io.PrintStream;
import java.util.Locale;

public final class QuoteCli {
    private QuoteCli() {}

    public static void main(String[] args) {
        int status = run(args, System.out, System.err);
        if (status != 0) System.exit(status);
    }

    static int run(String[] args, PrintStream output, PrintStream errors) {
        if (args.length != 5) {
            errors.println("Usage: QuoteCli <unit-cents> <quantity> <discount-bps> <tax-bps> <flags>");
            return 2;
        }
        try {
            var result = OrderQuote.calculate(parse(args[0]), Math.toIntExact(parse(args[1])),
                    Math.toIntExact(parse(args[2])), Math.toIntExact(parse(args[3])), Math.toIntExact(parse(args[4])));
            output.printf(Locale.ROOT, "subtotal=%d discount=%d tax=%d total=%d%n",
                    result.subtotal(), result.discount(), result.tax(), result.total());
            return 0;
        } catch (IllegalArgumentException invalid) {
            errors.println("Invalid quote input");
            return 2;
        } catch (ArithmeticException overflow) {
            errors.println("Quote exceeds supported range");
            return 1;
        }
    }

    private static long parse(String text) {
        if (text.length() > 19 || !text.matches("[0-9]+")) {
            throw new NumberFormatException("expected at most 19 ASCII digits");
        }
        return Long.parseLong(text);
    }
}
