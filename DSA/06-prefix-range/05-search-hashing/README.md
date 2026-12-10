# Prefix relations with binary search and hashing

## A — Purpose and contract

Prefix summaries become algorithmic keys. For nonnegative arrays, prefix sums are nondecreasing and can be binary-searched for a shortest threshold completion. For arbitrary signed arrays, prefix differences still count exact-target ranges through a frequency map, even though sortedness may fail. Both accept non-null int arrays and long targets.

## B — Invariant and correctness

For each start, a range sum≥target means P[end]≥P[start]+target. On nonnegative input P is nondecreasing, so lower_bound over ends start+1..n finds the earliest qualifying end, hence shortest for that start; take the best. If positive target addition overflows, no stored long prefix can reach the mathematical threshold. Hash counting uses prior P[start]=currentPrefix−target: every matching prior occurrence gives one nonempty range. Query before inserting current prefix and seed0→1. Checked unrepresentable subtraction contributes no match.

## C — Model

```text
nonnegative: P sorted -> first end with P[end]>=P[start]+target
signed exact: earlier prefix frequencies -> look up current-target
sorting original prefix order would lose range endpoint relationships
```

## D — Steps

Validate nonnegativity for search; target≤0 permits empty0; build P and binary-search each strict suffix using overflow-safe midpoint and checked wanted threshold. For counting retain order, seed the virtual prefix, scan long sums, query prior frequencies then increment. Maps store long counts for repeated prefixes.

## E — Complete Java

[PrefixExtensions.java](../examples/PrefixExtensions.java): minimumLengthByPrefixSearch. [PrefixPatterns.java](../examples/PrefixPatterns.java): checked countSubarrays. [PrefixRangeChecks.java](../tests/PrefixRangeChecks.java) independently enumerates all ranges. [Hashing's dedicated prefix lesson](../../03-hashing/05-prefix-relations/README.md) provides further proof/traces/exercises for count versus earliest-index maps.

## F — Normal and boundary dry runs

Search normal[2,3,1,2,4,3],target7, P=[0,2,5,6,8,12,15]. Start0 wants7, first end4→length4; start1 wants9, end5→4; start2 wants12,end5→3; start3 wants13,end6→3; start4 wants15,end6→2; start5 wants19,none. Return2. Tricky[0,0,5],target5: starts0/1/2 find end3 with lengths3/2/1; duplicate prefixes require lower_bound, not any equal position. Negative input rejects; impossible Long.MAX_VALUE target returns0.

Hash count normal[1,−1,1],target1: seed0:1; prefixes1,0,1 contribute1,0,2→3. Tricky[0,0,0],target0 adds prior frequencies1,2,3→6, excluding empty current matches. Empty input0; signed inputs preserve the algebra without requiring sorted prefixes.

## G — Approaches

Brute range sums O(n²). Prefix+binary search O(n log n), while the [nonnegative window](../../05-sliding-window/01-fixed-variable/README.md) gives O(n) for the same threshold task. Signed exact counts use expected O(n) hashing. Signed shortest≥ uses [prefix deque](../../05-sliding-window/06-failure-signed/README.md), a different objective/invariant.

## H — Complexity

Search O(n log n) time/O(n) prefixes; counting expected O(n) time/O(n) map entries under hash assumptions. Counts use long and can be quadratic in n. Search nonpositive targets return empty0 by contract; exact-target counts always require nonempty ranges. Do not label binary search applicable without proving prefix monotonicity.

## I — Recognition

Repeated threshold queries over a monotone cumulative measure suggest lower bounds. Exact algebraic range equalities suggest prefix-frequency lookup. Longest length uses earliest-index values rather than frequencies; ask what the output needs.

## J — Common mistakes

Do not binary-search signed nonmonotone prefixes, omit the virtual0, insert current before querying, use an int count, ignore wanted-threshold overflow, or return an arbitrary equal prefix instead of the first end. Different objectives need different map/deque payloads.

## K — Practice

[209. Minimum Size Subarray Sum](https://leetcode.com/problems/minimum-size-subarray-sum/) (reported Medium), [560. Subarray Sum Equals K](https://leetcode.com/problems/subarray-sum-equals-k/) (Medium), [525. Contiguous Array](https://leetcode.com/problems/contiguous-array/) (Medium). Official metadata/access unverified. Must Do209/560, Recommended525;30 minutes each; Not Started. Existing canonical adapters implement equivalent window/hash approaches without duplicating class names in this chapter.

## L — Worked task

Local560 summary[1,1,1],target2: P=[0,1,2,3]; current2 finds earlier0 and current3 finds earlier1, total2. For209 the nonnegative binary-search trace above returns2 like the faster window; the slower alternative exposes the cumulative monotonicity proof and general lower-bound pattern.

## M — Exercises

1. Compare prefix-search minimum with all ranges over nonnegative arrays including zero prefixes and extreme targets.
2. Count signed exact ranges with prior frequencies and compare brute enumeration; explain why these two prefix uses need different assumptions. [Answers](../SOLUTIONS.md).

## N — Interview checks

Why lower_bound? Earliest qualifying end minimizes length. Why no sorted requirement for hashing? It uses equality only. Why prior frequencies? Each repeated prefix is a different start. Why checked target arithmetic? A long target can exceed safely representable wanted values.

## O — Revision and references

Choose monotonicity versus equality from the task, then state empty policy and arithmetic model. [HashMap/key references](../../research/source-checks.json), retrieved2026-12-09, plus original prefix proofs/code.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [238. Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) | Medium | Array, Prefix Sum | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#238) | Not Started |
| [724. Find Pivot Index](https://leetcode.com/problems/find-pivot-index/) | Easy | Array, Prefix Sum | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#724) | Not Started |
| [303. Range Sum Query - Immutable](https://leetcode.com/problems/range-sum-query-immutable/) | Easy | Design, Array, Prefix Sum | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#303) | Not Started |

[Previous lesson](../04-two-dimensional-prefix/README.md) · [Next lesson](../06-sweep-line/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
