package handbook.routing;

import handbook.routing.RoutingLab.ChilledShipment;
import handbook.routing.RoutingLab.ColdChainPolicy;
import handbook.routing.RoutingLab.LockerPolicy;
import handbook.routing.RoutingLab.Shipment;
import handbook.routing.RoutingLab.StandardPolicy;
import handbook.routing.RoutingLab.UrgentColdChainPolicy;

public final class RoutingLabChecks {
    private RoutingLabChecks() {}

    private static void expect(Object wanted, Object actual) {
        if (!wanted.equals(actual)) {
            throw new AssertionError("expected " + wanted + " but got " + actual);
        }
    }

    public static void main(String[] args) {
        ChilledShipment chilled = new ChilledShipment(1_500);
        Shipment general = chilled;
        StandardPolicy cold = new ColdChainPolicy();
        expect(14, cold.quote(general));
        expect(14, cold.quote(chilled));
        expect("cold-chain shipment", cold.explain(general));
        expect("standard chilled shipment", cold.explain(chilled));
        expect("cold-chain shipment", cold.explain((Shipment) chilled));
        expect(19, new UrgentColdChainPolicy().quote(general));
        expect(4, new LockerPolicy().quote(general));
        expect(34, new StandardPolicy().quote(new Shipment(30_000)));
        try {
            new Shipment(30_001);
            throw new AssertionError("overweight shipment was accepted");
        } catch (IllegalArgumentException expected) {
            // Both the base and derived routes use the validated shipment contract.
        }
        StandardPolicy[] policies = {
            new StandardPolicy(), cold, new UrgentColdChainPolicy(), new LockerPolicy()
        };
        int contractChecks = 0;
        for (StandardPolicy policy : policies) {
            for (int grams = 1; grams <= 30_000; grams += 19) {
                if (policy.quote(new Shipment(grams)) < 0) {
                    throw new AssertionError("policy broke the nonnegative pricing contract");
                }
                contractChecks++;
            }
        }
        System.out.println("9 fixture checks and " + contractChecks + " bounded contract checks passed.");
    }
}
