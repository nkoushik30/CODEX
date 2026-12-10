# Maximum XOR through prefix sets and binary tries

## A — Purpose and contract

Find the maximum unsigned XOR over distinct input indices; fewer than2values givesabsence in the generic API. maximumXorByPrefixes stores masked prefixes in hash sets. The [binary trie](../../20-tries/05-binary-xor-ranges/README.md) is an alternative supporting incremental/range/count queries. Results use long so bit31is not mistaken for a negative objective.

## B — State and correctness

Scan candidate answer bits most-significant first. With current mask, a candidate prefix XOR c exists iff some stored prefix p has counterpart p^c in the set, since p^q=c iff q=p^c. If setting this bit is possible, keep it: one1at the highest undecided bit dominates all lower bits. Otherwise leave0. Repeating tobit0preserves existence of a pair attaining the chosen prefix. A positive trial bit prevents the counterpart being the same prefix; a final0answer is valid when at least2equal-valued indices exist.

## C — State diagram

```text
[3,10,5,25,2,8]:5xor25=11100=28
choose high answer bits only when a prefix-pair certificate exists
full unsigned(0xor-1)=4294967295
```

## D — Algorithm steps

For bits31..0extend mask, rebuild prefix set, trial answer with this bit set, search the XOR counterpart, retain feasible trial. Convert the final intbit pattern with Integer.toUnsignedLong. Reject no legitimate signed input; unsigned ordering is deliberate.

## E — Executable Java

[BitAlgorithms.java](../examples/BitAlgorithms.java), standalone with a main. Newly generated without compilation or execution under the user instruction.

## F — Normal and boundary dry runs

Normal valuesabove give28. Boundary duplicate[7,7]gives0, singletonabsence and[0,−1]gives4294967295. A signed intcomparison would incorrectly prefer a smaller positive XOR over the all-ones word. The nonnegative421practice wrapper instead maps singleton to0.

## G — Approaches

Brute allpairs O(n²); prefix hashes expectedO(32n)time/O(n)space but rebuild sets at each bit. Fixed binary tries useO(32n)nodes and support per-value querying/deletion. Persistent tries answer subarray versions; neither method is a numeric sort-neighbor theorem.

## H — Complexity

ExpectedO(32n)hash operations/O(n)peak prefixes, plus32set allocations. Word operations are fixed-cost; adversarial hash/allocation behavior is not a benchmarked guarantee. Value-only answer, no pair witness is reconstructed.

## I — Recognition

XOR maximization is a lexicographic bit objective, not ordinary signed numeric difference. Think prefix feasibility at the most significant unresolved bit, then choose a data structure matching update/range needs.

## J — Mistakes and failures

Do not compare answer as signedint, assume closest numeric neighbors maximize XOR, claimO(1)memory because the mask is one word, or forget the distinct-index boundary when all values equal.

## K — Practice

LC421 Maximum XOR of Two Numbers(Medium),40minutes; official metadata/access unverified. Local signed-word/range tasks extend beyond its nonnegative practice domain.

## L — Worked reasoning

If candidate prefixc=11100and p=00101(5), counterpart p^c=11001(25)exists. This is a concrete pair certificate. Future lower-bit decisions refine that certificate; they do not need to keep the same pair at intermediate widths.

## M — Exercises

6. Prove the counterpart equation and unsigned dominance, compare trie/range choices. [Answers](../SOLUTIONS.md#6-max-xor).

## N — Interview checks

Does a prefix certificate identify a unique pair? No. Why need at least2indices for0? A set collapses equal prefixes but the input may contain duplicate occurrences.

## O — Revision and references

Original explanations, complete generated Java17 and manually derived traces. Further testing/execution was waived on2026-12-10. [Validation policy](../../VALIDATION_REPORT.md) distinguishes prior results from new code. No official metadata/access or online acceptance is claimed; all learner practice statuses remain Not Started.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [421. Maximum XOR of Two Numbers in an Array](https://leetcode.com/problems/maximum-xor-of-two-numbers-in-an-array/) | Medium | Bit Manipulation, Trie, Array, Hash Table | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#421) | Not Started |
| [338. Counting Bits](https://leetcode.com/problems/counting-bits/) | Easy | Bit Manipulation, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#338) | Not Started |
| [136. Single Number](https://leetcode.com/problems/single-number/) | Easy | Bit Manipulation, Array | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#136) | Not Started |

[Previous lesson](../05-bitwise-arithmetic/README.md) · [Next lesson](../07-gray-code/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
