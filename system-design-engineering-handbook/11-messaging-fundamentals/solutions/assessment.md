# Messaging Fundamentals assessment answer key

1. **Expected answer:** Message can be lost but is not redelivered under chosen semantics.
2. **Expected answer:** Message is retried/redelivered, so duplicates are possible.
3. **Expected answer:** Specific broker/transaction boundary; not automatically one external effect.
4. **Expected answer:** After the defined successful processing/commit point.
5. **Expected answer:** Period a delivered queue item is hidden before potential redelivery.
6. **Expected answer:** Message that repeatedly fails processing.
7. **Expected answer:** Separate destination for messages exhausted/filtered from normal retry path.
8. **Expected answer:** Unprocessed age/count/offset behind produced messages.
9. **Expected answer:** Use ordered partition/key and limit parallel processing within that scope.
10. **Expected answer:** Slow/reject producers or limit consumers when downstream capacity is constrained.
11. **Expected answer:** Reduce synchronized retry storms.
12. **Expected answer:** How long messages remain available for consumption/replay.
13. **Expected answer:** Allow consumers/producers to evolve compatibly.
14. **Expected answer:** Stable identifier for dedup/tracing one event.
15. **Expected answer:** Not unless the architecture explicitly couples those transaction boundaries.
16. **Expected answer:** Deduplicate stable operation/message id with durable state.
17. **Expected answer:** Event distribution to multiple subscribers.
18. **Expected answer:** Competing consumers share tasks.
19. **Expected answer:** User-visible delay beyond raw queue count.
20. **Expected answer:** Reduce privacy/security exposure.
21. **Expected answer:** Repeat delivery until ack in local process.
22. **Expected answer:** No.
23. **Expected answer:** Limit on retry traffic relative to primary work/capacity.
24. **Expected answer:** Copy durable log/queue data across nodes according to broker configuration.
25. **Expected answer:** Broker durability, replication, ordering and throughput.
26. **Expected answer:** Queue distributes work among consumers; pub/sub fans events to subscribers, subject to broker semantics.
27. **Expected answer:** Make consumer idempotent or persist dedup key with side effect.
28. **Expected answer:** Ack only after defined durable processing outcome; broker ack may not mean DB commit.
29. **Expected answer:** Bound retries, classify permanent errors and route to dead-letter/manual review.
30. **Expected answer:** Partition/group by key and accept limited parallelism per ordering scope.
