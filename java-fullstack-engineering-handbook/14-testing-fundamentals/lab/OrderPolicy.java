public final class OrderPolicy {
    private OrderPolicy() {}
    public static boolean canShip(String status, int paidCents, int itemCount) {
        if (status == null || paidCents < 0 || itemCount < 0) throw new IllegalArgumentException();
        return status.equals("PAID") && paidCents > 0 && itemCount > 0;
    }
}
