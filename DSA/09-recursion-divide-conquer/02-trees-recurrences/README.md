# Recursion trees, multiple calls, recurrences and live stack depth

## A — Purpose and contract

A recursion tree counts all calls/work; a call stack holds only the currently active path and pending continuations. Multiple child calls can create many total nodes without all existing simultaneously. Use actual subproblem sizes and local work to derive time, then separately analyze deepest active path. The concrete sources cover linear sums/factorial, balanced divide sums, subsets and shared binary/merge/quick methods.

## B — Invariant and correctness

Linear T(n)=T(n−1)+O(1) expands to n+1 calls and O(n) depth. Balanced sum T(n)=T(floor n/2)+T(ceil n/2)+O(1), with n leaves/n−1 internal nodes for n≥1, gives O(n) calls and O(log n) depth. Binary search follows only one half, O(log n) calls/depth. Subset generation has two n−1 children, 2^(n+1)−1 call nodes, but O(n) path depth; leaf copying costs O(n) each. Merge sort adds linear merge work at O(log n) levels. Quicksort time depends on partition sizes; our shared smaller-side recursion/tail loops bound actual stack independently of logical partition-tree imbalance.

## C — Model

```text
sum[3,-2,4] range[0,3)
        /              [0,1):3           [1,3)
                   /                  [1,2):-2 [2,3):4
5 call nodes, max3 active frames, total sum5
```

## D — Steps

Draw child ranges, label local cost, count work per level or solve an appropriate recurrence, then bound stack height. Include leaf/output copying and arbitrary-precision operations separately. Master-style balanced formulas need their assumptions; they do not automatically apply to T(n−1)+T(0) or unequal/data-dependent recursion.

## E — Complete Java

[RecursionLab.java](../examples/RecursionLab.java): linear and divideSum,subsets/subsequences. Canonical [recursive binary](../../07-searching/examples/SearchExtensions.java), [merge](../../08-sorting/examples/SortingAlgorithms.java), [partition sorts](../../08-sorting/examples/PartitionSorts.java). [RecursionChecks.java](../tests/RecursionChecks.java) validates outputs independently; operation/space derivations are mathematical, not benchmark claims.

## F — Normal and boundary dry runs

Balanced normal[3,−2,4] has root[0,3), leaves3,−2,4 and one right combine−2+4=2, then3+2=5;5 calls,depth3. Tricky empty sum has one base call0 rather than using the n≥1 formula2n−1; singleton one leaf/depth1.

Branching normal two input positions has1 root,2 next calls,4 leaves=7; output4 subsequences. Tricky empty has1 call/1 empty output. Increasing input length by1 roughly doubles leaves, although active stack increases only1. Adding O(n) leaf copies changes total output work from O(2^n) node visits to O(n2^n) explicit output.

## G — Approaches

A call-count guess from “two recursive calls” alone is insufficient: balanced halves total O(n) nodes for sum, n−1 branches exponential for subsets. Reusing overlapping subproblems with memoization changes the call graph from a tree to a DAG, covered in DP. Loop/explicit-stack conversion changes control representation, not necessarily total useful work or output size.

## H — Complexity

Word-model linear chains O(n) time/depth; balanced sum O(n) time/O(log n) frames; binary O(log n); merge worst O(n log n) plus O(n) buffer; subset explicit output O(n2^n) time/space plus O(n) path. Random/balanced quick expected O(n log n), worst O(n²), while canonical smaller-side stacked recursion O(log n). BigInteger factorial requires bit-dependent multiplication costs beyond a simple unit recurrence.

## I — Recognition

Draw the actual child sizes and any shared subproblems. “Divide and conquer” does not itself imply n log n, “two calls” does not itself imply exponential, and “recursive” does not itself imply O(n) stack. Output enumeration gives an unavoidable lower bound.

## J — Common mistakes

Do not sum all tree nodes as live stack space, ignore merge/leaf-copy work, use Master theorem outside its form, or equate source recursion depth with a textbook algorithm when tail loops change the stack. Memoized algorithms need unique-state/transition analysis.

## K — Practice

[78. Subsets](https://leetcode.com/problems/subsets/) (reported Medium), [704. Binary Search](https://leetcode.com/problems/binary-search/) (Easy), [912. Sort an Array](https://leetcode.com/problems/sort-an-array/) (Medium). Official metadata/access unverified. Recommended recurrence comparison;20–40 minutes; Not Started. Their different child sizes/output costs explain different bounds.

## L — Worked task

Compare summing8 elements by balanced recursion with enumerating subsets of8. Sum has15 calls and depth4; subsets have511 calls and256 outputs, depth9 including leaf. Both make two children at many nodes, yet their subproblem-size measures differ. Counting explicit subset members additionally costs Θ(8*256) order, not merely511 empty calls.

## M — Exercises

1. Derive linear/balanced/binary/merge/subset recurrences from the linked code and handle empty bases separately.
2. Distinguish logical quicksort partition tree from smaller-side live recursion and compute retained output costs. [Answers](../SOLUTIONS.md).

## N — Interview checks

Why tree versus stack? Total work versus simultaneous state. Why merge n log n but balanced sum n? Linear local merge versus constant local combine. Why subset exponential? Each branch reduces length by1 rather than half. When memoize? Repeated equivalent subproblems with reusable answers.

## O — Revision and references

Annotate measure/local cost/branch count/output and solve time/space separately. Princeton Merge/Quick and CP binary references retrieved2026-12-09; [receipts](../../research/source-checks.json). Derivations original.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [344. Reverse String](https://leetcode.com/problems/reverse-string/) | Easy | Two Pointers, String | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#344) | Not Started |

[Previous lesson](../01-functions-frames/README.md) · [Next lesson](../03-arrays-strings/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
