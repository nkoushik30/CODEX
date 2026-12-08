package handbook.fundamentals;

public final class OrderQuote {
    public static final int BASIS_POINTS_PER_UNIT = 10_000;
    public static final int MAX_QUANTITY = 10_000;
    public static final int TAXABLE = 1;
    public static final int WHOLESALE = 1 << 1;
    private static final int ALLOWED_FLAGS = TAXABLE | WHOLESALE;

    private OrderQuote() {}

    public record Result(long subtotal, long discount, long tax, long total) {}

    public static Result calculate(long unitCents, int quantity, int discountBps, int taxBps, int flags) {
        if (unitCents < 0 || quantity < 1 || quantity > MAX_QUANTITY
                || discountBps < 0 || discountBps > BASIS_POINTS_PER_UNIT
                || taxBps < 0 || taxBps > 2_500 || (flags & ~ALLOWED_FLAGS) != 0) {
            throw new IllegalArgumentException("quote input outside supported range");
        }
        long subtotal = Math.multiplyExact(unitCents, quantity);
        int appliedDiscount = (flags & WHOLESALE) != 0 ? discountBps : 0;
        long discount = portion(subtotal, appliedDiscount);
        long discounted = subtotal - discount;
        long tax = (flags & TAXABLE) != 0 ? portion(discounted, taxBps) : 0;
        return new Result(subtotal, discount, tax, Math.addExact(discounted, tax));
    }

    // At most 10,000 basis points and a nonnegative amount. Split before multiplying.
    static long portion(long amount, int basisPoints) {
        long whole = amount / BASIS_POINTS_PER_UNIT * basisPoints;
        long fraction = amount % BASIS_POINTS_PER_UNIT * basisPoints;
        return whole + (fraction + BASIS_POINTS_PER_UNIT / 2) / BASIS_POINTS_PER_UNIT;
    }
}
