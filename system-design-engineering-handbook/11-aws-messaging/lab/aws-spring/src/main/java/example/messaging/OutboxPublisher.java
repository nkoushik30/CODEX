package example.messaging;

import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import software.amazon.awssdk.services.sns.SnsClient;
import software.amazon.awssdk.services.sns.model.PublishRequest;

@Component
public class OutboxPublisher {
    private final JdbcTemplate db;
    private final SnsClient sns;
    private final String topicArn = required("ORDER_TOPIC_ARN");
    public OutboxPublisher(JdbcTemplate db, SnsClient sns) { this.db = db; this.sns = sns; }

    @Scheduled(fixedDelayString = "${messaging.publisher-delay-ms:1000}")
    @Transactional
    public void publishPending() {
        List<OutboxRow> rows = db.query("select event_id,payload::text from outbox where published_at is null order by created_at limit 50 for update skip locked",
                (rs, n) -> new OutboxRow(rs.getString(1), rs.getString(2)));
        for (OutboxRow row : rows) {
            sns.publish(PublishRequest.builder().topicArn(topicArn).message(row.payload()).messageAttributes(java.util.Map.of(
                    "eventId", software.amazon.awssdk.services.sns.model.MessageAttributeValue.builder()
                            .dataType("String").stringValue(row.eventId()).build())).build());
            db.update("update outbox set published_at = now() where event_id = ?", row.eventId());
        }
    }
    private static String required(String key) {
        String value = System.getenv(key); if (value == null || value.isBlank()) throw new IllegalStateException(key + " is required"); return value;
    }
    private record OutboxRow(String eventId, String payload) {}
}
