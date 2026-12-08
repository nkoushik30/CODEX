package lab;

import java.util.ArrayList;
import java.util.List;

public final class BehaviorChecks {
    private BehaviorChecks() {}
    public static void main(String[] args) {
        BehaviorPatterns.Discount tenPercent = new BehaviorPatterns.BasisPointDiscount(1_000);
        assert tenPercent.apply(1_000) == 900;
        assert new BehaviorPatterns.BasisPointDiscount(0).apply(777) == 777;
        List<Integer> observed = new ArrayList<>();
        new BehaviorPatterns.PricePublisher(List.of(observed::add)).publish(345);
        assert observed.equals(List.of(345));
        boolean rejected = false;
        try { new BehaviorPatterns.BasisPointDiscount(10_001); }
        catch (IllegalArgumentException expected) { rejected = true; }
        assert rejected;
        System.out.println("behavior pattern checks passed: 4");
    }
}
