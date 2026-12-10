# Prefix/suffix sums, XOR, frequencies and equilibrium

## A — Purpose and contract

Prefix information summarizes everything before a boundary. Use P[0]=0 and P[i+1]=P[i]+a[i], so half-open range[left,right) has sum P[right]−P[left]. Suffix S[i] sums[i,n), with S[n]=0. Running output at element i is P[i+1]. Inputs are non-null int arrays; sums use long and inputs are unchanged. XOR uses int bit patterns. Frequency indexes here restrict text to lowercase a..z.

## B — Invariant and correctness

Inductively P[i] is the exact sum of the first i values; adding a[i] proves the next entry. Subtracting cancels the shared prefix. Suffix construction is the same induction from the right. XOR is associative and x XOR x=0, so XOR prefixes cancel by XOR rather than subtraction. A frequency prefix stores counts for each symbol, and subtraction gives range multiplicity. Equilibrium at i means left sum equals total−left−a[i]; test before adding the current value to left. All returned equilibrium indices satisfy that equation, and every index is tested.

## C — Model

```text
values      [3,-2,4]
prefix     0,3,1,5       range[1,3)=5-3=2
suffix     5,2,4,0
running      3,1,5
```

## D — Steps

Build one boundary per prefix/suffix. For queries validate0≤left≤right≤n. For XOR use p[right]^p[left]. For26-letter frequencies copy the prior26 counters then increment current; queries subtract one column. For equilibrium compute total once and scan left sums, collecting every matching index.

## E — Complete Java

[PrefixPatterns.java](../examples/PrefixPatterns.java): prefix/rangeSum. [PrefixExtensions.java](../examples/PrefixExtensions.java): suffix, runningSums, prefixXor/rangeXor, LowercaseCounts, equilibriumIndices. [PrefixRangeChecks.java](../tests/PrefixRangeChecks.java) directly rescans every short range and tests counts, XOR and equilibrium without the optimized state. Compile all chapter examples/tests with Java17 as shown at chapter home.

## F — Normal and boundary dry runs

Sum normal[3,−2,4] gives P=[0,3,1,5], S=[5,2,4,0], running=[3,1,5], range[1,3)=2. Boundary empty gives P/S=[0], running[] and range[0,0)=0; signed inputs do not invalidate cancellation.

XOR normal[5,1,5] gives prefixes[0,5,4,1], range[1,3)=1^5=4. Tricky[-1,-1] gives[0,-1,0], whole XOR0; negative ints are ordinary bit patterns. Empty range XOR0.

Frequency normal ababa, query a in[1,5): prefix a counts[0,1,1,2,2,3], difference3−1=2. Boundary empty range returns0, and uppercase/non-a..z rejects instead of silently indexing the wrong alphabet.

Equilibrium normal[1,7,3,6,5,6]: total28; left before index3 is11 and right28−11−6=11, so3 qualifies. Tricky[0,0,0] has all indices0,1,2 qualifying; empty has none. A singleton qualifies because both sides are empty.

## G — Approaches

Direct range scans need O(length) per query and are simpler for one query. Prefixes spend O(n) once for O(1) sum/XOR queries. Repeated equilibrium rescans cost O(n²); running left/total gives O(n). Frequency indexes trade O(26n) storage for repeated count queries. Dynamic updates need a different structure such as a Fenwick/segment tree; this index is static.

## H — Complexity

Sum/suffix/running/XOR preprocessing Θ(n) time/O(n) output; queries O(1) word operations. Frequency Θ(26n) time/space, query O(1). Equilibrium Θ(n) time/O(1) workspace plus returned indices. Int-indexed int-array sums fit long. Constructors check n+1 length arithmetic; huge allocations may still fail. A supplied prefix query array must actually belong to the intended source.

## I — Recognition

Many static contiguous queries suggest prefix cancellation. XOR parity and per-symbol counts use different cancellation operations. Equilibrium asks for equal excluded-center side sums, not equal prefix and suffix including the same element.

## J — Common mistakes

Do not mix inclusive endpoints with half-open boundaries, omit initial0, use int cumulative sums, XOR by subtraction, or include the pivot in either side. A26-letter counter does not provide arbitrary Unicode support. Return every pivot only when that is the chosen contract.

## K — Practice

[303. Range Sum Query - Immutable](https://leetcode.com/problems/range-sum-query-immutable/) (reported Easy), [724. Find Pivot Index](https://leetcode.com/problems/find-pivot-index/) (Easy), [1480. Running Sum of 1d Array](https://leetcode.com/problems/running-sum-of-1d-array/) (Easy), [1310. XOR Queries of a Subarray](https://leetcode.com/problems/xor-queries-of-a-subarray/) (Medium). Official metadata/access unverified; Must Do303/724, Recommended1480/1310;20–30 minutes each; Not Started.

## L — Worked task

Local303 summary[-2,0,3,-5,2,-1], inclusive query0..2 converts to[0,3) and gives1. Local724 asks first pivot, so take the first of all equilibriumIndices or−1 if empty. This explicit adapter policy differs from losing later valid pivots in the general method.

## M — Exercises

1. Build every index and compare all short half-open queries with direct scans, including empty/extreme inputs.
2. Return all equilibrium indices and explain the first-pivot judge conversion. Keep lowercase-frequency validation explicit. [Answers](../SOLUTIONS.md).

## N — Interview checks

Why initial0? It represents the empty prefix and simplifies ranges starting at0. Why XOR inverse? Each shared value cancels with itself. Why long? Summing many ints exceeds int. When unsuitable? Frequent mutations invalidate static prefixes.

## O — Revision and references

Derive each cancellation law and draw boundaries0..n. Code/proofs are original. Related [Java references](../../research/source-checks.json), retrieved2026-12-09, and [range chapter status](../README.md) explain source/verification limits.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [724. Find Pivot Index](https://leetcode.com/problems/find-pivot-index/) | Easy | Array, Prefix Sum | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#724) | Not Started |
| [303. Range Sum Query - Immutable](https://leetcode.com/problems/range-sum-query-immutable/) | Easy | Design, Array, Prefix Sum | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#303) | Not Started |
| [1310. XOR Queries of a Subarray](https://leetcode.com/problems/xor-queries-of-a-subarray/) | Medium | Bit Manipulation, Array, Prefix Sum | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#1310) | Not Started |
| [1480. Running Sum of 1d Array](https://leetcode.com/problems/running-sum-of-1d-array/) | Easy | Array, Prefix Sum | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#1480) | Not Started |

[Previous lesson](../../05-sliding-window/06-failure-signed/README.md) · [Next lesson](../02-prefix-products/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
