# Bitmask representation, subsets, submasks and state DP

## A — Purpose and contract

A bit at position i represents membership of indexed item i. subsets enumerates positional selections for n≤20 with an output budget; equal values at different indices can yield equal lists. submasks enumerates all sub-word patterns contained in a given32-bit mask, including0, with an upfront result budget. Immutable outputs preserve source arrays. Bitmask DP additionally stores an objective value per mask/boundary state.

## B — State and correctness

Each subset has a unique membership mask, so scanning0..2^n−1is complete/duplicate-free by index identity. For nonzero submask s, (s−1)&mask clears its lowest chosen1and fills lower allowed positions, producing the next smaller contained pattern; stop explicitly after0to avoid wrapping back to mask. There are2^popcount(mask)patterns.

Held–Karp uses(mask,last): equal visited sets with different endpoints have different outgoing/closing costs, so mask alone is insufficient. Adding an unused bit increases subset size and gives an acyclic dependency order.

## C — State diagram

```text
values[a,b]: masks00[],01[a],10[b],11[a,b]
mask101: submasks101,100,001,000
DP001,last0→011,last1→111,last2→close2→0
```

## D — Algorithm steps

Validate width/result budget before shifting/allocating. subsets tests each membership bit; submasks checks total count with a long1shift, then breaks atzero. For DP use the [complete mask/last recurrence](../../19-dynamic-programming/33-bitmask-tsp/README.md) and shared exact Java implementation.

## E — Executable Java

[BitAlgorithms.java](../examples/BitAlgorithms.java), standalone with a main. Newly generated without compilation or execution under the user instruction. plus [GraphOptimization.java](../../18-graphs/examples/GraphOptimization.java). No additional execution is performed.

## F — Normal and boundary dry runs

Subsets normal[1,2] produces[],[1],[2],[1,2]; empty yields one empty subset. Submasks normal101produces5,4,1,0; mask0produces[0]. Boundary maskMIN has two patternsMIN/0;32set bits need2^32outputs and exceed an int-sized budget. In DP, a missing closing edge permits a path but rejects a TSPcycle; empty shared tour has0cost.

## G — Approaches

Backtracking generates the same positional subsets with a path buffer; masks simplify iteration at small n. Enumerating every mask’s submasks totals3^n, not4^n: each item is outside mask, inside mask only, or in submask. DP merges equal states rather than enumerate all histories.

## H — Complexity

Subset materialization O(n2^n)time/output, submasks O(2^k)time/output for k set bits. A mask fits one word but the state/output count is exponential. Held–KarpO(n²2^n)time/O(n2^n)state. No recursion in enumeration; sharedTSPis iterative.

## I — Recognition

Small fixed item sets, used/unvisited objects and compact boundary state suggest masks. Confirm n fits both representation and exponential resources. A Java shift count silently wrapping is not an overflow signal.

## J — Mistakes and failures

Do not confuse values with index identity, omit zero submask, continue the recurrence afterzero, use1<<32for2^32, or assume one-word representation makes every subset algorithm fast.

## K — Practice

Local subset/submask tasks, shared78and exactTSPinstruction. Practice metadata/access unverified. Gray ordering is a distinct enumeration order in lesson07.

## L — Worked reasoning

For mask101, subtracting1from101gives100andANDkeeps100; next011AND101=001; next000. The holes in mask are removed after each subtraction, so no disallowed bit appears.

## M — Exercises

4. Trace enumeration, derive3^n total and explain mask/last state. [Answers](../SOLUTIONS.md#4-masks).

## N — Interview checks

Why long for subset count?2^32does not fit signed int. Is a negative mask invalid? Not as a32-bit word; its selected positions may include bit31.

## O — Revision and references

Original explanations, complete generated Java17 and manually derived traces. Further testing/execution was waived on2026-12-10. [Validation policy](../../VALIDATION_REPORT.md) distinguishes prior results from new code. No official metadata/access or online acceptance is claimed; all learner practice statuses remain Not Started.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [338. Counting Bits](https://leetcode.com/problems/counting-bits/) | Easy | Bit Manipulation, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#338) | Not Started |
| [136. Single Number](https://leetcode.com/problems/single-number/) | Easy | Bit Manipulation, Array | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#136) | Not Started |
| [137. Single Number II](https://leetcode.com/problems/single-number-ii/) | Medium | Bit Manipulation, Array | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#137) | Not Started |

[Previous lesson](../03-xor-occurrences/README.md) · [Next lesson](../05-bitwise-arithmetic/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
