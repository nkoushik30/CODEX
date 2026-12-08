package handbook.fundamentals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.Random;

public final class QuoteChecks {
    private QuoteChecks() {}

    public static void main(String[] args) {
        expect(new OrderQuote.Result(3_597, 360, 267, 3_504), OrderQuote.calculate(1_199, 3, 1_000, 825, 3));
        expect(new OrderQuote.Result(100, 0, 0, 100), OrderQuote.calculate(100, 1, 10_000, 900, 0));
        expect(new OrderQuote.Result(1, 1, 0, 0), OrderQuote.calculate(1, 1, 5_000, 0, OrderQuote.WHOLESALE));
        expect(Long.MAX_VALUE, OrderQuote.portion(Long.MAX_VALUE, 10_000));
        expect(0L, OrderQuote.portion(99, 0));
        expectFailure(IllegalArgumentException.class, () -> OrderQuote.calculate(10, 0, 0, 0, 0));
        expectFailure(IllegalArgumentException.class, () -> OrderQuote.calculate(10, 1, 0, 0, 4));
        expectFailure(IllegalArgumentException.class, () -> OrderQuote.calculate(10, 1, 0, 2_501, 0));
        expectFailure(ArithmeticException.class, () -> OrderQuote.calculate(Long.MAX_VALUE, 2, 0, 0, 0));
        expectFailure(ArithmeticException.class, () -> OrderQuote.calculate(Long.MAX_VALUE, 1, 0, 1, OrderQuote.TAXABLE));
        verifyCli(new String[]{"1199", "3", "1000", "825", "3"}, 0,
                "subtotal=3597 discount=360 tax=267 total=3504", "");
        verifyCli(new String[]{"-1", "1", "0", "0", "0"}, 2, "", "Invalid quote input");
        verifyCli(new String[]{"١", "1", "0", "0", "0"}, 2, "", "Invalid quote input");
        verifyCli(new String[]{"9223372036854775807", "2", "0", "0", "0"}, 1, "", "Quote exceeds supported range");
        verifyCli(new String[]{"1", "1", "0", "0", ""}, 2, "", "Invalid quote input");
        Random random = new Random(71);
        for (int i = 0; i < 1_000; i++) {
            long amount = random.nextLong() & Long.MAX_VALUE;
            int bps = random.nextInt(10_001);
            long reference = BigDecimal.valueOf(amount).multiply(BigDecimal.valueOf(bps))
                    .movePointLeft(4).setScale(0, RoundingMode.HALF_UP).longValueExact();
            expect(reference, OrderQuote.portion(amount, bps));
        }
        System.out.println("15 quote cases and 1000 decimal comparisons passed.");
    }

    private static void verifyCli(String[] args, int status, String out, String err) {
        var output = new ByteArrayOutputStream();
        var errors = new ByteArrayOutputStream();
        int actual = QuoteCli.run(args, new PrintStream(output, true, StandardCharsets.UTF_8),
                new PrintStream(errors, true, StandardCharsets.UTF_8));
        expect(status, actual);
        expect(out, output.toString(StandardCharsets.UTF_8).strip());
        expect(err, errors.toString(StandardCharsets.UTF_8).strip());
    }

    private static void expectFailure(Class<? extends RuntimeException> expected, Runnable action) {
        try {
            action.run();
        } catch (RuntimeException failure) {
            if (expected.isInstance(failure)) return;
            throw failure;
        }
        throw new AssertionError("Expected " + expected.getSimpleName());
    }

    private static void expect(Object wanted, Object actual) {
        if (!Objects.equals(wanted, actual)) throw new AssertionError("Expected " + wanted + " but got " + actual);
    }
}
