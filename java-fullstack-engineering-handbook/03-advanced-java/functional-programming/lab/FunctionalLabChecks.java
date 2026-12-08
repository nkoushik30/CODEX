package lab;

import java.util.List;

public final class FunctionalLabChecks {
    private FunctionalLabChecks() {}
    public static void main(String[] args) {
        var orders = List.of(new FunctionalLab.Order("zoe", 700, true),
                new FunctionalLab.Order("amy", 300, true), new FunctionalLab.Order("amy", 200, false),
                new FunctionalLab.Order("amy", 100, true));
        assert FunctionalLab.activeOrders(orders).size() == 3;
        assert FunctionalLab.activeOrders(orders).getFirst().cents() == 100;
        assert FunctionalLab.totals(orders).equals(java.util.Map.of("amy", 400, "zoe", 700));
        assert FunctionalLab.labels(List.of()).isEmpty();
        boolean immutable = false;
        try { FunctionalLab.activeOrders(orders).add(orders.getFirst()); }
        catch (UnsupportedOperationException expected) { immutable = true; }
        assert immutable;
        System.out.println("functional checks passed: 5");
    }
}
