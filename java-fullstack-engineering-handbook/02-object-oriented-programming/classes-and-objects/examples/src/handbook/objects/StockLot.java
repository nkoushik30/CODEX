package handbook.objects;

import java.util.regex.Pattern;

/** Mutable local inventory with an explicit single-owner contract. */
public final class StockLot {
    public static final int MAX_UNITS = 10_000;
    private static final Pattern SKU = Pattern.compile("[A-Z][A-Z0-9-]{0,11}");
    private static final Pattern ZONE = Pattern.compile("[A-Z][A-Z0-9]{0,7}");

    private final String sku;
    private final String zone;
    private int quantity;

    public StockLot(String sku, String zone) {
        this(sku, zone, 0);
    }

    public StockLot(String sku, String zone, int initialQuantity) {
        if (sku == null || !SKU.matcher(sku).matches()) throw new IllegalArgumentException("invalid SKU");
        if (zone == null || !ZONE.matcher(zone).matches()) throw new IllegalArgumentException("invalid zone");
        if (initialQuantity < 0 || initialQuantity > MAX_UNITS) {
            throw new IllegalArgumentException("initial quantity outside capacity");
        }
        this.sku = sku;
        this.zone = zone;
        this.quantity = initialQuantity;
    }

    public void add(int units) {
        positive(units);
        if (units > MAX_UNITS - quantity) throw new IllegalStateException("capacity exceeded");
        quantity += units;
    }

    public boolean take(int units) {
        positive(units);
        if (units > quantity) return false;
        quantity -= units;
        return true;
    }

    public Snapshot snapshot() {
        return new Snapshot(sku, zone, quantity);
    }

    private static void positive(int units) {
        if (units <= 0) throw new IllegalArgumentException("units must be positive");
    }

    public record Snapshot(String sku, String zone, int quantity) {}
}
