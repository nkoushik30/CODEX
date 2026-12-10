# Positional and unique subsets and permutations

## A — Purpose and contract

`subsets(values, unique, limits)` and `permutations(...)` copy the input. In positional mode, equal values at different indices remain distinct choices and may produce equal-content outputs. Unique mode sorts the copy and returns each value sequence once. Both empty inputs produce one empty answer; the outer and inner lists are immutable.

## B — Invariant and correctness

Subset state is `(start,path)`. Unique subsets choose indices in increasing order and skip `values[i]==values[i-1]` only when `i>start`. Each distinct multiset is represented by taking the earliest available equal occurrences at that depth.

Permutation state includes `used[]`. Every selected index appears exactly once in a complete path. In unique mode an unused equal value may be chosen only if its previous equal occurrence is already used. Thus equal occurrences appear in index order; each value permutation has exactly one representative. Finally undo both the path and used flag.

## C — State model

```text
unique [1,2,2] subsets, prefix order
[] → [1] → [1,2] → [1,2,2]
   → [2] → [2,2]
root's second 2 is skipped; deeper second 2 is allowed
```

## D — Algorithm steps

Positional subsets recurse exclude first, then include. Unique subsets emit the current prefix immediately, then extend it with each nonduplicate next value. Permutations scan all unused indices; apply the equal-predecessor rule, mark used, append, recurse, then restore. Snapshot only at full permutation length.

## E — Executable Java

[BacktrackingGenerators.java](../examples/BacktrackingGenerators.java) methods `subsets`, `positionalSubsets`, `uniqueSubsets`, and both `permutations` overloads. [GeneratorChecks](../tests/GeneratorChecks.java) uses bit masks for subsets and lexicographic permutations of indices for permutations, retaining duplicate multiplicities where required.

## F — Two matched dry runs

Subsets normal `[1,2,2]`, unique: emit `[]`, `[1]`, `[1,2]`, `[1,2,2]`, `[2]`, `[2,2]`; exactly six. Boundary `[2,2]`: positional exclude-first yields `[]`, `[2]`, `[2]`, `[2,2]`, while unique yields three answers. Empty yields `[[]]` in both.

Permutations normal `[1,1,2]`, unique: first 1 leads `[1,1,2]` and `[1,2,1]`; root's second 1 is skipped; root 2 leads `[2,1,1]`. Boundary `[1,1]`: positional emits two equal `[1,1]` lists, unique emits one; empty emits one empty permutation.

## G — Baseline and improvements

A bit-mask subset baseline tests all 2^n masks; sorting and deduplicating its outputs adds storage and comparison costs. Generating all n! positional permutations then putting them in a set also repeats work. Same-depth/index-order rules avoid generating duplicate answers in the first place.

## H — Complexity

Positional subsets cost Θ(n2^n) including copying output, O(n) path/frames and copied input excluding output. Unique subsets with R answers cost O(n log n+nR) as a safe bound; R=product(frequency+1). Permutations have R=n! positional or n!/product(frequency!) unique answers. The scan-at-each-node implementation has safe bound O(n²R+n log n), with O(n) auxiliary arrays/path/frames and Θ(nR) output. This bound includes scanning rejected equal/used indices; duplicate-heavy inputs need not take Θ(n!).

## I — Recognition

Subsets choose which elements to include; permutations choose their order. If output order is irrelevant but equal values matter only by multiplicity, use the unique mode. If records have different identities despite equal numeric labels, positional mode preserves those choices.

## J — Failures and edge cases

Skipping every repeated value loses `[2,2]`. Checking `used[i-1]` with the wrong polarity loses or duplicates permutations. Mutating the input to sort violates the copying contract. Printing an empty nested list is not the same as returning no answers.

## K — Practice

LC78 Subsets (reported Medium),90 Subsets II (Medium),46 Permutations (Medium),47 Permutations II (Medium). Try each in 30–40 minutes; all Not Started and official metadata unverified. [Adapters](../leetcode-solutions/README.md).

## L — Worked reasoning

For frequencies 1×1 and 2×2, each subset independently chooses 0..1 copies of 1 and 0..2 copies of 2, giving 2·3=6. For `[1,1,2]`, 3!/2!=3 unique permutations. These formulas check cardinality but not content; the test oracles compare complete multisets of answers.

## M — Exercises

1. Trace unique subsets `[1,1,1]`.
2. Explain which equal index may be selected next after choosing the second 1 first.
3. Compare 100 identical values in both modes without attempting positional enumeration. [Answers](../SOLUTIONS.md#2-subsets-and-permutations).

## N — Interview questions

Why copy at emission? Undo changes the buffer later. Why can sorting change positional output order? It cannot be done in positional mode without changing the contract; only unique mode sorts here. Is output space auxiliary space? Report them separately.

## O — Revision and references

Original explanations, proofs and local implementations. [Reference receipts](../../research/source-checks.json) record actual retrievals; the Java collection contracts used by the code are shared references. No online acceptance or official LeetCode metadata verification is claimed. The executable checks include 100 equal values: 101 unique subsets and one unique permutation under standard limits.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [46. Permutations](https://leetcode.com/problems/permutations/) | Medium | Array, Backtracking | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#46) | Not Started |
| [78. Subsets](https://leetcode.com/problems/subsets/) | Medium | Bit Manipulation, Array, Backtracking | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#78) | Not Started |
| [90. Subsets II](https://leetcode.com/problems/subsets-ii/) | Medium | Bit Manipulation, Array, Backtracking | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#90) | Not Started |
| [47. Permutations II](https://leetcode.com/problems/permutations-ii/) | Medium | Array, Backtracking, Sorting | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#47) | Not Started |

[Previous lesson](../01-state-undo-pruning/README.md) · [Next lesson](../03-combinations-sums/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
