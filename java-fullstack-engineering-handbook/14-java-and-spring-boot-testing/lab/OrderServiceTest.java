import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class OrderServiceTest {
    @Test void savesValidOrderThroughRepositoryPort() {
        var service = new OrderService((customer, cents) -> customer + "-" + cents);
        assertEquals("c7-2500", service.placeOrder("c7", 2500));
    }
    @Test void rejectsInvalidInputBeforeRepositoryCall() {
        var service = new OrderService((customer, cents) -> { fail("repository called"); return ""; });
        assertThrows(IllegalArgumentException.class, () -> service.placeOrder(" ", 100));
        assertThrows(IllegalArgumentException.class, () -> service.placeOrder("c7", 0));
    }
}
