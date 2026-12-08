# MongoDB practical answers

1. Embed bounded lines when read/update with order is common; enforce document size/growth and single-document atomic rule.
2. Reference shared profile when multiple orders reuse it and updates must be canonical.
3. Server schema validator protects all writers; app checks improve early diagnostics but do not replace DB constraints.
4. Match equality prefix then range/order; inspect plan and write costs.
5. TTL cleanup is asynchronous and not exact scheduling; use explicit state if precise expiry is required.
6. Filter by SKU and stock>0, decrement atomically, inspect matched/modified count.
7. Use replica set/sharded setup, measure latency/conflicts and keep transaction short.
8. Choose acknowledged write/read concern and primary/causal session consistent with product guarantee.
9. Distribute common operations while preserving routing; test skew and resharding implications.
10. Validate key uniqueness, post-join row count, tenant predicate and missing references.
11. Retry only safe operations with stable idempotency key; reconcile unknown commit outcome.
12. Restore isolated backup and measure last recoverable point/time to service.
