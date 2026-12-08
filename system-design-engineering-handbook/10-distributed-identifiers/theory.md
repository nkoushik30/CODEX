# Distributed Identifiers

Distributed identifiers must meet an explicit contract: uniqueness scope, ordering, generation availability, size, privacy and index locality. A value unique in one process may collide across nodes or restarts; a sortable id does not necessarily reflect exact commit order.

## Common approaches

Central database sequences provide simple ordering/uniqueness but can bottleneck or reduce availability. UUIDv4 uses randomness and has decentralized generation, but is not time sortable and index locality may be poor. UUIDv7 combines timestamp and randomness with sortable properties, but clock skew and same-time generation details matter. ULID similarly encodes time plus randomness and needs a monotonic strategy for same-millisecond ordering. Snowflake-style ids combine timestamp, worker id and sequence; uniqueness requires worker-id coordination, bounded clock rollback and sequence-overflow behavior.

## Correctness and operations

Define whether uniqueness is probabilistic or guaranteed under assumptions. Ensure worker ids do not duplicate after failover, deploy or lease expiry. If clocks move backward, pause/reject generation or use a logical component; never silently create duplicates. Monotonic ordering is usually per generator, not globally causal. Avoid exposing sequential ids when they leak volume or enable enumeration; separate public opaque references from internal keys. References: [RFC 9562 UUID](https://www.rfc-editor.org/rfc/rfc9562), [Snowflake architecture overview](https://blog.twitter.com/engineering/en_us/a/2010/announcing-snowflake), [ULID specification](https://github.com/ulid/spec), [Sonyflake](https://github.com/sony/sonyflake).

The lab implements a small Snowflake-like generator with injected time, worker bits and sequence rollover. It rejects clock rollback. It is process-local and omits worker allocation/persistence, so it is not a production uniqueness guarantee.
