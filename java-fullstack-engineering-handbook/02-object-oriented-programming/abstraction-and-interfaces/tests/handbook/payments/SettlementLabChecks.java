package handbook.payments;

import handbook.payments.SettlementLab.Accepted;
import handbook.payments.SettlementLab.Declined;
import handbook.payments.SettlementLab.LocalGateway;
import handbook.payments.SettlementLab.PaymentGateway;
import handbook.payments.SettlementLab.PaymentRequest;
import handbook.payments.SettlementLab.Receipt;
import handbook.payments.SettlementLab.Result;

public final class SettlementLabChecks {
    private SettlementLabChecks() {}

    private static void expect(Object expected, Object actual) {
        if (!expected.equals(actual)) throw new AssertionError("expected " + expected + ", got " + actual);
    }

    public static void main(String[] args) {
        LocalGateway local = new LocalGateway();
        PaymentGateway gateway = PaymentGateway.validated(local);
        Result accepted = gateway.charge(new PaymentRequest("ORDER-4", 2_500));
        expect(new Accepted("ORDER-4", new Receipt("ORDER-4", "local", "accepted")), accepted);
        Result declined = gateway.charge(new PaymentRequest("ORDER-5", 75_000));
        expect(new Declined("ORDER-5", "policy_declined"), declined);
        expect(2, local.calls());
        expect("ORDER-4:2500", gateway.describe(new PaymentRequest("ORDER-4", 2_500)));
        PaymentGateway mismatched = PaymentGateway.validated(request ->
                new Declined("OTHER", "test"));
        try {
            mismatched.charge(new PaymentRequest("ORDER-6", 3_000));
            throw new AssertionError("mismatched gateway reference accepted");
        } catch (IllegalStateException expected) {
            // The boundary rejects an internally inconsistent result.
        }
        try {
            new PaymentRequest("ORDER-7", 0);
            throw new AssertionError("zero amount accepted");
        } catch (IllegalArgumentException expected) {
            // Invalid requests never reach the gateway.
        }
        System.out.println("5 interface, implementation and validation checks passed.");
    }
}
