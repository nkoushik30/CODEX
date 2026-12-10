# Permutations, combinations, Pascal and Catalan counts

## A — Purpose and contract

factorial/permutations/choose return exact BigInteger. n≥0; koutside0..ngives0for indexed selection counts. Empty products/choose0are1. pascal returns immutable exact rows,0rows empty; Catalan0=1. Explicit output/work caps protect examples from unbounded materialization. Factorial trailing zeros counts factors of5without constructing n!.

## B — State and correctness

Ordered k-selections have n(n−1)...(n−k+1)choices; divide byk!to forget order. Multiplicative choose builds exact partial binomial coefficients and uses k↔n−ksymmetry. Pascal partitions k-subsets by whether the last element is included: C(n,k)=C(n−1,k−1)+C(n−1,k). CatalanCn=C(2n,n)/(n+1)counts balanced parenthesis/tree structures, equivalently sumCi·C(n−1−i).

Every trailing zero needs2·5and factorial has at least as many2s, so count5powers floor(n/5)+floor(n/25)+... .

## C — State diagram

```text
5P2=20,5C2=10
Pascal row4:[1,4,6,4,1]
Catalan0..3:1,1,2,5;25!trailingzeros5+1=6
```

## D — Algorithm steps

Use iterative exact products/divisions, normalize choosekto the smaller side, generate Pascal from the previous row, and compute Catalan from the exact central binomial. For zeros repeatedly divide a working nby5rather than grow5^kuntiloverflow.

## E — Executable Java

[CombinatorialMath.java](../examples/CombinatorialMath.java), exact BigInteger counts and reduced probabilities; generated without execution checks. and NumberTheory.trailingZerosFactorial.

## F — Normal and boundary dry runs

Normal5C2=10,5P2=20,Catalan3=5. Boundary0!=1,C(n,0)=1,k>nreturns0; Pascal0rows empty. Trailing zeros25!is6;0!has0zeros. Counts beyond int/longstayexact; large unsupported work/output domains throw.

## G — Approaches

Enumerate permutations/subsets as combinatorial baselines. Factorial-ratio formulas create unnecessary huge intermediates compared with multiplicative choose. DP/Pascal is useful for many neighboring queries; one exact choose query need not store the triangle.

## H — Complexity

FactorialO(n)multiplications, chooseO(min(k,n−k))exact multiply/divides, PascalO(rows²)output, Catalanuseschoose. Bit lengths grow with counts, so arithmetic/output costs are not constant. Trailing-zero scanO(log5 n)/O(1)words.

## I — Recognition

Clarify ordered versus unordered, replacement versus no replacement and indexed identity versus duplicate-value sequences. Catalan applies to a specific noncrossing/balanced decomposition, not every exponential counting task.

## J — Mistakes and failures

Do not round floating factorial ratios, call0!zero, confuse k-permutations with n!, omit duplicate-value division when the task is a value-multiset permutation, or count one5per multiple without additional powers of25/125.

## K — Practice

LC118 Pascal Triangle(Easy),96 Unique BSTs(Medium),172 Factorial Trailing Zeroes(Medium);25/35/25minutes, Not Started. Reported metadata/access unknown; checked output conversions preserve the wider core.

## L — Worked reasoning

For25!,multiples5/10/15/20/25supply five5s,and25supplies a second5,total6. Catalan3=20/4=5counts valid3-pair parenthesis structures, matching the earlier backtracking grammar.

## M — Exercises

5. Derive products/Pascal/Catalanand zeros6manually. [Answers](../SOLUTIONS.md#5-combinatorics).

## N — Interview checks

Why binomial division is exact? Each step is an integer binomial identity. Does BigInteger make output free? No; the number of digits is part of the cost.

## O — Revision and references

Original explanations/manual derivations and generated Java17. Pinned CP primality/CRT/binary-exponentiation articles were retrieved/read on2026-12-10; [actual receipts](../../research/source-checks.json) distinguish this research from code testing. All further compilation/execution/testing was waived. [Validation policy](../../VALIDATION_REPORT.md); learner statuses Not Started and official metadata/access unverified.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [172. Factorial Trailing Zeroes](https://leetcode.com/problems/factorial-trailing-zeroes/) | Medium | Math | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#172) | Not Started |
| [96. Unique Binary Search Trees](https://leetcode.com/problems/unique-binary-search-trees/) | Medium | Tree, Binary Search Tree, Math, Dynamic Programming, Binary Tree | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#96) | Not Started |
| [118. Pascal's Triangle](https://leetcode.com/problems/pascals-triangle/) | Easy | Array, Dynamic Programming | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#118) | Not Started |

[Previous lesson](../04-totient-general-crt/README.md) · [Next lesson](../06-inclusion-pigeonhole/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
