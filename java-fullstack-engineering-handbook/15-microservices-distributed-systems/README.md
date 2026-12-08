# Microservices, event delivery and resilience

Extract a service when domain ownership, release cadence or independent scaling have concrete advantages. Separate state and versioned API contracts. Spring Cloud components may manage configuration and routing, but they do not create durable business operation boundaries. Service discovery and network retries need bounded failure behavior. Use trace propagation across calls. Avoid making the remote environment a prerequisite for ordinary unit tests.

Kafka ordering is per partition, while RabbitMQ offers queue and exchange routing with acknowledgments and publisher confirms. Both can redeliver. Use stable event IDs and atomic side effects, or store an outbox entry with the business transaction so the relay can recover. Consumers enforce idempotence separately. A saga moves a workflow through separately committed steps and explicitly compensates failures where possible. Avoid claiming end-to-end atomic rollback for external actions. Timeout, retry, circuit breaker, outbox lag and oldest pending state should all have signals.

## Interview and revision

Name exactly which boundary Kafka transactions or RabbitMQ confirms acknowledge in your design, and where side effects remain outside that boundary.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [Kafka 3.9.1 consumer API](https://raw.githubusercontent.com/apache/kafka/3.9.1/clients/src/main/java/org/apache/kafka/clients/consumer/KafkaConsumer.java)
- [RabbitMQ acknowledgments and confirms](https://raw.githubusercontent.com/rabbitmq/rabbitmq-website/main/docs/confirms.md)
- [OpenTelemetry signal overview](https://raw.githubusercontent.com/open-telemetry/opentelemetry-specification/main/specification/overview.md)
