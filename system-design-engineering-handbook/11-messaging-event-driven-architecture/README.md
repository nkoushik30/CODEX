# Messaging, retries and event-driven state

Queues distribute work across consumers and pub/sub makes one event available to multiple subscriber groups. A broker receipt acknowledges a specific boundary. RabbitMQ publisher confirms and consumer acknowledgments address distinct deliveries. Consumers should acknowledge after their durable side effect. If the side effect succeeds and the acknowledgment is lost, redelivery is possible. Processed message keys, deterministic upserts or guarded version updates can make duplicate handling explicit. Dead-letter channels need triage owners and count/age alerts, and replay requires preserving original identity and repairing the cause.

Kafka stores ordered logs per partition. Consumer groups divide partitions among members. Offsets represent read progress, not an application transaction automatically. Ordering across partitions is not guaranteed. A hot partition limits throughput even when other consumers have capacity. Kafka transactions can give particular exactly-once processing semantics for Kafka reads and writes under appropriate settings. The guarantee does not automatically cover an external database. A transactional outbox carries durable business state into a broker. Duplicate publishes on relay recovery still require consumer discipline. SQS, SNS and EventBridge have distinct delivery, forwarding and filtering responsibilities. Confirm currently documented semantics before building a policy around one.

## Interview and revision

Explain how a local consumer can claim at-least-once delivery and still implement an at-most-once business effect through its storage transaction.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [Kafka 3.9.1 consumer API](https://raw.githubusercontent.com/apache/kafka/3.9.1/clients/src/main/java/org/apache/kafka/clients/consumer/KafkaConsumer.java)
- [RabbitMQ acknowledgments and confirms](https://raw.githubusercontent.com/rabbitmq/rabbitmq-website/main/docs/confirms.md)
