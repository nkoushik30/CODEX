# Hash functions, collisions, chaining and resizing

## A — From keys to buckets

A dictionary associates one value with each key. A hash function maps a key to an integer fingerprint; a capacity-dependent reduction chooses a bucket. Distinct keys can collide, so equality must still be checked. A table is not a sorted collection, and a hash code is not a unique identifier or encryption.

Our educational map stores every int key/value, including MIN_VALUE, and reports absence with OptionalInt. Capacity is a power of two≥4, at most2^29; requests outside1..2^29 reject. Allocation failure is possible at large sizes. These are single-threaded teaching implementations, not drop-in java.util.Map implementations.

## B — Invariants and correctness

For chaining, each live node belongs to the bucket computed from its key under the current capacity, and each key appears once. Lookup scans that bucket and checks exact integer equality. Put scans for an existing key before creating a new head; replacing a value leaves size unchanged. Remove relinks the predecessor or bucket head and decrements size once. These operations preserve the invariant and therefore dictionary semantics.

Rehashing cannot just copy bucket positions because the mask changes. Relink every node into its newly computed bucket, preserving its key/value and saving its old next pointer before overwriting links. Every old node is visited once. Counts are unchanged. This implementation doubles before live load exceeds3/4 and never shrinks.

## C — Model

```text
capacity4, spread(k)=k^(k>>>16), bucket=spread(k)&3
bucket0 -> (4,20) -> (0,10) -> null
bucket1 -> null
collision: both keys share bucket0 but remain separate entries
```

## D — Steps

Choose a deterministic hash consistent with equality; spread high bits before masking. Scan the chain for get/update/delete. On a new put, grow at the documented threshold, recompute its bucket, insert at head. `abs(hash)%capacity` is unsafe for MIN_VALUE because its absolute value is still negative; a power-of-two mask avoids that issue here. Masking alone does not turn a poor hash into a random one.

## E — Runnable implementation

[HashTables.java](../examples/HashTables.java), `Chaining`, provides get/put/remove/size/capacity and a main. [HashTableChecks.java](../tests/HashTableChecks.java) compares thousands of mixed operations with Java HashMap, including replacement, collisions, deletion and extreme ints. Compile examples/tests together with Java17 as shown at [chapter home](../README.md).

## F — Two dry runs

Normal capacity4: put(0,10)→bucket0=(0,10), size1; put(4,20)→head(4,20)→(0,10), size2; put(4,21) finds existing head, returns old20 and keeps size2; remove0 scans past4 and unlinks0; get4 returns21. Head and nonhead deletion are different relink cases.

Boundary growth: capacity4 put keys0,4,8, all bucket0, reaches size3. New key12 would make4>3, so double to8. Relinking moves keys0/8 to bucket0, key4 to bucket4, then12 joins bucket4. Every mapping remains available. Missing removal returns empty without changing size; a stored MIN_VALUE is present, not an absence sentinel.

## G — Approaches

An unsorted entry list needs O(n) lookup but is simple for tiny maps. Direct addressing uses O(U) memory for a small bounded universe. Separate chaining stores collision nodes; open addressing stores entries in the array itself. A balanced search tree offers ordered O(log n) operations. The choice depends on key range, ordering, memory and adversarial behavior.

## H — Complexity and assumptions

For n entries and m buckets, load α=n/m. Under a suitable uniform-distribution model, expected chain length is α and lookup costs O(1+α), plus key hashing/equality cost. Worst case all n keys collide, so lookup/update/removal is O(n). This int hash is deterministic and does not guarantee uniform distribution against chosen inputs. Rehash Θ(m+n) time and O(m) new bucket storage; doubling bounds total allocation/rehash work linearly over an insertion sequence. That amortizes resizing, not adversarial chain traversal. Space O(m+n); these maps do not shrink after deletion.

## I — Recognition

Fast membership, counts, ID lookup and sparse state storage suggest dictionaries. Ordered predecessor/range queries suggest a tree. Memory fixed by the whole key universe suggests direct addressing only when that universe is genuinely small.

## J — Failure modes

Do not equate hash equality with key equality, use an int payload as a missing sentinel, forget to update size on deletion, or overwrite next before preserving it during rehash. Load factor uses live entries divided by bucket count; it is not the probability of collision. Java HashMap is more elaborate than this linked-chain teaching map.

## K — Practice

Candidate [706. Design HashMap](https://leetcode.com/problems/design-hashmap/) (reported Easy), [705. Design HashSet](https://leetcode.com/problems/design-hashset/) (Easy), [217. Contains Duplicate](https://leetcode.com/problems/contains-duplicate/) (Easy). Official metadata/access unverified; Recommended706/705, Must Do217;30/25/15 minutes; Not Started. Adapt judge absence/alphabet constraints explicitly.

## L — Worked design

For a local706-style task put1→1, put2→2, get1→1, get3→missing, update2→1, get2→1, remove2, get2→missing. The educational OptionalInt result supports every int payload; a judge may specify−1 for absence with a restricted value domain. Translating that interface does not change collision resolution.

## M — Exercises

1. Implement chaining replacement and deletion at head/middle/tail.
2. Force keys0,4,8,12 through capacity4 growth and show their new buckets. Compare all mappings with a reference map.

[Separate answers](../SOLUTIONS.md).

## N — Interview checks

**Why equality after hashing?** Different keys can share a bucket/hash. **Expected vs amortized?** Distribution governs search cost; occasional resizing governs amortization. **Why recompute on growth?** Bucket reduction depends on capacity. **Can load exceed1 in chaining?** Yes, chains hold multiple entries, though cost grows.

## O — Revision and references

Prove the one-key/one-bucket invariant, trace a collision and a resize, and qualify every O(1) claim. Retrieved2026-12-09: Princeton SeparateChainingHashST and OpenJDK HashMap; exact pinned URLs/hashes in [receipts](../../research/source-checks.json). Our threshold, int domain and absence contract are independently chosen.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [217. Contains Duplicate](https://leetcode.com/problems/contains-duplicate/) | Easy | Array, Hash Table, Sorting | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#217) | Not Started |
| [706. Design HashMap](https://leetcode.com/problems/design-hashmap/) | Easy | Design, Array, Hash Table, Linked List, Hash Function | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#706) | Not Started |
| [705. Design HashSet](https://leetcode.com/problems/design-hashset/) | Easy | Design, Array, Hash Table, Linked List, Hash Function | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#705) | Not Started |

[Previous lesson](../../02-strings/09-palindrome-radii/README.md) · [Next lesson](../02-open-addressing/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
