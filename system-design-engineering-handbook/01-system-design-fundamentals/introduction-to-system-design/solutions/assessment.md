# Assessment solutions

1. Turn a functional promise and operating goals into a system with explicit state, boundaries, interfaces, failure behavior and evidence.
2. A one-JVM program still needs to preserve state invariants, manage concurrent callers and define how errors and restarts are handled.
3. Software engineering includes design, construction, verification and operation. Architecture identifies important structures and consequences. System design uses those structures to meet requirements.
4. Context shows users and external systems. Deployment shows placement, networking and shared infrastructure failure risks.
5. HLD shows clients and a shared authoritative store. LLD defines immutable requests, key replay, synchronization or transaction rules, types and tests.
6. An invariant holds across valid transitions. Remaining stock stays nonnegative, and each accepted operation affects stock at most once.
7. It owns the semantics and state transition for reserve and replay. Callers need the stable command, result and failure contract rather than inventory map updates.
8. It is where the system resolves conflicting stock updates and durably records the accepted outcomes under its consistency policy.
9. Requirement: a stock confirmation returns a status. Constraint: a site residency rule limits deployment. Assumption: peak traffic is eight times average.
10. Stateless replicas do not hold durable business state. The shared authority coordinates and preserves inventory and prior outcomes.
11. The local adapter returns `KEY_CONFLICT` and retains the original payload and outcome. A new intent uses a fresh key.
12. The monitor synchronizes one shared object in one JVM. A durable transaction coordinates persistent data across processes and can survive defined failures.
13. State the context, constraints, options, decision, consequences, and evidence and conditions for reviewing it.
14. Components exposed to one correlated failure belong to a failure domain relative to the failure under discussion. One power feed can cover several hosts.
15. Estimate ranges to compare feasible options, then use measured end-to-end behavior to check assumptions about load, latency and headroom.
16. Average `864000 / 86400 = 10/s`. Peak `80/s` under the given multiplier.
17. `24000 × 250 × 14 × 2 = 168,000,000 B`, or 168 decimal MB before overhead.
18. `150 × 0.02 = 3` mean in-flight requests at the given boundary.
19. Accumulation is `(170 − 100) × 20 = 1400`. At net drain `100 − 30 = 70/s`, it takes `20 s` in the model.
20. `144,000 / 1,440 = 100 per minute`, so about 300 in three minutes. Real volume clusters and replication timing varies.
21. Use `Client → API → transactional stock store` on confirmation and `committed outbox → delivery worker → provider` on the reminder path. Fail reminders separately from the stock outcome.
22. A shared transactional or otherwise exclusively owned authority. A private in-memory copy per replica can accept the final unit twice.
23. Processes on one host share host failure. Independent domains require proven isolation for the relevant network, power or site failure.
24. Authenticate at ingress and enforce the authorized client at the service. Evaluate replay identity and stock in one transaction or other atomic authority.
25. Synchronous commit preserves immediate confirmation but depends on store latency. Queuing moves the decision later. Regional allocations permit local decisions within quotas but may reject a depleted region even if stock remains elsewhere.
26. Compare logical operation identity and payload, the transaction commit and recorded outcome, and authoritative stock mutations over the interval. Two successful responses can be one replayed reservation.
27. Check per-item lock wait and duration, DB transaction paths, connection-pool wait, application queue utilization and traffic distribution. Low aggregate CPU can coexist with a hot lock or pool saturation.
28. New keys represent new attempts at the business level. Run two same-client equal orders with different keys while enough stock exists and observe two decrements. Preserve the original key on retry.
29. Confirm source-of-truth state and compare replica position with the commit. Use the primary or a replica proven current. Return unknown or temporary failure when authority cannot be queried.
30. Copy initial state defensively. Mutate the caller's map after construction and verify the adapter's stock stays unchanged.
31. Commit stock and outcome together. Send email asynchronously from durable evidence. Shut down or stub out the provider and check the booking persists and delivery can retry.
32. Accepted and pending indicate durable work admission without confirmed stock. Confirmed implies committed success. Rejected is a known terminal result or a documented preadmission failure. Unknown describes an outcome which cannot yet be verified and needs same-key recovery.
33. Establish currently authorized ownership with an enforceable writer fence. Only a verified takeover can commit under a newer epoch. If isolation cannot be resolved safely, pause confirmation or use separately defined stock allocations.
34. Use authenticated scope plus the request key and require authorization on every lookup. Try the same key from two tenants and reject attempts to force a different tenant via client data.
35. Estimate distinct outcomes, bytes and overhead over 90 days. Check how long retries and recovery actually require, what contains sensitive data, what limits abuse, and how an expired key is handled. Compare a shorter retention contract or durable tombstones.
