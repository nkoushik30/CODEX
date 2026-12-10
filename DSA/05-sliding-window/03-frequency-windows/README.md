# Frequency windows: permutations and minimum covering substrings

## A — Multiplicity controls validity

A permutation window has exactly pattern length and identical symbol counts. A minimum cover can be longer and must contain at least every target occurrence. Both maintain deficits, but their endpoint rules differ. A set loses duplicates and cannot solve either general multiplicity task.

Both operate on arbitrary Java UTF-16 units, with no normalization/casing. Empty permutation pattern succeeds at a boundary. Empty minimum-cover target returns empty. An absent cover returns empty; ties choose the leftmost shortest cover. All strings non-null and unchanged.

## B — Invariants and proof

Need[c]=pattern/targetCount[c]−windowCount[c]; remaining is the sum of positive deficits, not the number of distinct missing symbols. On entry decrement remaining only if need was positive, then decrement need. On removal increment need and, if positive afterward, increment remaining. This maintains the exact missing-occurrence count.

At fixed length m, remaining0 implies every required occurrence is present and total length m leaves no surplus symbols, so it is a permutation. For minimum cover, while remaining0, record then remove left; when invalid, no further deletion can restore coverage. Every potentially shortest valid suffix at each right is considered, proving global optimality. Negative need means removable surplus, not an error.

## C — Model

```text
pattern aa: need[a]=2 (not merely “a exists”)
window ab: need[a]=1,need[b]=-1,remaining1 -> not a permutation
cover AABC: need[A]=2,B=1,C=1 -> count every occurrence
```

## D — Steps

Permutation: initialize deficits, expand one unit, remove left if length exceeds m, then test remaining0 at length m. Cover: expand until complete, then repeatedly record/shrink while complete. Use the same entry/exit arithmetic but not the same loop condition. Keep positions and copy the final cover only once.

## E — Java

[WindowApplications.java](../examples/WindowApplications.java): containsPermutation. [StringWindows.java](../../02-strings/examples/StringWindows.java): minimumWindow, with a full [dedicated A–O lesson](../../02-strings/05-sliding-windows/README.md) and [separate answers](../../02-strings/SOLUTIONS.md). [WindowChecks.java](../tests/WindowChecks.java) compares permutations with independently sorted fixed substrings; Strings' separate map/interval oracle validates cover. Root Java17 checks include all shared sources.

## F — Two dry runs per algorithm

Permutation normal pattern ab/text eidbaooo: width2 windows ei,id,db have remaining2,2,1 respectively; adding a and removing d produces ba with need[a]=need[b]=0/remaining0, return true at start3. Tricky aa/ab: a satisfies one occurrence, b is surplus, remaining1, false. Empty pattern always true; pattern longer than text false.

Cover normal ADOBECODEBANC/ABC: first complete ADOBEC length6 at right5; shrinking removes needed A and stops. Later A at10 restores coverage and removes surplus prefix until C removal breaks it. At C12 shrink through O,D,E to BANC length4; removing B breaks coverage. Return BANC. Tricky aa/aa requires both copies and returns aa; a/aa has no answer. The [shared exact trace](../../02-strings/05-sliding-windows/README.md) specifies all updates/ties.

## G — Approaches

Sorting each candidate permutation window costs O(n*m log m); checking fresh frequency arrays costs O(n*(m+σ)). Rolling deficits give O(n+m+σ). Enumerating all cover ranges is quadratic/cubic depending on validity checking; deficit expand/shrink is linear in endpoint updates. A code-point version needs point extraction and original-unit offset mapping; charAt plus i++ is intentionally a unit model.

## H — Complexity

Permutation O(n+m+σ) time/O(σ) counters, σ65,536. Cover O(n+m+σ) time/O(σ) auxiliary memory plus output substring. Each left/right index advances at most n. Array initialization is counted; claiming “26 counters” here would misdescribe the code. No hash collision assumption is needed for direct array access.

## I — Recognition

“Anagram/permutation occurs contiguously” suggests fixed-length counts. “Shortest range containing all required characters” suggests shrinking a variable complete cover. “Subsequence” is ordered-but-gapped and not solved by a window permutation test.

## J — Mistakes

Do not count distinct missing symbols when multiplicities matter, forget outgoing deficits, test before fixed-size removal, or shrink an empty target without a guard. Cover's at-least condition is not exact equality unless length also matches. Case/punctuation filtering must come from the task, not an assumption.

## K — Practice

[567. Permutation in String](https://leetcode.com/problems/permutation-in-string/) (reported Medium), [438. Find All Anagrams in a String](https://leetcode.com/problems/find-all-anagrams-in-a-string/) (Medium), [76. Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/) (Hard). Official metadata/access unverified. Must Do567/76, Recommended438;30/35/50 minutes; Not Started.438 collects every matching start rather than returning on the first.

## L — Worked task

Local567 summary ab/eidbaooo succeeds on ba. ab/eidboaoo fails because a/b never occupy the same width2 window even though both occur somewhere. Local76 AAABBC/AABC returns AABBC: two A's, one B and one C must remain, and the extra B cannot be removed independently because it lies inside the contiguous answer.

## M — Exercises

1. Implement fixed permutation detection, then collect all starts as a variation; include duplicate requirements/empty pattern and compare sorted substrings.
2. Reproduce minimum cover from the shared source and distinguish exact-count fixed windows from at-least-count variable windows.

[Separate answers](../SOLUTIONS.md).

## N — Interview checks

**Why fixed length for permutation?** It excludes surplus when all required occurrences exist. **Why negative need?** Extra copies can be removed without losing validity. **Why array size65,536?** Java char domain. **Point/grapheme extension?** Needs an explicitly changed symbol and offset model.

## O — Revision

Write need/remaining equations and entry/exit transitions. Full shared Strings source/tests and [references](../../REFERENCES.md) preserve the original contracts; no official online acceptance is claimed.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [567. Permutation in String](https://leetcode.com/problems/permutation-in-string/) | Medium | Hash Table, Two Pointers, String, Sliding Window | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#567) | Not Started |
| [438. Find All Anagrams in a String](https://leetcode.com/problems/find-all-anagrams-in-a-string/) | Medium | Hash Table, String, Sliding Window | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#438) | Not Started |
| [239. Sliding Window Maximum](https://leetcode.com/problems/sliding-window-maximum/) | Hard | Queue, Array, Sliding Window, Monotonic Queue, Heap (Priority Queue), Range Query | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#239) | Not Started |

[Previous lesson](../02-distinct-counts/README.md) · [Next lesson](../04-positive-products/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
