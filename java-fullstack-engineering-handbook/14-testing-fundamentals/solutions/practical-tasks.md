# Software Testing Fundamentals practical task solutions

1. **Expected approach:** Use fast unit tests for pure policy and add boundary/integration tests for persistence/API contracts.
2. **Expected approach:** Cover valid extremes, just-outside values, null/malformed input and equivalence classes.
3. **Expected approach:** Inject clock or synchronize on bounded condition instead of arbitrary sleep.
4. **Expected approach:** Control fake dependency sequence and assert attempts, idempotency and terminal result.
5. **Expected approach:** Mock external unstable boundaries; verify behavior via observable contract rather than internals.
6. **Expected approach:** Reproduce confirmed defect with failing behavior check then fix implementation.
7. **Expected approach:** Introduce representative faults and verify assertions detect meaningful changes.
8. **Expected approach:** Use temp resources, unique fixtures and cleanup; avoid shared mutable global state.
9. **Expected approach:** Exercise real persistence/HTTP/framework wiring where isolated mocks cannot verify behavior.
10. **Expected approach:** Record seed/environment and identify order/time/shared-state/external dependency cause.
11. **Expected approach:** Use line coverage to find unexecuted code; inspect assertions and requirements separately.
12. **Expected approach:** Self-contained assertions compile/run one business predicate only; no framework integration.
