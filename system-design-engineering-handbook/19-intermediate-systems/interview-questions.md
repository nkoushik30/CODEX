# Intermediate-Level Systems interview questions and answers

1. **Question:** What is fanout on write?
   **Answer:** Precompute recipient feeds when event is created.

2. **Question:** What is fanout on read?
   **Answer:** Assemble feed at read time from source relationships/events.

3. **Question:** What is hybrid fanout?
   **Answer:** Combine write fanout for ordinary users and read fanout for high-fanout sources.

4. **Question:** What is adaptive bitrate?
   **Answer:** Select video quality based on bandwidth/device conditions.

5. **Question:** What is CDN?
   **Answer:** Distributed edge cache for content delivery.

6. **Question:** What is CRDT?
   **Answer:** Data structure supporting conflict-free merge under defined operations.

7. **Question:** What is OT?
   **Answer:** Operational transformation adjusting concurrent edits for convergence.

8. **Question:** What is double-entry ledger?
   **Answer:** Every transaction has balanced debit/credit entries.

9. **Question:** Why immutable ledger?
   **Answer:** Preserve audit and correction history rather than mutating prior financial events.

10. **Question:** What is idempotency?
   **Answer:** Repeated command does not duplicate business effect.

11. **Question:** What is read-your-write?
   **Answer:** Client sees its own acknowledged write on subsequent reads.

12. **Question:** What is monotonic read?
   **Answer:** Client does not observe state moving backwards across reads.

13. **Question:** What is stale-while-revalidate?
   **Answer:** Serve cached value while refreshing asynchronously.

14. **Question:** What is geospatial index?
   **Answer:** Index supporting location proximity/region queries.

15. **Question:** What is availability marketplace?
   **Answer:** Balancing request and provider supply under time/location constraints.

16. **Question:** Why use optimistic concurrency?
   **Answer:** Detect conflicting writes without locking for entire interaction.

17. **Question:** What is conflict resolution?
   **Answer:** Rule to reconcile concurrent updates.

18. **Question:** What is ledger reconciliation?
   **Answer:** Compare internal records with external settlement/processor state.

19. **Question:** What is temporal consistency?
   **Answer:** Ordering/freshness guarantees tied to event time or user session.

20. **Question:** What is cache invalidation risk?
   **Answer:** Serving stale or unauthorized state after update.

21. **Question:** What is p99 latency?
   **Answer:** Tail latency for 99th percentile.

22. **Question:** How address hot key?
   **Answer:** Measure skew, shard/rewrite key or isolate high-load entity.

23. **Question:** What is backpressure?
   **Answer:** Constrain upstream work to protect downstream capacity.

24. **Question:** What is system HLD?
   **Answer:** High-level component/data-flow design with trade-offs and operations.

25. **Question:** Why estimate?
   **Answer:** Translate vague scale into capacity/storage/cost decisions.
