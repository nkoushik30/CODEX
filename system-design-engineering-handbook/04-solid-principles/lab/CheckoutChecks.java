package lab;

import java.util.List;

public final class CheckoutChecks {
    private CheckoutChecks() {}
    public static void main(String[] args) {
        Checkout noDiscount = new Checkout(subtotal -> 0);
        Checkout tenPercent = new Checkout(subtotal -> subtotal / 10);
        assert noDiscount.totalCents(List.of(500, 300)) == 800;
        assert tenPercent.totalCents(List.of(500, 300)) == 720;
        boolean invalidRejected = false;
        try { new Checkout(subtotal -> subtotal + 1).totalCents(List.of(100)); }
        catch (IllegalStateException expected) { invalidRejected = true; }
        assert invalidRejected;
        System.out.println("SOLID checks passed: 3");
    }
}
