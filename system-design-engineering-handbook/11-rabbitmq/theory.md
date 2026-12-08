# RabbitMQ

RabbitMQ routes messages through exchanges to queues using bindings. Exchange types include direct, topic, fanout and headers. Routing configuration and queue durability are separate from message durability and consumer acknowledgment.

## Delivery, confirms and flow control

Publisher confirms report broker handling under configured conditions; consumer acknowledgments report processing progress. They are separate directions and neither automatically commits an external database transaction. Acknowledging before durable side effects risks loss; acknowledging after them permits redelivery on crash, so consumers need idempotency. Prefetch limits unacknowledged deliveries per consumer and provides a form of backpressure.

Durable queues and persistent messages improve restart survival when configured correctly; quorum queues replicate with availability/cost tradeoffs. Dead-letter exchanges route rejected/expired/overflow messages under policy. Requeue loops can cause hot redelivery; use bounded retry and delayed retry topology. Ordering can change with multiple consumers/requeue/failover.

## Operations

Monitor queue depth/age, unacked count, redelivery, consumer capacity, disk alarms, quorum health, publish confirms and dead-letter volume. Set TTL/retention and maximum length intentionally. References: [RabbitMQ documentation](https://www.rabbitmq.com/docs), [Publisher confirms](https://www.rabbitmq.com/docs/confirms), [Consumer prefetch](https://www.rabbitmq.com/docs/consumer-prefetch), [Quorum queues](https://www.rabbitmq.com/docs/quorum-queues), [Dead lettering](https://www.rabbitmq.com/docs/dlx).

The lab models an in-memory prefetch window and acknowledgment count only; it does not connect to RabbitMQ or model persistence/replication.
