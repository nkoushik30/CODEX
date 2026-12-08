package lab;

public final class OrderChecks {
    private OrderChecks() {}
    public static void main(String[] args) {
        OrderService service = new OrderService();
        assert service.place(new OrderService.Request("o-1", 250)).accepted();
        assert service.place(new OrderService.Request("o-1", 250)).reason().equals("duplicate");
        assert !service.place(new OrderService.Request("o-2", 0)).accepted();
        assert service.size() == 1;
        System.out.println("enterprise pattern checks passed: 4");
    }
}
