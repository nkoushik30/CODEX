# Distributed Time and Ordering

Distributed systems have no perfectly synchronized global clock. Wall-clock timestamps can differ, jump due to synchronization, or be assigned before a delayed event arrives. A timestamp sort is not automatically a causal order. Define whether a requirement is elapsed-time measurement, event chronology, per-entity ordering or causality.

## Physical and monotonic clocks

Use monotonic clocks for local durations and deadlines because wall clocks can move backward/forward. NTP/PTP reduce clock offset but retain uncertainty and operational failure modes. If wall-clock ordering is business critical, specify tolerated skew, tie-breaking and correction behavior. Do not use client-provided timestamps as trusted sequence authority.

## Logical clocks

Lamport clocks increment on local events and set receive time to `max(local, received)+1`; if A causally precedes B, its Lamport value is lower, but the converse is not guaranteed. A total order can be made by tie-breaking `(clock,node_id)`, but this deterministic order does not prove causality. Vector clocks track per-node counters and can distinguish concurrent histories at metadata cost. Hybrid logical clocks combine physical time with a logical component to retain useful time locality and causal ordering under bounded assumptions.

## Ordering scope

Global total order requires coordination and can limit availability/throughput. Often the requirement is per-account or per-partition order; route events through the same sequencer/partition. Deduplication and idempotency handle retries, while sequence numbers detect missing or reordered updates. References: [Lamport clocks paper](https://lamport.azurewebsites.net/pubs/time-clocks.pdf), [NTP RFC 5905](https://www.rfc-editor.org/rfc/rfc5905), [Google Spanner TrueTime paper](https://research.google/pubs/spanner-googles-globally-distributed-database/), [CockroachDB HLC overview](https://www.cockroachlabs.com/blog/living-without-atomic-clocks/).

The lab demonstrates Lamport send/receive updates and deterministic tie-breaking. It does not model physical clock uncertainty, network transport or a global sequencer.
