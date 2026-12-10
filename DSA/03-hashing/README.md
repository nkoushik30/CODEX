# Chapter 03 — Hashing

Eight dedicated A–O lessons cover the22 required hashing topics with Java17 code, proofs, matched normal/boundary traces, comparisons, exercises and separate answers. This is base instruction pending the final per-topic audit. A problem candidate or passing test does not certify final curriculum completion or online acceptance.

| Lesson | Scope | Java |
|---|---|---|
| [1. Tables/chaining](01-tables-chaining/README.md) | Functions, collisions, buckets, load factor, growth, expected/worst costs | [HashTables](examples/HashTables.java) |
| [2. Open addressing](02-open-addressing/README.md) | Linear, triangular quadratic, double hashing, tombstones, cleanup | [HashTables](examples/HashTables.java) |
| [3. Java keys/order](03-java-keys-order/README.md) | HashMap/Set, linked collections, TreeMap, equals/hashCode/custom keys | [HashDesign](examples/HashDesign.java) |
| [4. Frequencies/complements](04-frequency-complements/README.md) | Counts, Two Sum, index-pair counts, canonical value triplets | [HashApplications](examples/HashApplications.java), [HashPatterns](examples/HashPatterns.java) |
| [5. Prefix relations](05-prefix-relations/README.md) | Exact-sum counts, earliest-balance longest ranges | [HashApplications](examples/HashApplications.java) |
| [6. Anagram groups](06-anagram-groups/README.md) | Canonical count keys, stable group/member order | [HashApplications](examples/HashApplications.java) |
| [7. Consecutive runs](07-consecutive-runs/README.md) | Start-only set expansion, duplicate/extreme-value handling | [HashPatterns](examples/HashPatterns.java) |
| [8. Designs](08-hash-designs/README.md) | Access-order LRU, dense-array/index randomized set | [HashDesign](examples/HashDesign.java) |

```mermaid
flowchart LR
    K[Key] --> H[Hash and bucket reduction]
    H --> C{Collision policy}
    C --> L[Chaining: exact equality in bucket]
    C --> P[Probing: same route for every operation]
    P --> T[Deletion preserves route with tombstone]
```

All examples require non-null arguments; primitive maps accept every int key/value and use OptionalInt for absence. The anagram grouping method explicitly restricts words to lowercase a..z. Hash lookup bounds are expected under appropriate distribution and key-cost assumptions; deterministic collision-heavy worst cases remain documented. LRU/randomized designs are single-threaded.

From the repository root:

```sh
mkdir -p /tmp/dsa-hash-build
javac --release 17 -Xlint:all -Werror -d /tmp/dsa-hash-build DSA/03-hashing/examples/*.java DSA/03-hashing/tests/*.java
java -cp /tmp/dsa-hash-build HashTableChecks
java -cp /tmp/dsa-hash-build HashApplicationChecks
java -cp /tmp/dsa-hash-build HashDesignChecks
```

[Full verification](../scripts/README.md) also compiles [eight isolated judge adapters](leetcode-solutions/README.md). [Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Problems](PROBLEMS.md) · [Cheat sheet](CHEAT_SHEET.md) · [Revision](REVISION.md).

References retrieved2026-12-09: pinned OpenJDK17u HashMap/HashSet/LinkedHashMap/LinkedHashSet/TreeMap/Map source docs; Princeton LinearProbingHashST/SeparateChainingHashST. [Exact URLs, revisions and hashes](../research/source-checks.json), [research limits](../REFERENCES.md). Implementations/explanations here are original; Princeton linear deletion repairs clusters while our implementation uses tombstones. Official LeetCode metadata/access remain unverified.

[Previous: strings](../02-strings/README.md) · [Handbook](../README.md) · [Next: two pointers](../04-two-pointers/README.md)

<!-- generated-chapter-index -->

## Complete subtopic index

- [Hash functions, collisions, chaining and resizing](01-tables-chaining/README.md)
- [Open addressing: linear, quadratic and double probing](02-open-addressing/README.md)
- [Java map/set choices, ordering and key contracts](03-java-keys-order/README.md)
- [Frequencies, complement lookup, pair counts and hash-based triplets](04-frequency-complements/README.md)
- [Prefix sums with frequency and earliest-index maps](05-prefix-relations/README.md)
- [Canonical keys for grouping anagrams](06-anagram-groups/README.md)
- [Longest consecutive values with a start-only set scan](07-consecutive-runs/README.md)
- [Hash-based designs: LRU cache and randomized set](08-hash-designs/README.md)

## References and evidence

Original explanations and Java implementations accompany the [attributed research references](../REFERENCES.md) and [dated source receipts](../research/source-checks.json). External metadata/access is not verified by local code or index generation. New code after the user’s testing waiver is unexecuted. [Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Practice hints](../PRACTICE_HINTS.md).
