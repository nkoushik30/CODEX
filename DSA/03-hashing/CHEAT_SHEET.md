# Hashing — compact reference

| Question | Store | Critical rule |
|---|---|---|
| Membership | Set of prior values | Equality, not hash identity |
| One target pair | Value→earliest index | Query before inserting current |
| Pair count | Value→prior frequency | Multiplicity contributes separately |
| Exact-sum range count | Prefix→frequency, seed0→1 | Query P−target before insertion |
| Longest balanced range | Balance→earliest index, seed0→−1 | Never overwrite earliest |
| Anagram groups | Canonical immutable count/sorted key→members | Content equality and unambiguous fields |
| Consecutive values | Set; start if predecessor absent | Guard MIN/MAX arithmetic |
| LRU | Hash lookup+mutable recency order | Access-order, not insertion-order |
| Randomized set | Dense array+value→index | Update moved-last index on delete |

Chaining: expected O(1+α) lookup under uniform hashing, worst O(n); rehash Θ(m+n). Open addressing needs NEVER/LIVE/TOMBSTONE; never stop at tombstone. Linear h+i, triangular h+i(i+1)/2, odd-step double h+i*s for power-of-two capacities. Full coverage does not imply good probe distribution. Live/occupied thresholds differ to amortize deletion cleanup; expected rehash O(m), worst O(m²) for repeated colliding insertions.

HashMap/HashSet have unspecified iteration. Linked variants default to insertion order. TreeMap uses comparator-sorted order/O(log n) comparisons. HashMap traversal O(capacity+size), linked traversal O(size). Equal keys must hash equally; converse false. Immutable int record keys are safe, array components remain shallow. get-null is not enough to identify absence in a nullable map.

Include key hash/equality/comparison cost and output size. Sum arithmetic promotes to long before adding; an arbitrary long target difference may still require checked subtraction. Triplet final sorting adds O(u log u). Snapshot inspection is O(n), even if ordinary structure operations are expected O(1).

[Lessons](README.md) · [Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md)
