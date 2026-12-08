# Phase 5 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Keep the customer-visible order and stock state in the authoritative transaction when both share the boundary. Write a notification intent in the same transaction. Deliver it asynchronously and use a deduplication key at the consumer. For an audit record mandated as part of order evidence, choose whether it commits with the order or use an equally durable trail with a documented completeness guarantee. A callback-only implementation can lose an event on restart. A transactional outbox adds relay, retention and operational monitoring.
