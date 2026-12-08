# System concurrency practical tasks

1. Draw a lost-update interleaving for two balance increments.
2. State the invariant for a transfer between two accounts.
3. Compare pessimistic locking and optimistic version checks.
4. Add a unique idempotency key and define payload-conflict behavior.
5. Identify crash windows when storing a dedupe key separately from an effect.
6. Apply Little's Law to a service with known arrival rate and response time.
7. Bound in-flight work to protect a saturated database.
8. Explain fencing tokens for a distributed lease.
9. Design a retry policy for version conflicts without a hot-key storm.
10. Test opposing transfers without deadlock.
11. Design failure injection between commit, response and message acknowledgment.
12. Separate unit invariant checks from load and distributed fault testing.
