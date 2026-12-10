# Subsequences/subsets, pick/not-pick and exponential output budgets

## A — Purpose and contract

Each input position has two choices: exclude or include while preserving order. This generates positional string subsequences and int subsets, including empty. Equal-content outputs from different positions retain multiplicity; unique-value-set generation is a separate task. Text choices are UTF-16-unit positions. Inputs unmodified, returned collections immutable. Caller supplies a positive maximum result count; requests exceeding it reject before traversal.

## B — Invariant and correctness

At index i, path is exactly the chosen items among positions before i. Exclude leaves path unchanged; include appends current, then recursive call covers all remaining choices; removing it restores the parent's path. The two branches differ at position i, partitioning all positional subsets disjointly. At i=n copy the leaf result; retaining mutable path references would corrupt every output. Count2^n is checked by safe doubling against budget/2 before multiplication, avoiding shift overflow and uncontrolled depth.

## C — Model

```text
                   (0,"")
           exclude a /  \ include a
                (1,"")  (1,"a")
                / \       / \
               "" "b"    "a" "ab"
exclude-first traversal -> ["", "b", "a", "ab"]
```

## D — Steps

Validate the output budget first. Recurse exclude-first, then save path length/add current, recurse include, restore exact previous path. Copy StringBuilder.toString or List.copyOf at leaf and copy outer list after completion. For n>=31, no positive int result budget can admit all2^n outputs, so the guard rejects without deep recursion. A budget counts outputs, not guaranteed available bytes.

## E — Complete Java

[RecursionLab.java](../examples/RecursionLab.java): subsequences/subsequencesAt,subsets/subsetsAt,outputBudget. [RecursionChecks.java](../tests/RecursionChecks.java) independently enumerates binary masks with input i mapped to bit(n−1−i) for matching exclude-first order; checks duplicates, empty, budgets and immutable results. No dedup set silently changes positional semantics.

## F — Normal and boundary dry runs

String normal ab yields[empty,b,a,ab]; at first include a, its child later restores appended b then parent restores a. Tricky aa yields[empty,a,a,aa] because the two single a's use different indices; empty input yields one empty result, not no results.

Subset normal[1,2] yields[[],[2],[1],[1,2]]. Tricky[1,1] yields two equal one-element contents, while unique mathematical value subsets would deduplicate under another algorithm. n10 requires1024 results, so budget1000 rejects before branching; empty budget0 rejects because even n0 needs one leaf.

## G — Approaches

Mask enumeration offers an iterative reference. Recursive pick/not-pick exposes state restoration and directly supports later constraints. Lazy visitation can reduce retained output but not the number of emitted results; caller still pays total output size. Unique duplicate-aware subsets need sorted duplicate skipping/backtracking, taught separately later rather than falsely claiming this method deduplicates.

## H — Complexity

Call nodes2^(n+1)−1 and2^n leaves. Explicit leaf copying yields O(n2^n) time and retained output size; path/recursion O(n) extra excluding output. Empty n0 is constant. Successful int-budget requests have n≤30 but can still request more memory than available; budget selection remains caller responsibility. Text subsequences may split surrogate pairs by the stated unit model.

## I — Recognition

All positional choices/subsequences/subsets suggest a binary decision tree. Additional constraints need pruning with its own proof. A request for unique value subsets or lexicographic order requires a changed duplicate/traversal policy.

## J — Common mistakes

Do not share a mutable path across outputs, forget undo, omit empty, deduplicate when positions matter, claim O(2^n) while copying length-n outputs, or compute1<<n before checking bounds. A polynomial-looking source loop can hide exponential recursive output.

## K — Practice

[78. Subsets](https://leetcode.com/problems/subsets/) (reported Medium), [90. Subsets II](https://leetcode.com/problems/subsets-ii/) (Medium), [491. Non-decreasing Subsequences](https://leetcode.com/problems/non-decreasing-subsequences/) (Medium). Official metadata/access unverified. Must Do78, Recommended90/491 extensions;30–45 minutes; Not Started.90/491 require duplicate/constraint rules beyond this positional generator unchanged.

## L — Worked task

Local78 summary[1,2,3] has8 positional subsets. Exclude-first output[],[3],[2],[2,3],[1],[1,3],[1,2],[1,2,3] is valid when output order is unrestricted. Values are distinct under that task's conventional premise, so positional duplicates do not arise. The standalone API remains explicit for repeated input values.

## M — Exercises

1. Generate both forms and compare all short results/order/multiplicity with masks, including empty and repeated values.
2. Test exact/insufficient budgets and output immutability; derive total copied member count. [Answers](../SOLUTIONS.md).

## N — Interview checks

Why two branches exhaustive? Every subset either contains the current position or not. Why copy leaf? Later undo mutates path. Why equal contents can repeat? Positions differ. Can memoization remove output cost? Not when every distinct positional choice must be emitted.

## O — Revision and references

Draw choices, leaf copies and undo. Code/proofs original; shared [backtracking chapter](../../16-backtracking/README.md) will supply broader constraints/unique-generation instruction, not a current completion claim. [References](../../REFERENCES.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [344. Reverse String](https://leetcode.com/problems/reverse-string/) | Easy | Two Pointers, String | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#344) | Not Started |

[Previous lesson](../03-arrays-strings/README.md) · [Next lesson](../05-divide-conquer/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
