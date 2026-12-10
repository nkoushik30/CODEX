# Frequencies, complement lookup, pair counts and hash-based triplets

## A — Remember only useful prior state

Frequency maps answer multiplicity questions; membership sets answer existence. Two Sum asks for distinct positions whose values add to a target. Pair counting asks how many index pairs qualify. Unique triplets ask for distinct value triples using three distinct positions. Duplicates have different roles in these outputs, so choose the result contract first.

All methods accept non-null int arrays without mutating them. Pair/triplet targets are long; sums and differences use long. Frequency output preserves first appearance. Triplets are canonical sorted values and returned in lexicographic order, not index triples.

## B — Invariants and proofs

Before processing position j, the two-sum map holds earliest positions only from0..j−1. Query target−value[j] before inserting current value, preventing self-pairing. Every valid pair has a later position; when visited, its earlier complement is available. For counting, store frequencies rather than one index: each earlier occurrence contributes exactly one pair with this j, and no pair is counted twice.

For triplets fix i, then scan j>i with a set of values from i+1..j−1. Query target−a[i]−a[j], then insert a[j]. Each discovered triple uses distinct positions. Every valid index triple is found when its smallest/largest indices are i/j. Sort its three values and store an immutable Triple in a set to deduplicate repeated value combinations. Final sorting makes output deterministic.

## C — State picture

```text
pair target6, input [3,3,3]
before j0: {}      add0 pairs
before j1: {3:1}   add1 pair
before j2: {3:2}   add2 pairs -> total3
```

## D — Steps

Count each value with merge. For twoSum query a long complement, range-check before narrowing to int, then putIfAbsent the first index. For pairCount accumulate the prior frequency, then increment. For triplets use one fresh seen set per fixed first index; canonicalize and deduplicate results. Targets outside the possible sum of two/three ints return empty/zero early.

## E — Java

[HashPatterns.java](../examples/HashPatterns.java): twoSum. [HashApplications.java](../examples/HashApplications.java): frequencies, pairCount, triplets. [HashApplicationChecks.java](../tests/HashApplicationChecks.java) independently enumerates index pairs/triples and compares outputs, including duplicates and numeric extremes. Returning an empty index array distinguishes “no pair” from any valid index0.

## F — Two dry runs per method

Frequency normal[2,1,2]: map states{2:1}, {2:1,1:1}, {2:2,1:1}; key order[2,1]. Boundary empty→empty; MIN_VALUE is an ordinary key.

TwoSum normal[2,7,11,15], target9: at0 want7 absent, store2→0; at1 want2 present0, return[0,1]. Tricky[3,3],6: at0 want3 absent, store3→0; at1 want3 finds0, return[0,1]. Inserting before querying could incorrectly use[0,0]. Empty/single input returns[].

Pair count normal[3,3,3],6 adds0,1,2→3. Tricky[MAX_VALUE,MAX_VALUE], target4294967294L: first wantedMAX absent; second sees oneMAX, count1. An int addition would overflow. TargetLong.MAX_VALUE is outside any pair sum and returns0.

Triplets normal[-1,0,1,2,-1,-4],0: fixing i0=−1, j2=1 finds prior0 and emits(−1,0,1); j4=−1 finds prior2 and emits(−1,−1,2). Other first indices may rediscover combinations; set removes duplicates. Sorted output[(−1,−1,2),(−1,0,1)]. Tricky[0,0,0,0],0: no hit until a third distinct position exists; every later hit canonicalizes to(0,0,0), returned once. [0,0] gives no triplet.

## G — Approaches

Brute twoSum/pair count O(n²) time/O(1) workspace; hashing expected O(n) time/O(n) space. Sorting plus two pointers also solves value pairs but needs original-index bookkeeping for index output. Brute triplets O(n³); hash per fixed i gives expected O(n²) search work. Sorting plus two pointers gives deterministic O(n²) work after O(n log n) sort with different mutation/order considerations.

## H — Complexity

Frequencies/twoSum/pairCount expected O(n), O(d) map entries, plus output. Triplets expected O(n²+u log u) time for u unique outputs and deterministic output sorting; auxiliary O(n+u). Do not omit that final sort. Worst hash behavior can increase lookup costs, so these expected bounds need suitable keys/distribution. Counts use long; the number of index pairs fits long for int-indexed arrays. The algorithms do not enumerate all index triples, whose output could be cubic.

## I — Recognition

A target relation x+y=t suggests complement lookup. Counting pairs needs prior multiplicities. Unique value combinations need canonicalization, whereas preserving all index combinations is a different output problem.

## J — Mistakes

Query before insertion, range-check a long complement before narrowing, distinguish one index from a frequency, and avoid deduplicating index-pair counts when duplicates should contribute separately. Sorting only the final list does not remove duplicate triplets; canonicalize each triple's contents first.

## K — Practice

[1. Two Sum](https://leetcode.com/problems/two-sum/) (reported Easy), [15. 3Sum](https://leetcode.com/problems/3sum/) (Medium), [454. 4Sum II](https://leetcode.com/problems/4sum-ii/) (Medium). Official metadata/access unverified. Must Do1/15, Recommended454;20/40/35 minutes; Not Started. Four-sum across separate arrays uses pair-sum frequencies, not the same distinct-position contract as one-array triplets.

## L — Worked task

For local15 summary[-1,0,1,2,-1,-4], return the two triples from F exactly once. Repeated−1 occurs at separate positions, so(−1,−1,2) is valid. A set of input values alone would lose required multiplicity. The fixed-index/seen-prefix construction preserves positional validity before canonicalizing output values.

## M — Exercises

1. Count all target index pairs and contrast[3,3,3] with unique value-pair output.
2. Return canonical unique triplets without mutating the input; compare with cubic enumeration on small arrays.

[Answers](../SOLUTIONS.md).

## N — Interview checks

**Why first index?** Deterministic earlier complement and no accidental overwrite. **Why query before insert?** Enforces distinct positions. **Why canonical triples?** Different discovery orders represent the same value combination. **Can a set count multiplicities?** No.

## O — Revision

State output semantics, trace duplicates and promote arithmetic before adding/subtracting. The hash-table complexity model is in [tables](../01-tables-chaining/README.md); Java map semantics are supported by [pinned references](../../research/source-checks.json), retrieved2026-12-09.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [1. Two Sum](https://leetcode.com/problems/two-sum/) | Easy | Array, Hash Table | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#1) | Not Started |
| [15. 3Sum](https://leetcode.com/problems/3sum/) | Medium | Array, Two Pointers, Sorting | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#15) | Not Started |
| [454. 4Sum II](https://leetcode.com/problems/4sum-ii/) | Medium | Array, Hash Table | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#454) | Not Started |

[Previous lesson](../03-java-keys-order/README.md) · [Next lesson](../05-prefix-relations/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
