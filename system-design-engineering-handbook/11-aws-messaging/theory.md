# AWS Messaging

AWS offers complementary queue, pub/sub, event-routing, workflow and streaming services. Select based on delivery semantics, ordering scope, replay, throughput, operational ownership and cost rather than choosing one product for every event.

## Queues and fanout

SQS Standard provides at-least-once delivery with best-effort ordering; make consumers idempotent and define visibility timeout, retry and DLQ redrive. FIFO queues provide ordering within a message group and deduplication scope, but do not guarantee one business effect across external systems. SNS fans out to subscribers such as SQS queues; constrain queue resource policy to the intended topic. EventBridge routes structured events by rules to targets and should use explicit target retry/DLQ policies.

## Orchestration and streams

Step Functions persists workflow state and supports waits, retries, catches and compensation; tasks still need idempotency. Kinesis Data Streams provides ordered records per shard, replay within retention and partition-key routing; monitor hot shards and iterator age. Amazon MSK is managed Kafka when Kafka compatibility/ecosystem is required; partitioning, offsets, consumer lag and broker/client semantics still apply.

## Complete workflow example

The companion Java/Spring Boot sample implements an order flow: API idempotency key -> PostgreSQL transaction writes order and outbox -> scheduled publisher sends SNS -> SNS subscription routes to SQS Standard -> consumer writes a unique inbox event and order status transactionally -> SQS delete after commit. This provides at-least-once transport with idempotent local effects. A crash after publish can duplicate; the consumer inbox handles that. A crash after DB commit but before queue delete causes safe redelivery. CloudFormation declares SNS/SQS/DLQ policy and redrive. The local simulator exercises duplicate publication/consumption without AWS.

Never place long-lived AWS keys in source or config; use IAM roles and least privilege. The sample lacks authentication on the demo HTTP endpoint and should be deployed behind an authenticated API before any real use. References: [SQS delivery semantics](https://docs.aws.amazon.com/AWSSimpleQueueService/latest/SQSDeveloperGuide/standard-queues-at-least-once-delivery.html), [SNS with SQS](https://docs.aws.amazon.com/sns/latest/dg/sns-sqs-as-subscriber.html), [EventBridge](https://docs.aws.amazon.com/eventbridge/latest/userguide/eb-what-is.html), [Step Functions](https://docs.aws.amazon.com/step-functions/latest/dg/welcome.html), [Kinesis](https://docs.aws.amazon.com/streams/latest/dev/introduction.html), [Amazon MSK](https://docs.aws.amazon.com/msk/latest/developerguide/what-is-msk.html).
