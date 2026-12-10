# Distinct windows, at-most counting and exactly-K subtraction

## A — Count endings instead of listing ranges

For a window with at most K distinct values, removing left elements cannot increase distinctness. After expanding right, shrink until valid. The leftmost valid start gives the longest valid ending here. It also gives a count: every start from left through right is valid, so add right−left+1 without enumerating those subarrays.

Array routines accept arbitrary int values, count nonempty subarrays and return long. At-most negative bounds return0; exactly nonpositive K returns0 because no nonempty range has zero distinct values. The string-longest routine uses UTF-16 units and rejects negative K; contracts intentionally differ and are explicit.

## B — Invariants and proof

A frequency map contains exactly the current window's positive counts. Remove keys reaching0 so map size equals distinctness. Once size≤K, every suffix of the window also has at most K distinct values. Earlier removed starts were invalid when removed and cannot become valid by adding more right elements, so the counted starts are exactly all qualifying subarrays ending here.

Let A(K) count ranges with distinct≤K. The set for K−1 is a subset of the set for K, and their difference is exactly distinct=K, hence exact(K)=A(K)−A(K−1). This identity applies to counts with the same nonempty domain, not by subtracting two longest lengths.

## C — Model

```text
values [1,2,1], K2
right0: valid starts [0]      +1
right1: valid starts [0,1]    +2
right2: valid starts [0,1,2]  +3
atMost2=6; atMost1=3; exactly2=3
```

## D — Steps

For arrays increment incoming, shrink while map.size()>bound, delete zero-count keys, add window length to answer. Call twice for exactly K. For longest text use a65,536-entry unit counter and separate distinct count, shrinking while invalid and maximizing length after validity is restored.

## E — Java

[WindowApplications.java](../examples/WindowApplications.java): countAtMostDistinct/countExactlyDistinct. [WindowPatterns.java](../examples/WindowPatterns.java): longestAtMostKDistinct. [WindowChecks.java](../tests/WindowChecks.java) independently enumerates all ranges and uses fresh sets for K−1..5, plus raw-unit text windows. The algorithms leave inputs unchanged.

## F — Two dry runs per pattern

At-most normal[1,2,1],K2 adds1,2,3→6. Exactly2 subtracts atMost1: windows ending0 add1; at1 remove1, add1; at2 remove2, add1→3; answer6−3=3. Tricky[1,1],K1: atMost1 adds1+2=3, atMost0 shrinks every nonempty window away and adds0, so exact1=3. K0/negative exact is0; empty contributes no ranges.

Longest normal eceba,K2: e→length1,ec→2,ece→3. Adding b makes3 distinct; removing first e leaves one e so still invalid, then remove c, leaving eb length2. Adding a shrinks away e to ba length2. Return3. Tricky abc,K0 adds each unit then removes it immediately, best0. A repeated-surrogate unit is treated as a unit, not automatically as one Unicode point; use a different extraction/index model if required.

## G — Approaches

Enumerating all ranges with incremental sets O(n²) can serve as a reference. Hash-map sliding count expected O(n) stores sparse arbitrary ints. Coordinate compression plus array counters needs preprocessing but makes subsequent counter access deterministic; fixed text arrays use O(σ) initialization. Exactly K can also maintain two left boundaries simultaneously, but the two-pass difference is simpler to prove.

## H — Complexity

Array at-most/exact expected O(n) time/O(d) live map space under hashing assumptions, d≤min(n,K+1) around transient invalid states. Two passes remain linear. Longest text O(n+σ) time/O(σ) storage, σ65,536. Counts≤n(n+1)/2 fit long for int-indexed arrays. Endpoint amortization does not remove hash-table expected-cost assumptions.

## I — Recognition

“Exactly K” combined with a monotone “at most K” counting predicate suggests nested-set subtraction. Longest/shortest optimization is not subtraction. “At least K” can sometimes use total−atMost(K−1), again only with a consistent counting domain.

## J — Mistakes

Do not keep zero-count keys, subtract longest lengths, count only one window per right, store total count in int, or use a set when deletions require multiplicity. A reused int[] content key is unrelated to this simple value→frequency map.

## K — Practice

[992. Subarrays with K Different Integers](https://leetcode.com/problems/subarrays-with-k-different-integers/) (reported Hard), [904. Fruit Into Baskets](https://leetcode.com/problems/fruit-into-baskets/) (Medium), [3. Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) (Medium). Metadata/access unverified. Must Do992/904, Recommended3;45/30/30 minutes; Not Started.3 requires all frequencies≤1, a different condition from distinct≤K.

## L — Worked task

Local992 summary[1,2,1,2,3],K2: atMost2 adds1+2+3+4+2=12; atMost1 adds1 five times=5; exactly2=7. Local904 is longest atMost2 over integer fruit types; it asks length, not count, so maximize window length rather than add it.

## M — Exercises

1. Count at-most/exact ranges and compare with full enumeration across negative/zero/large keys and K0/1/2.
2. Implement longest distinct-bounded text and explain every counter transition in eceba; distinguish the array and text negative-bound policies.

[Answers](../SOLUTIONS.md).

## N — Interview checks

**Why add length?** Every suffix ending at right is valid. **Why subtraction?** Nested sets differ exactly at K. **Why long?** Quadratically many ranges. **Can negative values break distinct windows?** No, they are just map keys; numeric-sum monotonicity is irrelevant here.

## O — Revision

Derive suffix counting and nested-set subtraction before coding. Shared [HashMap semantics](../../03-hashing/03-java-keys-order/README.md) and [pinned sources](../../research/source-checks.json) support implementation assumptions; correctness reasoning is original.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [904. Fruit Into Baskets](https://leetcode.com/problems/fruit-into-baskets/) | Medium | Array, Hash Table, Sliding Window | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#904) | Not Started |
| [992. Subarrays with K Different Integers](https://leetcode.com/problems/subarrays-with-k-different-integers/) | Hard | Array, Hash Table, Counting, Sliding Window | Advanced | 65 min | [Three prompts](../../PRACTICE_HINTS.md#992) | Not Started |
| [239. Sliding Window Maximum](https://leetcode.com/problems/sliding-window-maximum/) | Hard | Queue, Array, Sliding Window, Monotonic Queue, Heap (Priority Queue), Range Query | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#239) | Not Started |

[Previous lesson](../01-fixed-variable/README.md) · [Next lesson](../03-frequency-windows/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
