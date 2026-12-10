# Hash-based designs: LRU cache and randomized set

## A — Combine structures to meet all operations

A hash map answers key lookup but does not alone maintain eviction order or choose a uniformly indexed random item. LRU combines lookup with a recency list. Randomized set combines an array with a value→index map. Both are single-threaded here; every int payload is valid and absence uses OptionalInt.

LRU capacity is nonnegative, and capacity0 stores nothing. Successful get and put mark a key most recent. Missing get leaves order unchanged. RandomizedSet insert/remove report whether membership changed; randomValue is empty on an empty set and otherwise selects a uniform array index using a seeded java.util.Random.

## B — Invariants and proofs

LRU uses an access-order LinkedHashMap whose iteration runs least→most recently accessed. After put, evict the eldest if size exceeds capacity. Since get/put move an existing entry to the most-recent end, the eldest is precisely the correct victim. Eviction is only needed once because each call adds at most one new entry. This leverages a standard library list+hash design; a manual doubly-linked-list implementation is a useful later extension.

Randomized set invariant: index[value] equals its unique position in the dense array, and every array slot has one matching map entry. Insert appends and records its index. Delete removes the target map entry and last array element; if the target was not last, move that last value into the hole and update its index. The remaining dense array has each live value once. Uniform selection of an index therefore gives equal selection probability to each live value under the PRNG's bounded-selection model.

## C — Diagram

```text
LRU capacity2: least [1 <-> 2] most ; get1 -> [2 <-> 1]
put3 -> [2 <-> 1 <-> 3] -> evict2 -> [1 <-> 3]
random set: values [7,9,4], index {7:0,9:1,4:2}
remove9: move last4 into hole1 -> [7,4], index {7:0,4:1}
```

## D — Steps

Use `new LinkedHashMap<>(16,.75f,true)` for access order. On put trim the first key with the active iterator; do not modify through an unrelated map call while iterating. For randomized deletion distinguish deleting last from filling a hole. Random retrieval never removes or changes membership. Seed injection makes demonstrations reproducible; it does not make the data structure cryptographically random.

## E — Java

[HashDesign.java](../examples/HashDesign.java) supplies LruCache and RandomizedSet, plus snapshot methods for inspection. [HashDesignChecks.java](../tests/HashDesignChecks.java) uses an independent map+recency-list cache model across capacities0..5, and a reference HashSet across6,000 random membership operations. Random samples are checked for membership/empty behavior, not claimed as a statistical proof of perfect uniformity.

## F — Two dry runs per design

LRU normal cap2: put1→10 order[1]; put2→20 [1,2]; get1 returns10 [2,1]; put3→30 temporarily[2,1,3], evict2→[1,3]; get2 returns empty, order unchanged. Tricky cap0: put1 temporarily inserts then immediately evicts, leaving[]; get1 empty. Updating an existing key does not increase size but does move it to most recent.

Randomized normal insert7→[7]/{7:0}; insert9→[7,9]/{7:0,9:1}; insert4→[7,9,4]; remove9 moves4 from2 into1→[7,4]/{7:0,4:1}. A random index0/1 now maps to exactly one live value. Tricky remove last4 from[7,4] just removes last and its map entry; no move occurs. Reinsert7 returns false, missing removal returns false, and an empty set returns OptionalInt.empty rather than calling nextInt(0).

## G — Alternatives

A list-only cache needs O(n) lookup/move; a timestamp map with full scan needs O(n) eviction. Hash+linked recency gives expected amortized O(1) operations. A manual doubly linked list exposes that same invariant directly. For randomized sets, selecting an iterator offset from HashSet takes O(n); an array supplies indexable O(1) retrieval. Array-only removal requires O(n) search without the index map.

## H — Complexity

LRU expected amortized O(1) get/put and O(capacity) retained entries under ordinary key hashing, with occasional resize costs. Snapshots take O(n) time/space and are not part of that O(1) claim. RandomizedSet insert/delete expected amortized O(1), array append amortized rather than every call constant, random index lookup O(1), storage O(n). Randomized PRNG behavior and hash distribution are separate assumptions. Thread-safe composition would need synchronization covering the entire multi-structure operation.

## I — Recognition

“Least recently used” requires both keyed lookup and mutable order. “Uniform random existing element plus O(1) updates” requires a dense indexable collection and inverse lookup. Duplicates permitted is a different randomized-collection task needing sets of indices.

## J — Mistakes

Insertion-order LinkedHashMap is FIFO-like, not LRU. A miss must not create an entry. Removing a dense-array middle value without updating the moved last value's index corrupts future deletions. Swap-delete does not preserve order. An OptionalInt result avoids conflating missing with−1.

## K — Practice

[146. LRU Cache](https://leetcode.com/problems/lru-cache/) (reported Medium), [380. Insert Delete GetRandom O(1)](https://leetcode.com/problems/insert-delete-getrandom-o1/) (Medium), [381. Insert Delete GetRandom O(1) - Duplicates allowed](https://leetcode.com/problems/insert-delete-getrandom-o1-duplicates-allowed/) (Hard). Official metadata/access unverified. Must Do146/380, Advanced381;45/35/60 minutes; Not Started.381 is an extension, not solved by the unique-value implementation unchanged.

## L — Worked task

For local146 summary cap2, the normal trace in F evicts2 after get1 refreshes1. A map that only remembers insertion order would evict1 incorrectly. For local380, the invariant after deleting9 from[7,9,4] is that4's inverse index becomes1, so a later remove4 finds the correct slot; leaving it at2 would access an invalid position.

## M — Exercises

1. Implement LRU with access-order LinkedHashMap and test capacities0/1/2, updates and misses against a simple recency-list model.
2. Implement dense-array randomized set; test deletion from middle/last and prove uniform index sampling gives uniform live-value sampling.

[Separate answers](../SOLUTIONS.md).

## N — Interview checks

**Why two structures?** Each supplies an operation the other lacks. **Why swap-delete?** Avoids shifting all later elements. **Does swap-delete preserve order?** No. **Why no statistical-test proof?** A finite sample cannot prove the mathematical distribution. **Concurrency?** Protect updates across all combined state.

## O — Revision and reference

Write both invariants, trace an eviction and a moved-last update, and state empty/capacity policies. Retrieved2026-12-09: OpenJDK LinkedHashMap documents access order and eviction hooks; [receipt](../../research/source-checks.json). Implementations and model tests here are original.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [380. Insert Delete GetRandom O(1)](https://leetcode.com/problems/insert-delete-getrandom-o1/) | Medium | Design, Array, Hash Table, Math, Randomized | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#380) | Not Started |
| [381. Insert Delete GetRandom O(1) - Duplicates allowed](https://leetcode.com/problems/insert-delete-getrandom-o1-duplicates-allowed/) | Hard | Design, Array, Hash Table, Math, Randomized | Advanced | 65 min | [Three prompts](../../PRACTICE_HINTS.md#381) | Not Started |
| [1. Two Sum](https://leetcode.com/problems/two-sum/) | Easy | Array, Hash Table | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#1) | Not Started |

[Previous lesson](../07-consecutive-runs/README.md) · [Next lesson](../../04-two-pointers/01-sorted-sums/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
