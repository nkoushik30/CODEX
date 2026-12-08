package example.messaging;

import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import com.fasterxml.jackson.databind.ObjectMapper;
import software.amazon.awssdk.services.sqs.SqsClient;
import software.amazon.awssdk.services.sqs.model.DeleteMessageRequest;
import software.amazon.awssdk.services.sqs.model.ReceiveMessageRequest;

@Component
public class SqsPoller {
    private static final Logger log = LoggerFactory.getLogger(SqsPoller.class);
    private final SqsClient sqs;
    private final ObjectMapper json;
    private final OrderEventProcessor processor;
    private final String queueUrl = required("ORDER_QUEUE_URL");
    public SqsPoller(SqsClient sqs, ObjectMapper json, OrderEventProcessor processor) {
        this.sqs = sqs; this.json = json; this.processor = processor;
    }
    @Scheduled(fixedDelayString = "${messaging.poll-delay-ms:250}")
    public void poll() {
        var response = sqs.receiveMessage(ReceiveMessageRequest.builder().queueUrl(queueUrl)
                .maxNumberOfMessages(10).waitTimeSeconds(10).visibilityTimeout(60).build());
        response.messages().forEach(message -> {
            try {
                Map<?, ?> event = json.readValue(message.body(), Map.class);
                processor.process((String) event.get("eventId"), (String) event.get("orderId"));
                sqs.deleteMessage(DeleteMessageRequest.builder().queueUrl(queueUrl)
                        .receiptHandle(message.receiptHandle()).build());
            } catch (Exception failure) {
                // Do not log message bodies; leave unacknowledged for visibility/redrive policy.
                log.warn("Order message {} failed; leaving it for retry/redrive", message.messageId(), failure);
            }
        });
    }
    private static String required(String key) {
        String value = System.getenv(key); if (value == null || value.isBlank()) throw new IllegalStateException(key + " is required"); return value;
    }
}
