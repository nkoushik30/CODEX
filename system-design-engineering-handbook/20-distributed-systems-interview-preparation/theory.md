# Distributed Systems Interview Preparation

Distributed-systems interviews require reasoning from explicit models. State network timing assumptions, crash/Byzantine fault model, stable storage, membership and safety/liveness guarantees. An educational simulation can illustrate one invariant but is not a production consensus implementation.

## Consensus and replication

Paxos uses proposal numbers/promises and quorum acceptances; Multi-Paxos amortizes leader selection for repeated values. Raft organizes terms, leader election, log replication, commit index and state machine application. Discuss leader completeness, log matching, current-term commit rule and membership transitions. FLP shows deterministic consensus termination cannot be guaranteed in a fully asynchronous system with even one crash failure; practical protocols rely on timing/failure-detector assumptions for liveness while preserving safety.

Crash fault tolerance differs from Byzantine tolerance, where nodes may send arbitrary/conflicting messages; authentication and larger quorum assumptions apply. Quorum intersection depends on membership/configuration. CRDTs/vector clocks support specific convergence/causality properties but can increase metadata/conflict handling. Sloppy quorum availability can weaken consistency and requires repair.

## Interview approach

Draw a message timeline. Track term, log index, quorum and durable state. Separate a counterexample that violates safety from a liveness stall. For locks, explain leases/clock uncertainty and require fencing at the resource. For simulators, seed delay/drop/partition schedules, assert invariants over traces and document unmodeled persistence/network behavior.

## Research references

- Lamport, [Paxos Made Simple](https://lamport.azurewebsites.net/pubs/paxos-simple.pdf)
- Ongaro & Ousterhout, [Raft](https://raft.github.io/raft.pdf)
- Fischer, Lynch & Paterson, [Impossibility of Distributed Consensus](https://groups.csail.mit.edu/tds/papers/Lynch/jacm85.pdf)
- Gilbert & Lynch, [Brewer’s Conjecture and the Feasibility of Consistent, Available, Partition-Tolerant Web Services](https://users.ece.cmu.edu/~adrian/731-sp04/readings/GL-cap.pdf)
- Shapiro et al., [Conflict-free Replicated Data Types](https://inria.hal.science/inria-00555588/document)
