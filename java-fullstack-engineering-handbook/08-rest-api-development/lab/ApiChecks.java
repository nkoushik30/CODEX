package lab;

public final class ApiChecks {
    private ApiChecks() {}
    public static void main(String[] args) {
        assert ApiContract.resourceId("order_2").equals("order_2");
        assert ApiContract.page(100, null).limit() == 100;
        assert ApiContract.idempotencyKey("operation_key_123").length() == 17;
        boolean invalid = false; try { ApiContract.page(101, null); } catch (IllegalArgumentException expected) { invalid = true; }
        assert invalid; System.out.println("REST contract checks passed: 4");
    }
}
