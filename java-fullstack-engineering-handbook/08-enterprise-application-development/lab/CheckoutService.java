package lab;

import java.util.Objects;

public final class CheckoutService {
    public record Order(String id, int cents) {}
    public interface Orders { boolean exists(String id); void save(Order order); }
    public interface UnitOfWork { void commit(); void rollback(); }
    public record Result(boolean accepted, String reason) {}
    private final Orders orders; private final UnitOfWork unit;
    public CheckoutService(Orders orders, UnitOfWork unit) { this.orders=Objects.requireNonNull(orders); this.unit=Objects.requireNonNull(unit); }
    public Result checkout(Order order) {
        if (order == null || order.id() == null || order.id().isBlank() || order.cents() <= 0) return new Result(false,"invalid");
        if (orders.exists(order.id())) return new Result(false,"duplicate");
        try { orders.save(order); unit.commit(); return new Result(true,"created"); }
        catch (RuntimeException failure) { unit.rollback(); throw failure; }
    }
}
