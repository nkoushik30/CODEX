package example.messaging;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderEventProcessor {
    private final JdbcTemplate db;
    public OrderEventProcessor(JdbcTemplate db) { this.db = db; }

    @Transactional
    public void process(String eventId, String orderId) {
        int inserted = db.update("insert into processed_events(event_id) values (?) on conflict do nothing", eventId);
        if (inserted == 0) return; // duplicate delivery: prior transaction already applied the business effect
        int updated = db.update("update orders set status='PROCESSING' where order_id=? and status='PENDING'", orderId);
        if (updated != 1) throw new IllegalStateException("order event references missing or non-pending order");
    }
}
