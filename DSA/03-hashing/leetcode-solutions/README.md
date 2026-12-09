# Isolated hashing judge adapters

Each folder contains one standalone judge source and local JudgeChecks. Compile each folder independently because Solution/JudgeChecks names repeat. The [root validator](../../scripts/README.md) recognizes Solution.java, LRUCache.java and RandomizedSet.java and compiles each with its interface checks.

| Candidate | Primary source | Approach/worked lesson |
|---:|---|---|
| 1 | [Solution](1/Solution.java) | [Complement lookup](../04-frequency-complements/README.md) |
| 15 | [Solution](15/Solution.java) | [Hash triplets, canonical values](../04-frequency-complements/README.md) |
| 49 | [Solution](49/Solution.java) | [Lowercase count-vector groups](../06-anagram-groups/README.md) |
| 128 | [Solution](128/Solution.java) | [Start-only consecutive scan](../07-consecutive-runs/README.md) |
| 525 | [Solution](525/Solution.java) | [Earliest prefix balance](../05-prefix-relations/README.md) |
| 560 | [Solution](560/Solution.java) | [Prefix frequencies](../05-prefix-relations/README.md) |
| 146 | [LRUCache](146/LRUCache.java) | [Access-order bounded cache](../08-hash-designs/README.md) |
| 380 | [RandomizedSet](380/RandomizedSet.java) | [Dense array and inverse indices](../08-hash-designs/README.md) |

All implementations are original and locally checked, not submitted online. Official current constraints/metadata/access remain unverified. Candidate560 checks long-to-int result narrowing. Candidate15 returns lexicographically ordered unique triples and includes an O(u log u) final sort. Grouping49 deliberately assumes lowercase a..z. Candidate146 uses−1 for missing per conventional interface, while the broader local API uses OptionalInt. Candidate380's getRandom throws on empty; the shared local API returns OptionalInt.empty. Snapshot/helper methods in adapters are additional conveniences, not new judge requirements.

[Separate worked answers](../SOLUTIONS.md) · [Metadata provenance](../../problems.json)
