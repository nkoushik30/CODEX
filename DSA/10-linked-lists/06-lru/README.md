# Manual LRU cache: keyed lookup plus doubly linked recency

## A — Purpose and contract

LRU evicts the least recently accessed key when a new insertion exceeds capacity. This manual design combines HashMap<Integer,Entry> with a cyclic doubly sentinel bucket. Get hit and existing-key put refresh recency; miss leaves it unchanged. Capacity≥0, cap0 stores nothing. Every int payload valid and OptionalInt distinguishes absence. Single-threaded operations maintain all state together; diagnostic snapshots are separate linear work.

## B — Invariant and correctness

Invariant: exactly one map entry and one linked entry per live key; root.next least recent,root.previous most recent,root links to itself when empty. Lookup supplies the node in expected O(1), doubly unlink repairs both neighbors, append before root makes it most recent. New insertion at full capacity removes root.next from both structures; this is exactly least recent by the invariant. Updating an existing key changes its value/position but not size. Sentinel identity is never a cached key, even when real key0 exists.

## C — Model

```text
root <-> least <-> ... <-> most <-> root
map key -> that exact linked Entry
hit: unlink known node; append before root
full new key: remove root.next, then append new
```

## D — Steps

Validate capacity; on get lookup/absent elseunlink+append+return. On put0capacityreturn; existing update/refresh; otherwise evict if size==capacity, insert map/node and append. Bucket.unlink clears removed node links after reconnecting neighbors; private node fields protect invariants. Snapshot walks with a bounded expected-count guard, not null termination on the sentinel cycle.

## E — Complete Java

[ListCaches.java](../examples/ListCaches.java): Lru and shared Entry/Bucket. [ListCacheChecks.java](../tests/ListCacheChecks.java) compares with an independent value map+ArrayList recency model across capacities0..6 and randomized hits/misses/updates/evictions, including−1/MIN values. [Earlier library-based LRU](../../03-hashing/examples/HashDesign.java) is a complete alternative using access-order LinkedHashMap; this page supplies the previously pending manual list/map extension.

## F — Normal and boundary dry runs

Normal cap2: put1→10 gives[1];put2→20[1,2];get1 returns10 and[2,1];put3→30 evicts2,[1,3];get2 empty with order unchanged. Tricky cap0put ignored/getempty;cap1 key0→−1 returns present−1, then put1 evicts0. Existing-key put updates value and refreshes without increasing size; moving the only entry detaches/reappends through the same sentinel rules.

## G — Approaches

A list-only cache needs O(n) lookup/move. A timestamp map with full eviction scan needs O(n) eviction. Map+known doubly node gives expected constant operations; access-order LinkedHashMap packages the same idea with a library contract. FIFO insertion order differs because reads do not refresh. LFU uses frequency before recency and is a different policy.

## H — Complexity

Get/put expected amortized O(1) under HashMap assumptions, O(capacity) live map/nodes. Pointer edits O(1); occasional hash resize and key operations are included by expected/amortized qualifiers. leastToMostRecent snapshot O(n) time/output space and excluded from get/put claims. No new payload array/list is rebuilt per access.

## I — Recognition

“Least recently used” needs keyed lookup and an updateable total order. Doubly links permit O(1) removal of the known map node; singly links lack its predecessor unless additional state is maintained. Decide whether reads/updates count as access.

## J — Common mistakes

Do not use insertion-order as LRU, scan the list after map lookup, move only one doubly link, evict the sentinel, leave an evicted node in the map, or conflate−1 with absent in the broad standalone API. Cached Entry.key is immutable so its map identity stays consistent.

## K — Practice

[146. LRU Cache](https://leetcode.com/problems/lru-cache/) (reported Medium), with original capacity/update/recency exercises and [460. LFU Cache](https://leetcode.com/problems/lfu-cache/) (Hard) as a policy comparison. Metadata/access unverified. Must Do146, Recommended460 after next lesson;45/60 minutes; Not Started. Final per-topic practice breadth remains under audit.

## L — Worked task

Local146 cap2 put1,put2,get1,put3 must evict2. A FIFO list would evict1 incorrectly because it ignores the successful read. The manual source and reference model agree on both returned values and entire recency sequence, making incorrect tie/order handling visible beyond one example.

## M — Exercises

1. Implement sentinel+map LRU and compare every operation with a simple map/list model.
2. Test cap0/1, existing updates, misses, real key0/negative payloads and exact eviction order. [Answers](../SOLUTIONS.md).

## N — Interview checks

Why doubly? Remove a known node without predecessor search. Why sentinel? Uniform empty/head/tail edits. Why expected O(1)? Hash lookup assumptions remain. Does a diagnostic snapshot cost O(1)? No, it walks all entries.

## O — Revision and references

Prove map/list bijection and recency meaning after every public operation. JDK LinkedHashMap/LinkedList references retrieved2026-12-09; [receipts](../../research/source-checks.json). Manual code/proofs original.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [146. LRU Cache](https://leetcode.com/problems/lru-cache/) | Medium | Design, Hash Table, Linked List, Doubly-Linked List | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#146) | Not Started |
| [21. Merge Two Sorted Lists](https://leetcode.com/problems/merge-two-sorted-lists/) | Easy | Recursion, Linked List | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#21) | Not Started |
| [206. Reverse Linked List](https://leetcode.com/problems/reverse-linked-list/) | Easy | Recursion, Linked List | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#206) | Not Started |

[Previous lesson](../05-topology-copies/README.md) · [Next lesson](../07-lfu/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
