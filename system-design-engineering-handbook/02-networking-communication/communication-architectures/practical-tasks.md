# Communication architecture practical tasks

1. Choose request/response or messaging for a user-facing synchronous checkout decision and justify latency/failure boundaries.
2. Distinguish a command from an event in an order workflow.
3. Draw a transactional outbox flow and identify duplicate publish windows.
4. Design an inbox key and atomic consumer transaction for a redelivered message.
5. Compare at-most-once and at-least-once delivery failure modes.
6. Define poison-message retry, dead-letter inspection and safe redrive policy.
7. Select partition keys for per-account ordering and discuss hot keys.
8. Propose additive schema evolution and enum/unknown-field behavior.
9. Define queue depth, oldest age, retry and consumer-saturation alerts.
10. Explain how async workflow status should be exposed to a client.
11. State where deadlines, correlation IDs and trace context travel.
12. Identify sensitive content that should not be placed in persistent messages.
