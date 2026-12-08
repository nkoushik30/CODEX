# Distributed Consensus

Consensus lets a set of processes agree on an ordered value/log despite some failures, under explicit assumptions. It is distinct from replication: consensus can coordinate which state transition is committed, while replication stores copies. A consensus protocol cannot guarantee progress if the network/process assumptions needed for progress are violated.

## Safety and liveness

Safety means nothing bad happens: two different values are not both committed at the same log position, and committed history is preserved. Liveness means something good eventually happens, such as a new command commits, under timing/availability assumptions. Network delay is unbounded in an asynchronous model, so timeout-based failure detectors can suspect a slow node. Practical protocols use randomized elections/timeouts and make progress when communication stabilizes and a quorum can communicate.

## Raft and quorum concepts

Raft organizes a leader, terms/epochs, replicated log, majority-based elections and commitment rules. A candidate’s log freshness is checked so an outdated history does not win. Each voter grants at most one vote per term. A majority quorum intersects any other majority in a fixed odd-sized membership. Membership changes require a safe joint/transition protocol; simply changing the list can violate intersection. A former leader must be fenced by the current term/epoch at state owners. Raft is easier to explain than Paxos but still requires careful handling of persistence, snapshots, retries and client deduplication.

## Operational concerns

Consensus adds write latency and a quorum dependency. Monitor election frequency, commit latency, log lag, disk persistence, quorum health and snapshot/compaction. Do not use a distributed lock without fencing or assume a lease is valid after pauses. References: [Raft paper](https://raft.github.io/raft.pdf), [Paxos Made Simple](https://lamport.azurewebsites.net/pubs/paxos-simple.pdf), [etcd Raft documentation](https://github.com/etcd-io/raft), [Jepsen consistency models](https://jepsen.io/consistency).

The lab implements a tiny single-term vote ledger and majority calculation. It is not Raft: it has no network, persistence, terms advancing, log replication or commit protocol.
