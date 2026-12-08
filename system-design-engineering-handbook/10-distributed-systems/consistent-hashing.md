# Consistent hashing, replication and membership changes

**Prerequisite:** hash maps, ordered search and basic sharding. **Goal:** reason about which keys move, quantify load skew, and implement a deterministic route. This chapter uses a sorted token ring in Java and the locally executed [design labs](../labs/README.md).

## Modulo placement and its problem

A mapping like `hash(key) % N` is simple with a fixed group of N equal shard slots. When N changes, the divisor changes for every key. For evenly distributed integers and contiguous shard IDs, when moving from N to N+1, only about `1/(N+1)` retain their old owner: the residues agree for N of the `N(N+1)` possible positions over a common period. A move from three to four shards therefore relocates about 75% of keys by this model. Repeating writes for that amount can overload storage, evict warm caches and make rebalancing take longer than the membership change.

## Ring placement and invariants

Put server tokens and hashed keys into the same ordered numeric space. Find the first token at or after a key's hash, wrapping to the smallest token when needed. The chosen server owns the arc from its predecessor token, exclusive, to its token, inclusive. In a simple ring spanning 0–99 with A at 20, B at 50, and C at 80, the key position 35 belongs to B. Position 95 wraps to A. Add D at 60: only positions in the arc `(50, 60]` change in this one-token example. Position 55 now belongs to D. Remove B from the original ring and positions formerly on B go to C. Keep tokens for other nodes unchanged during a membership change to preserve that property. An implementation can use a sorted array with binary search or a tree map with ceiling lookup. Define equality at endpoints and wrap deterministically.

```mermaid
flowchart LR
  K[Key hash 55] --> Search[Find first token at or after 55]
  Search --> D[D at 60 after addition]
  D --> C[C at 80 as next distinct owner]
  Search -.-> A[Wrap to A when beyond last token]
```

For N equally weighted servers with comparable token counts, a new server should own about `1/(N+1)` of the space in expectation under random placement. Actual intervals are uneven. One token per server has high relative variation. Virtual nodes give each physical node multiple points, average interval variation and allow weighted placement by granting more points to larger nodes. They increase membership metadata and the number of token spans involved in routing or repair. A uniform hash spreads distinct keys, not traffic to a single popular key. Larger objects can also skew actual bytes relative to key counts.

## Implementation and complexity

[ConsistentHashRing.java](../labs/java/ConsistentHashRing.java) maps deterministic SHA-256 digest bits into a 63-bit non-negative range. Domain prefixes distinguish server-token and record-key inputs. Every immutable membership snapshot registers each `(node, virtual index)` once in a `TreeMap`. The method uses a sorted suffix and then prefix to find the nearest successor. Placement setup is `O(T log T)` for T total tokens and `O(T)` memory. One owner lookup starts in `O(log T)` and reads one result. Choosing R distinct physical replicas scans token entries in ring order and skips repeated physical node names. This adds O(walk length) work and O(R) result memory. Worst-case traversal examines T points. The class detects hash collisions on registered points and fails rather than silently reassigning an arc. A real ring needs coordinated collision handling and a versioned membership distribution strategy.

## Replication and change procedure

A replication policy selects R distinct physical owners. Distinct nodes might still share a rack, network or availability zone. Make topology part of replica selection if it matters to the business. The placement function determines where a key *should* live under a membership epoch. It does not transfer state or determine the valid write authority. To add a member, make a new version of membership, identify affected ranges, backfill or stream state, verify checksums and replication lag, and control how readers and writers switch. A stale router might otherwise read a cold owner or write to an obsolete one. Use a migration protocol with explicit write authority, fencing where needed, bounded dual reads or replays, and verification before removing old data. Redis Cluster is a contrasting design with a fixed set of hash slots whose ownership is explicitly managed.

## Guided experiment

Run `labs/verify.sh` from this handbook with JDK 21. It compares three fixed nodes with a fourth added, using 20,000 deterministic labels and 128 tokens per member. It verifies every remapped key moved to the added owner, that removal reverses its affected keys under the same membership data, that reordered node input changes nothing, and that replicas are distinct. The ratio describes this fixture and implementation. It is not a cluster or production benchmark.

## Independent exercise

Change virtual nodes to 1, 16 and 128. Count keys, moved fraction and replica distribution across ten deterministic membership names. Then assign 20% of request volume to just one key. Explain when unequal replica distribution points to a bug versus poor sampling or ring geometry. Additional case: design a migration between a three-node server layout and five nodes with different capacity. Specify one reversal and one failure before the new owner caught up.

## Reference approach

A correct membership addition never changes a key from one old owner to another when existing token coordinates are fixed. Record available key count per owner and span sizes independently of input order. A hot key still routes to a single first owner regardless of vnode count. More vnodes improve allocation balance across distinct keys, but caching, per-key admission control, read replication or a data-model change may still be required for skewed access. For migration, use topology-aware replicas, guarded sync, log catch-up and a clear authority handoff. Reversing membership without accounting for writes accepted by a new owner can lose data. Compare key movement, bytes, and load, and do not treat an even key count as proof of even cost.

## Interview and assessment

1. Why does changing the modulo divisor remap most keys? Compare residues over a common period.
2. Which intervals move when one new point lands? The predecessor-to-new-point interval moves from the prior successor.
3. What if all virtual tokens chosen during replication currently belong to one physical node? Skip duplicates and continue, enforcing topology separately when required.
4. Does consistent hashing solve membership consensus? Routing depends on an agreed or versioned membership snapshot. The hashing function itself does not create one.
5. How would you recover from a stalled transfer? Keep a real authoritative owner, monitor the handoff and reconcile transferred ranges before committing any change.

## Sources

The following implementation sources were accessed on 2026-12-08. The Karger paper copy at Princeton was inaccessible from this environment. [Ketama continuum](https://raw.githubusercontent.com/RJ/ketama/master/README) · [Redis Cluster specification](https://raw.githubusercontent.com/redis/redis-doc/master/docs/reference/cluster-spec.md)
