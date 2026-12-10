# Meet in the middle with multiplicity-aware subset counts

## A — Purpose and contract

Count indexed subsets summing to a target for n≤40. Duplicate values still represent different item choices. Include the empty subset. Element and target caps in the source prevent long overflow; the maximum answer2^40 fits long.

## B — Invariant and correctness

Every original subset decomposes uniquely into its selected left-half and right-half items. Generate every half-subset sum once. For a left sum x, every right sum target−x produces exactly one original subset. Binary lower/upper bounds count all equal right sums, preserving multiplicity. The unique decomposition proves both completeness and no duplicate counting.

## C — State diagram

```text
left subsets + complementary right subsets -> unique full subset
```

## D — Algorithm steps

Split at n/2. Generate subset sums by removing the lowest set bit and adding its item to the smaller mask’s sum. Sort right sums. For every left sum add upperBound(need)−lowerBound(need).

## E — Java implementation

[Complete Java implementation](../examples/OfflineRandomAlgorithms.java). New sources are generated without compilation/execution; canonical sources retain their historical status. Read declared dependencies and domains before adapting interfaces.

## F — Two normal and boundary traces

[1,2,3], target3 has subsets {1,2} and {3}, so2. [0,0], target0 has4 indexed subsets, not1 distinct sum. Boundary: empty input has1 subset for target0 and0 otherwise. Negative values are supported within the numeric contract; [−1,1] target0 has empty and full subsets, answer2.

## G — Baseline and optimized approaches

Full subset enumeration needs2^n work. Meet in the middle replaces one exponential with two of roughly half the exponent, while pseudo-polynomial DP can be better for small bounded nonnegative sums. Sorted two-pointer pairing is another combination approach with duplicate-group multiplication.

## H — Complexity

O(2^(n/2) log(2^(n/2))) time and O(2^(n/2)) memory. Materialized arrays dominate; n=40 means roughly one million sums per side.

## I — Recognition

n around35–40, exponential search and a combinable constraint suggest splitting. This does not make arbitrary n=1000 subset sum tractable.

## J — Mistakes and failures

Do not deduplicate half sums when counting indexed subsets. Preserve empty choices and negative possibilities. Avoid int for the subset count.

## K — Practice

LC1755 Closest Subsequence Sum and LC2035 Partition Array Into Two Arrays to Minimize Sum Difference are related Hard practice (60–75 minutes); the latter also groups by chosen cardinality. Metadata/access unverified; Not Started.

## L — Worked reasoning

Every original subset decomposes uniquely into its selected left-half and right-half items. Generate every half-subset sum once. For a left sum x, every right sum target−x produces exactly one original subset. Binary lower/upper bounds count all equal right sums, preserving multiplicity. The unique decomposition proves both completeness and no duplicate counting.

[1,2,3], target3 has subsets {1,2} and {3}, so2. [0,0], target0 has4 indexed subsets, not1 distinct sum. 

## M — Exercises

2. Work both ordinary examples, then a boundary variant. State the numeric/domain hypotheses and compare the baseline. Use [separate exercises](../EXERCISES.md) before [answers](../SOLUTIONS.md#2-meet-in-middle).

## N — Interview checks

Why does splitting work? The constraint factors into leftSum+rightSum. What if the number of selected items matters? Store sums by cardinality and match compatible groups.

## O — Revision and references

Review on days 1,3,7,14,30. Original derivation/manual traces. Metadata/access remain unverified. No new execution checks were run. [Validation policy](../../VALIDATION_REPORT.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../01-sweep-line/README.md) · [Next lesson](../03-monotonic-optimization/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
