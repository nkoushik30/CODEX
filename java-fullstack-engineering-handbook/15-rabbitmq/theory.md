# RabbitMQ for Java engineers

RabbitMQ routes messages through exchanges to queues using bindings. Direct exchange matches an exact routing key; topic exchange applies `*` (one segment) and `#` (zero or more) patterns; fanout broadcasts; headers exchange matches headers. A queue is a buffer with its own lifecycle, durability, arguments and consumer behavior. Exchanges and queues are separate resources, and publish success is not implied by a channel method returning without confirms.

## Delivery and Java clients

Use publisher confirms to learn whether the broker accepted a publish under the selected queue and replication policy. Use mandatory publishing or returned-message handling when an unroutable message must be detected. Consumer acknowledgments have the opposite direction: ack only after durable business processing. A crash after database commit but before ack creates redelivery, so use a unique event ID and transactional inbox/unique constraint. `basicNack`/reject with requeue can create a tight poison-message loop; use bounded retry, delayed retry or dead-letter routing and an operator-owned replay path.

Set prefetch (`basicQos`) to bound unacknowledged deliveries and protect downstream resources. Too low limits throughput; too high inflates memory and unfairness. Durable queues and persistent messages improve restart survival but do not alone prove replica quorum, backup, or disaster recovery. Quorum queues trade resources and write availability for replicated safety. Ordering can change with multiple consumers, redelivery, priority, requeue, and failover.

## Lifecycle and operations

Declare topology idempotently with matching arguments, manage permissions and vhosts, and version changes carefully. Monitor ready/unacked counts, oldest message age, consumer count, redeliveries, publish confirms/returns, disk/memory alarms, connection/channel churn and quorum health. Define queue TTL, max length, overflow, DLX, retry limits and retention. Replaying a DLQ must be rate limited and idempotent.

## References

- [RabbitMQ acknowledgments and confirms](https://www.rabbitmq.com/docs/confirms)
- [RabbitMQ queues](https://www.rabbitmq.com/docs/queues)
- [RabbitMQ consumers and prefetch](https://www.rabbitmq.com/docs/consumer-prefetch)
- [Spring AMQP reference](https://docs.spring.io/spring-amqp/reference/)
