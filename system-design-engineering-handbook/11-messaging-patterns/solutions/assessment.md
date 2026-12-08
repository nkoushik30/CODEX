# Messaging Patterns assessment answer key

1. **Expected answer:** Local transaction records message intent with state change.
2. **Expected answer:** Destination for messages that cannot be processed after policy/review.
3. **Expected answer:** Producer sends request and awaits correlated response on a reply path.
4. **Expected answer:** Identifier connecting request and asynchronous reply/workflow.
5. **Expected answer:** Delay grows multiplicatively with attempt count up to cap.
6. **Expected answer:** Desynchronize clients and reduce load spikes.
7. **Expected answer:** Controlled replay of quarantined messages.
8. **Expected answer:** Prevent overload of recovered/downstream systems.
9. **Expected answer:** Persist state transitions as events and derive projections.
10. **Expected answer:** Services react to events to advance workflow without central orchestrator.
11. **Expected answer:** Cap retry volume relative to original load/capacity.
12. **Expected answer:** Payload/operation repeatedly fails processing.
13. **Expected answer:** Deduplication and trace/replay identity.
14. **Expected answer:** Limits parallelism for messages sharing the key.
15. **Expected answer:** Set of workers sharing partitioned work under broker semantics.
16. **Expected answer:** Temporarily stop calls to failing dependency and probe recovery.
17. **Expected answer:** Transient errors may retry; permanent errors should not loop.
18. **Expected answer:** Service/catalog enforcing or documenting event schema versions.
19. **Expected answer:** Exactly-once external side effect.
20. **Expected answer:** Reduce privacy exposure/retention burden.
21. **Expected answer:** Schedule retry later, potentially affecting order/age.
22. **Expected answer:** Time messages remain available for diagnosis/redrive.
23. **Expected answer:** Capped exponential delay with supplied deterministic jitter.
24. **Expected answer:** No.
25. **Expected answer:** Delivery/processing age, success and backlog under defined workload.
26. **Expected answer:** Use capped exponential backoff with jitter, attempt limit and deadline.
27. **Expected answer:** Inspect failure class, preserve ids/metadata and replay idempotently with controlled rate.
28. **Expected answer:** Use transactional outbox when DB state and event intent must commit atomically.
29. **Expected answer:** Carry correlation id, bounded timeout and cancellation/late-reply handling.
30. **Expected answer:** Partition by key and process serially within partition while parallelizing across partitions.
