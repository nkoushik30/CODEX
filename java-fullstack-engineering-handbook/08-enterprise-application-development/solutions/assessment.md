# Enterprise Application Development assessment answer key

1. **Expected answer:** High-level policy depends on stable abstractions; infrastructure implements ports defined toward the application/domain.
2. **Expected answer:** It closes the database-write/message-publish dual-write gap through an atomic local record plus retry.
3. **Expected answer:** A sequence of local transactions with explicit compensation/recovery for distributed workflows.
4. **Expected answer:** To keep external contract/versioning and writable fields distinct from internal persistence/business state.
5. **Expected answer:** Stop admission, drain bounded in-flight work and close app-owned resources safely.
6. **Expected answer:** High-level policy depends on stable abstractions; infrastructure implements ports defined toward the application/domain.
7. **Expected answer:** It closes the database-write/message-publish dual-write gap through an atomic local record plus retry.
8. **Expected answer:** A sequence of local transactions with explicit compensation/recovery for distributed workflows.
9. **Expected answer:** To keep external contract/versioning and writable fields distinct from internal persistence/business state.
10. **Expected answer:** Stop admission, drain bounded in-flight work and close app-owned resources safely.
11. **Expected answer:** High-level policy depends on stable abstractions; infrastructure implements ports defined toward the application/domain.
12. **Expected answer:** It closes the database-write/message-publish dual-write gap through an atomic local record plus retry.
13. **Expected answer:** A sequence of local transactions with explicit compensation/recovery for distributed workflows.
14. **Expected answer:** To keep external contract/versioning and writable fields distinct from internal persistence/business state.
15. **Expected answer:** Stop admission, drain bounded in-flight work and close app-owned resources safely.
16. **Expected answer:** High-level policy depends on stable abstractions; infrastructure implements ports defined toward the application/domain.
17. **Expected answer:** It closes the database-write/message-publish dual-write gap through an atomic local record plus retry.
18. **Expected answer:** A sequence of local transactions with explicit compensation/recovery for distributed workflows.
19. **Expected answer:** To keep external contract/versioning and writable fields distinct from internal persistence/business state.
20. **Expected answer:** Stop admission, drain bounded in-flight work and close app-owned resources safely.
21. **Expected answer:** High-level policy depends on stable abstractions; infrastructure implements ports defined toward the application/domain.
22. **Expected answer:** It closes the database-write/message-publish dual-write gap through an atomic local record plus retry.
23. **Expected answer:** A sequence of local transactions with explicit compensation/recovery for distributed workflows.
24. **Expected answer:** To keep external contract/versioning and writable fields distinct from internal persistence/business state.
25. **Expected answer:** Stop admission, drain bounded in-flight work and close app-owned resources safely.
26. **Expected answer:** Separate HTTP DTO/controller, application use case, domain invariants and infrastructure ports/adapters with dependencies pointing inward.
27. **Expected answer:** Commit local persistence atomically and keep remote calls outside; define rollback and idempotency.
28. **Expected answer:** Write business state and event record in the same DB transaction, then publish/retry with deduplicating consumer.
29. **Expected answer:** Bind typed config, enforce required bounds/secret references and fail fast without printing secret values.
30. **Expected answer:** Test request/response mapping, timeouts, errors, idempotency and provider contract against sandbox/fixtures.
