# Communication architecture practical answers

1. Immediate validation may use synchronous calls with propagated deadline and bounded dependencies; slow fulfillment can become a tracked async workflow.
2. A command requests an action; an event records an already-committed fact.
3. Commit domain row and outbox event atomically; relay can publish then crash before marking sent, causing duplicate publish.
4. Unique message ID and business effect commit in the same database transaction; duplicates observe existing inbox row and skip effect.
5. At-most-once can lose; at-least-once can duplicate. Both require an explicit business failure policy.
6. Bounded retries with reason metadata, quarantine, repair ownership and audited controlled redrive; preserve idempotency keys.
7. Account ID keeps same-account order but may create a hot partition; measure skew and only relax ordering if semantics allow.
8. Add optional fields, tolerant readers, safe defaults and compatibility tests across deployed versions; do not reuse enum meanings.
9. Alert on rising oldest age/depth, retry storms and consumer saturation with actionable thresholds tied to SLO and backlog drain time.
10. Return 202 plus durable operation ID/status resource and clear terminal-state semantics.
11. Propagate remaining deadlines and trace/correlation metadata across RPC and message headers; avoid untrusted context as authorization.
12. Avoid credentials and unnecessary personal data; use references to protected records and retention controls.
