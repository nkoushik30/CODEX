# Distributed Systems Foundations

A distributed system consists of independent processes that communicate over a network and can fail separately. There is no perfectly shared clock, network delay is variable, and a timeout cannot distinguish a slow peer from a failed one. Reliable design starts by stating failure assumptions, invariants, consistency expectations and recovery behavior.

## Time, ordering and causality

Wall clocks can jump and differ across machines; use monotonic clocks for local elapsed-time deadlines. A Lamport clock gives an order consistent with causality but cannot tell whether two events were concurrent. Vector clocks can represent causal partial order at metadata cost. Timestamps alone do not establish a globally correct event order. For business ordering, use an explicit sequence/authority within the relevant partition or an application-level conflict rule.

## Failure and retry

Processes may crash, pause, restart or become partitioned. A timeout is a suspicion signal, not proof of failure. Retries can amplify overload and duplicate side effects; bound attempts, apply exponential backoff with jitter, propagate deadlines, and retry only operations with safe idempotency semantics. A client timeout does not imply that the server cancelled work. Circuit breakers and bulkheads limit cascading load but need clear recovery and observability.

## Replication and consistency

Replication improves availability and read capacity but introduces lag and conflict handling. Strong consistency, linearizability, sequential consistency, causal consistency and eventual consistency make different guarantees; name the exact guarantee and scope. Quorum reads/writes only imply particular intersections under stated membership, failure and consistency assumptions. A leader does not make a system safe by itself; fencing/epochs prevent a former leader from writing after failover. Idempotency keys, transactional outbox/inbox patterns and deduplication address duplicate delivery, but exactly-once effects across arbitrary external systems generally require cooperation/transactions rather than a transport promise.

## Partitioning and coordination

Partition keys distribute data and define local ordering boundaries; skew creates hot partitions. Rebalancing moves state and must preserve routing/ownership correctness. Consensus protocols coordinate a replicated state machine under specific assumptions; they do not make network partitions disappear. Design for bounded retries, backpressure, durable state transitions and repair. References: [Lamport clocks paper](https://lamport.azurewebsites.net/pubs/time-clocks.pdf), [Gilbert and Lynch CAP proof](https://users.ece.cmu.edu/~adrian/731-sp04/readings/GL-cap.pdf), [Google SRE book: handling overload](https://sre.google/sre-book/handling-overload/), [Jepsen consistency models](https://jepsen.io/consistency).

## Small executable model

The companion fixture models vector-clock increment, merge and causal comparison. `before` means the left clock is no greater in every component and lower in at least one; `concurrent` means neither clock precedes the other. It is a teaching helper, not a replication protocol: it does not model membership changes, clock compression, durable storage or conflict resolution.
