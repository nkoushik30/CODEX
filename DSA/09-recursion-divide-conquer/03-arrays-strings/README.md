# Recursive array/string problems and parameterized versus functional state

## A — Purpose and contract

Passing an index or range avoids repeatedly copying smaller arrays/strings. Functional sum returns the suffix result to combine; accumulator sum carries the processed-prefix result into the child. Maximum uses OptionalInt for empty arrays. String reverse/palindrome deliberately operate on raw UTF-16 units, not Unicode points/graphemes. All inputs non-null and original arrays/strings unmodified.

## B — Invariant and correctness

Functional sum at index i returns exactly values[i:n], by empty suffix0 and induction. Accumulator state equals sum of values before index; advancing adds exactly the current item, base returns the full sum. Recursive max returns the larger of current and suffix max. Reverse swaps mirrored units into final positions and recurses inward; palindrome checks their equality then reduces the unknown middle. Bound progress ensures termination. A direct iterative unit reverse provides the same text contract without recursive depth.

## C — Model

```text
functional [3,-2,4]: 3 + (-2 + (4 + 0)) =5
accumulator: (i0,0)->(i1,3)->(i2,1)->(i3,5)
reverse abc: swap0/2 ->cba; middle1/1 base
```

## D — Steps

Define empty results: sum0,maximum empty,reverse empty,palindrome true. Keep the original input and move indices, with char[] copy only for reversal output. Use long array sums. Reject no int payload as a missing sentinel; MIN_VALUE can be a valid maximum. Reuse the iterative reverse for deep strings when recursion is unsuitable.

## E — Complete Java

[RecursionLab.java](../examples/RecursionLab.java): linearSumFunctional/Parameterized,sumIterative,maximum,reverseUnits/reverseUnitsIterative,palindromeUnits. [RecursionChecks.java](../tests/RecursionChecks.java) compares loop sums/max and direct reverse-index construction, including raw surrogate units. It intentionally does not use StringBuilder.reverse as a raw-unit oracle because that preserves surrogate pairs.

## F — Normal and boundary dry runs

Sum normal[3,−2,4] follows the diagram and returns5 in every form. Tricky empty returns0; [MAX,MAX] sums4294967294L. Max normal[−3,−1,−2] returns−1, tricky[MIN] returns present MIN and empty returns absent rather than confusing those cases.

Reverse normal abc swaps to cba and bases at the center. Tricky 😀 has units high/low surrogate; raw-unit reversal produces low/high order and is not a well-formed point reversal. Palindrome normal abba checks a/a,b/b→true; tricky abca fails b/c, empty true. The code makes no implicit casing/filtering/normalization promise.

## G — Approaches

Copying a suffix/substr at every recursive level can add quadratic copying in modern Java. Bounds-only recursion avoids that; array iteration gives O(1) control workspace, balanced range recursion gives logarithmic depth, and iterative reverse avoids string-length call depth. Point-aware reversal is a different [Strings contract](../../02-strings/01-java-text/README.md), not a silent replacement.

## H — Complexity

Linear sum/max O(n) work/O(n) frames. Accumulator form has the same ordinary Java stack bound. Bounds-only reverse/palindrome O(n) time/O(n) recursive depth; reversal also O(n) char/output storage, palindrome no output copy. Iterative reverse O(n) output storage/O(1) control state. Short-circuit palindrome can stop at first mismatch. Int-array sums fit long for int-indexed length.

## I — Recognition

Recursive processing of “current item plus remainder” suggests an index contract. Symmetric string checks suggest inward bounds. Decide symbol semantics and empty-result representation before choosing a familiar recursive template.

## J — Common mistakes

Do not omit the last element, initialize a maximum to0 on negative arrays, use−1 to mean absent when−1 is valid, assume tail recursion uses O(1) stack, or label raw-unit reverse Unicode-safe. Repeated substring copying changes time/space even when depth is unchanged.

## K — Practice

[344. Reverse String](https://leetcode.com/problems/reverse-string/) (reported Easy), [125. Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) (Easy), plus original recursive sum/max tasks. Metadata/access unverified. Recommended,20 minutes each; Not Started.125 filtering/casing differs from our exact unit predicate;344's robust judge adapter uses iterative in-place char reversal to avoid long linear recursion.

## L — Worked task

For344-style char array[a,b,c], swapping0/2 produces[c,b,a]. Recursive and iterative symmetry are identical, but a100,000-unit input can exceed ordinary Java recursion capacity; use the iterative judge implementation for that contract. The standalone recursive String method returns a new value and is a bounded learning example, not an in-place char-array API.

## M — Exercises

1. Implement functional/accumulator sum and optional max; compare loops including empty/extreme/negative data.
2. Compare recursive/iterative unit reverse and palindrome with direct index oracles, explaining surrogate and stack policies. [Answers](../SOLUTIONS.md).

## N — Interview checks

Why bounds? Avoid suffix copies. Why OptionalInt? Every int is valid data. Does accumulator imply stack-free? No Java guarantee. What is reversed? Units here; points/graphemes need a different contract.

## O — Revision and references

State “processed” versus “remaining” parameter invariants and exact text model. Source/proofs original; [Java text references](../../research/source-checks.json) and StackOverflowError reference retrieved2026-12-09.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [344. Reverse String](https://leetcode.com/problems/reverse-string/) | Easy | Two Pointers, String | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#344) | Not Started |

[Previous lesson](../02-trees-recurrences/README.md) · [Next lesson](../04-pick-not-pick/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
