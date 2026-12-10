# Inclusion–exclusion and constructive pigeonholes

## A — Purpose and contract

divisibleByAny counts positive1..limitdivisible by any supplied positive divisor, deduplicating events and capping distinct relevant events at20. sameRemainder returns two original indices with equal canonical residues modpositive m,orabsence. It is guaranteed to find a collision when inputcount>m,not a promise that≤mhas none.

## B — State and correctness

For a union of events, alternating sums of intersections count an element inractiveevents sum_{j=1..r}(−1)^(j+1)C(r,j)=1times. Divisibility intersection usesLCM; if that exceeds limit, contribution0. Bound multiplication by division before computingLCM.

Pigeonhole: placing>mitems into mresidueclasses forces a repeated class. Equal residues imply their mathematical difference is divisible bym. Keeping the first index per residue constructs the witness; floor-mod canonicalizes negative values.

## C — State diagram

```text
1..10divisible by2or3:5+3−1=7
8,1,5 mod3→2,1,2;indices0/2collide
```

## D — Algorithm steps

Enumerate nonempty event masks, compute guardedLCM, add/subtract exact intersection counts. Use BigInteger accumulator since alternating partial sums can exceed the final long-sized answer. For collision stream values into a residue→firstIndex map and return the first repeated class.

## E — Executable Java

[CombinatorialMath.java](../examples/CombinatorialMath.java), exact BigInteger counts and reduced probabilities; generated without execution checks.

## F — Normal and boundary dry runs

Normal2/3events through10give7; no events/limit0give0,divisor1covers all. Duplicate2events are deduplicated. A partialLCMabovebound contributes0without overflow. Pigeonhole normal8/1/5mod3returns0/2; boundary onevalue givesabsence,mod1with twovalues guaranteescollision,negative−1and2share residue2mod3.

## G — Approaches

Brute mark every integer in a small numeric range as baseline. Inclusion-exclusion trades numeric range for2^events. Pigeonhole is an existence theorem; an explicit map adds the constructive indices and detects collisions even before a guarantee threshold.

## H — Complexity

Inclusion-exclusionO(m2^m)gcd/LCMwork plus exact additions,O(m)input-derived events; result bit cost follows limit/partial sums. Collision expectedO(n)hash work/O(min(n,m))entries until a repeat. Returning indices avoids overflowing a rawlongdifference of extreme inputs.

## I — Recognition

Few overlapping conditions with countable intersections suggest inclusion-exclusion. More objects than categories guarantees a collision; identify the correct categories instead of applying the slogan without a mapping.

## J — Mistakes and failures

Do not add overlapping event counts without subtraction, use products instead ofLCM, overflow an LCMbeforecheckingbound, group negative remainders inconsistently, or claim pigeonhole identifies which pair without a construction.

## K — Practice

Original counting/remainder exercises; no unrelated LeetCode ID is forced. All learner items Not Started; new code/manual derivations are unexecuted.

## L — Worked reasoning

10hasfivedivisiblesby2,threeby3andonebyboth6,so subtract the double count once. For residues2/1/2,8−5=3is divisible by3; if values were extreme longs, the congruence proof remains valid even when primitive subtraction would wrap.

## M — Exercises

6. Derive the alternating identity and constructive collision. [Answers](../SOLUTIONS.md#6-counting-principles).

## N — Interview checks

Why useLCMfor intersections? Divisibility by both is exactly divisibility byLCM. Does n=mguarantee no collision? No; it merely removes the universal guarantee.

## O — Revision and references

Original explanations/manual derivations and generated Java17. Pinned CP primality/CRT/binary-exponentiation articles were retrieved/read on2026-12-10; [actual receipts](../../research/source-checks.json) distinguish this research from code testing. All further compilation/execution/testing was waived. [Validation policy](../../VALIDATION_REPORT.md); learner statuses Not Started and official metadata/access unverified.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [48. Rotate Image](https://leetcode.com/problems/rotate-image/) | Medium | Array, Math, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#48) | Not Started |
| [189. Rotate Array](https://leetcode.com/problems/rotate-array/) | Medium | Array, Math, Two Pointers | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#189) | Not Started |
| [202. Happy Number](https://leetcode.com/problems/happy-number/) | Easy | Hash Table, Math, Two Pointers, Floyd Cycle Detection | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#202) | Not Started |

[Previous lesson](../05-exact-combinatorics/README.md) · [Next lesson](../07-matrix-fast-fibonacci/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
