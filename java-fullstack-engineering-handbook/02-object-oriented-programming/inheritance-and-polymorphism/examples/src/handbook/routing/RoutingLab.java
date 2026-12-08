package handbook.routing;

import java.util.Objects;

/** Local teaching fixture for quote dispatch. Prices use whole illustrative credits. */
public final class RoutingLab {
    private RoutingLab() {}

    public static class Shipment {
        private final int grams;

        public Shipment(int grams) {
            if (grams < 1 || grams > 30_000) throw new IllegalArgumentException("invalid shipment mass");
            this.grams = grams;
        }

        public final int grams() {
            return grams;
        }
    }

    public static final class ChilledShipment extends Shipment {
        public ChilledShipment(int grams) {
            super(grams);
        }
    }

    public static class StandardPolicy {
        /** Return a nonnegative quote for every valid shipment. */
        public int quote(Shipment shipment) {
            int grams = Objects.requireNonNull(shipment, "shipment").grams();
            return 4 + (grams + 999) / 1000;
        }

        public String explain(Shipment shipment) {
            Objects.requireNonNull(shipment, "shipment");
            return "standard shipment";
        }

        public String explain(ChilledShipment shipment) {
            Objects.requireNonNull(shipment, "shipment");
            return "standard chilled shipment";
        }
    }

    public static class ColdChainPolicy extends StandardPolicy {
        @Override
        public int quote(Shipment shipment) {
            return super.quote(shipment) + 8;
        }

        @Override
        public String explain(Shipment shipment) {
            Objects.requireNonNull(shipment, "shipment");
            return "cold-chain shipment";
        }
    }

    public static final class UrgentColdChainPolicy extends ColdChainPolicy {
        @Override
        public int quote(Shipment shipment) {
            return super.quote(shipment) + 5;
        }
    }

    public static final class LockerPolicy extends StandardPolicy {
        @Override
        public int quote(Shipment shipment) {
            return super.quote(shipment) - 2;
        }
    }

    public static void main(String[] args) {
        ChilledShipment chilled = new ChilledShipment(1_500);
        Shipment general = chilled;
        StandardPolicy policy = new ColdChainPolicy();
        System.out.println(policy.quote(general));
        System.out.println(policy.explain(general));
        System.out.println(policy.explain(chilled));
    }
}
