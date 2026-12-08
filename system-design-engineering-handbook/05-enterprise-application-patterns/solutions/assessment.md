# Enterprise Application Patterns assessment answer key

1. **Expected answer:** Defines application operations and coordinates domain behavior, transaction boundaries and external interfaces.
2. **Expected answer:** For relatively simple use cases with cohesive procedural logic and limited duplicated domain rules.
3. **Expected answer:** Objects that represent domain state and behavior while protecting business invariants.
4. **Expected answer:** Persistence access in domain terms, while explicit query shape and cost should remain visible.
5. **Expected answer:** A layer that converts between domain objects and persistence representation without coupling their models.
6. **Expected answer:** To a bounded application operation/transaction with explicit commit and rollback.
7. **Expected answer:** A per-unit-of-work map that ensures one in-memory object identity per database identity.
8. **Expected answer:** It is local and scope-bound, with no cross-process invalidation or durable shared state.
9. **Expected answer:** Separating command/write model from query/read model when differing requirements justify the cost.
10. **Expected answer:** No; separate models can use ordinary persistence and projections.
11. **Expected answer:** Consistency lag, rebuild/replay, duplicate handling, schema evolution and additional operational monitoring.
12. **Expected answer:** They stabilize external contract and avoid leaking persistence entities or sensitive internal fields.
13. **Expected answer:** It atomically records a message with a local database state change so publication can be retried after crashes.
14. **Expected answer:** Usually not; use a workflow/saga, idempotent steps and compensation or reconciliation.
15. **Expected answer:** A stable identifier for one logical operation used to deduplicate retries and return its prior outcome.
16. **Expected answer:** Long transactions hold locks/resources and increase contention, timeout and recovery costs.
17. **Expected answer:** It can hide query complexity, unbounded reads and persistence-specific capabilities behind a misleading abstraction.
18. **Expected answer:** Split use cases by business capability and delegate cohesive invariants/actions to domain objects or focused services.
19. **Expected answer:** At the boundary for syntax/authentication; domain invariants must also be enforced authoritatively.
20. **Expected answer:** Schema evolution must support rolling app versions and mapper/model compatibility during staged rollout.
21. **Expected answer:** A version/condition check detects concurrent modification and rejects or retries stale updates.
22. **Expected answer:** When read/write needs are similar and operational complexity exceeds demonstrated scalability or model clarity benefit.
23. **Expected answer:** Reject the conflict rather than treating a different operation as the original retry.
24. **Expected answer:** Basic local input and duplicate behavior only; it proves no database isolation or concurrent uniqueness.
25. **Expected answer:** Test transaction outcomes, duplicate/concurrent requests, domain invariants and external failures with integration infrastructure.
26. **Expected answer:** List invariants and expected rule growth; keep a simple bounded procedure as a script, or place cohesive state invariants in a domain model.
27. **Expected answer:** Expose an application operation that validates request boundary, coordinates domain actions and transaction, and returns an explicit result.
28. **Expected answer:** Name domain operations and paging/filters explicitly; avoid a generic collection façade that implies cheap unbounded access.
29. **Expected answer:** Map explicitly between stable transport contract and internal entity; test validation, versioning and sensitive-field exclusion.
30. **Expected answer:** Scope it to one use case/request, commit or roll back explicitly, and avoid holding locks across remote calls.
