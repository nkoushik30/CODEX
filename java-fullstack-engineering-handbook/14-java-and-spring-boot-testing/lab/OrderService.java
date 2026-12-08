public final class OrderService {
    public interface Repository { String save(String customerId, int totalCents); }
    private final Repository repository;
    public OrderService(Repository repository) { this.repository = repository; }
    public String placeOrder(String customerId, int totalCents) {
        if (customerId == null || customerId.isBlank() || totalCents <= 0) throw new IllegalArgumentException();
        return repository.save(customerId, totalCents);
    }
}
