# AWS Messaging interview questions and answers

1. **Question:** What is SQS Standard delivery?
   **Answer:** At-least-once with best-effort ordering.

2. **Question:** What is SQS FIFO group id?
   **Answer:** Ordering/parallelism scope for message group.

3. **Question:** What is visibility timeout?
   **Answer:** Period delivered message is hidden until ack/delete or redelivery.

4. **Question:** What is redrive policy?
   **Answer:** Moves repeatedly received message to DLQ after threshold.

5. **Question:** What is SNS?
   **Answer:** Pub/sub fanout service.

6. **Question:** What is EventBridge?
   **Answer:** Event bus with rule-based routing to targets.

7. **Question:** What is Step Functions?
   **Answer:** Managed state-machine workflow orchestration.

8. **Question:** What is Kinesis Data Streams?
   **Answer:** Sharded ordered event stream with retention/replay.

9. **Question:** What is MSK?
   **Answer:** Managed Apache Kafka service.

10. **Question:** Does FIFO dedup guarantee exactly-once external effects?
   **Answer:** No, scope is limited and consumer side effects need idempotency.

11. **Question:** What does outbox solve?
   **Answer:** Atomic local DB state plus event intent.

12. **Question:** Why use inbox table?
   **Answer:** Deduplicate event processing durably.

13. **Question:** When delete SQS message?
   **Answer:** After durable processing transaction commits.

14. **Question:** What is SNS raw message delivery?
   **Answer:** Subscriber gets payload without SNS envelope.

15. **Question:** Why restrict queue policy source ARN?
   **Answer:** Prevent unintended publishers from sending to queue.

16. **Question:** What is Kinesis partition key?
   **Answer:** Maps record to shard and defines per-shard ordering.

17. **Question:** What does Step Functions retry not solve?
   **Answer:** Non-idempotent task duplicate side effects.

18. **Question:** What is SQS receive count?
   **Answer:** Number of receives used by redrive threshold.

19. **Question:** How redrive DLQ safely?
   **Answer:** Inspect, rate-limit and process idempotently.

20. **Question:** What does the Spring workflow do?
   **Answer:** Order API -> DB outbox -> SNS -> SQS -> transactional inbox/status update.

21. **Question:** Is Spring sample cloud-tested?
   **Answer:** No, no AWS account/SDK dependencies available.

22. **Question:** What does local simulator validate?
   **Answer:** Duplicate outbox publish and consumer dedupe flow.

23. **Question:** What must IAM policy follow?
   **Answer:** Least privilege for exact topic/queue actions.

24. **Question:** Why monitor queue age?
   **Answer:** It approximates customer processing delay better than depth alone.

25. **Question:** What is raw SNS-to-SQS subscription?
   **Answer:** Direct body delivery with envelope disabled.
