public final class OrderPolicyCheck {
    public static void main(String[] args) {
        check(OrderPolicy.canShip("PAID", 100, 1), "paid order ships");
        check(!OrderPolicy.canShip("PENDING", 100, 1), "pending order blocked");
        check(!OrderPolicy.canShip("PAID", 0, 1), "zero paid blocked");
        try { OrderPolicy.canShip(null, 100, 1); throw new AssertionError("null accepted"); }
        catch (IllegalArgumentException expected) { }
    }
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}
