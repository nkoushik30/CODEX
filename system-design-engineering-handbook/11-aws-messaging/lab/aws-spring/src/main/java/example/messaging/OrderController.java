package example.messaging;

import java.util.Map;
import java.util.UUID;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final JdbcTemplate db;
    private final ObjectMapper json;
    public OrderController(JdbcTemplate db, ObjectMapper json) { this.db = db; this.json = json; }

    @PostMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    @Transactional
    public Map<String, String> create(@RequestBody CreateOrder request,
                                      @RequestHeader("Idempotency-Key") String key) throws JsonProcessingException {
        if (key.isBlank() || key.length() > 128 || request.itemId() == null || request.itemId().isBlank() || request.quantity() < 1 || request.quantity() > 100) {
            throw new IllegalArgumentException("invalid order request");
        }
        String orderId = UUID.randomUUID().toString();
        String eventId = UUID.randomUUID().toString();
        String inserted = db.query("insert into orders(order_id,idempotency_key,item_id,quantity,status) values (?,?,?,?,?) "
                        + "on conflict (idempotency_key) do nothing returning order_id", rs ->
                rs.next() ? rs.getString(1) : null, orderId, key, request.itemId(), request.quantity(), "PENDING");
        if (inserted == null) {
            String prior = db.query("select order_id from orders where idempotency_key = ?", rs ->
                    rs.next() ? rs.getString(1) : null, key);
            if (prior == null) throw new IllegalStateException("idempotent order lookup failed");
            return Map.of("orderId", prior, "status", "accepted");
        }
        String payload = json.writeValueAsString(new OrderCreated(eventId, orderId, request.itemId(), request.quantity()));
        db.update("insert into outbox(event_id,event_type,payload) values (?,?,?::jsonb)", eventId, "OrderCreated", payload);
        return Map.of("orderId", orderId, "status", "accepted");
    }
    public record OrderCreated(String eventId, String orderId, String itemId, int quantity) {}
    public record CreateOrder(String itemId, int quantity) {}
}
