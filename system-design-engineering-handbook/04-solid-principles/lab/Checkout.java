package lab;

import java.util.List;

public final class Checkout {
    public interface DiscountPolicy { int discountCents(int subtotalCents); }
    private final DiscountPolicy policy;
    public Checkout(DiscountPolicy policy) { this.policy = policy; }
    public int totalCents(List<Integer> lineItems) {
        int subtotal = lineItems.stream().mapToInt(Integer::intValue).sum();
        int discount = policy.discountCents(subtotal);
        if (discount < 0 || discount > subtotal) throw new IllegalStateException("invalid discount policy result");
        return subtotal - discount;
    }
}
