# String sliding windows: uniqueness and minimum coverage

## A — Maintain one contiguous candidate

A sliding window changes its endpoints while preserving useful state about a substring. It works here because moving the right endpoint can introduce a duplicate or satisfy a missing required occurrence, while advancing left removes only an old prefix. Two different invariants solve two different tasks: longest window with no repeated unit, and shortest window covering all target multiplicities.

These implementations operate on arbitrary UTF-16 units, not grapheme clusters. Empty source returns empty. Empty target has minimum covering window empty by definition. Ties use the leftmost interval. Non-null arguments are required.

## B — Invariants and correctness

For uniqueness, `last[c]` is the most recent source position of c. After setting left=max(left,last[c]+1), the current window contains no duplicate c and retains no duplicate from earlier steps. This is the earliest valid left for the current right, hence the longest valid ending there. Taking the longest over every right proves global optimality.

For coverage, `need[c]=targetCount[c]-windowCount[c]`. Positive entries are missing; zero is exact; negative is surplus. `remaining` sums positive deficits with multiplicity. Adding c decreases remaining only if need[c]>0 before decrementing. While remaining=0, record the window and remove its leftmost unit; if the incremented need becomes positive, coverage is lost. All skipped left endpoints produced valid windows already considered, and once invalid no shorter prefix deletion can restore coverage without adding more source. This proves optimality across right endpoints.

## C — Diagram

```text
longest unique:  a b b a
                 [a b]       duplicate b forces left past its prior b
                     [b a]   equal length; earlier ab wins
coverage need:   wanted A:2 B:1; window AAB -> A:0 B:0, remaining0
```

## D — Steps

Unique: initialize last array to−1; update left monotonically; record a strict longer best; update last. Coverage: populate need from target; decrement on entry; when all requirements are met, shrink repeatedly and increment on exit. Save best positions, then create the output substring once.

## E — Java

[StringWindows.java](../examples/StringWindows.java) has both complete methods and main examples. [StringOperationsChecks.java](../tests/StringOperationsChecks.java) compares them with independently enumerated short substrings and map/set predicates, including raw surrogates and repeated target units. Run the [full validator](../../scripts/README.md) on Java17.

## F — Two dry runs per algorithm

Unique normal `abcabcbb`:

| right/unit | left after | current window | best |
|---|---:|---|---|
| 0/a | 0 | a | a |
| 1/b | 0 | ab | ab |
| 2/c | 0 | abc | abc |
| 3/a | 1 | bca | abc |
| 4/b | 2 | cab | abc |
| 5/c | 3 | abc | abc |
| 6/b | 5 | cb | abc |
| 7/b | 7 | b | abc |

Tricky `abba`: left values0,0,2,2. At final a, last[a]+1=1 is behind left2; max prevents moving backward. Best remains `ab`. Empty input returns empty after initializing the table.

Coverage normal source `ADOBECODEBANC`, target `ABC`: remaining reaches0 at right5 (ADOBEC), records length6 and removes A to become invalid. At right10 A restores coverage; shrink through surplus D,O,B,E, then removal of C at5 breaks it. At right12 C restores coverage; windows `ODEBANC`, `DEBANC`, `EBANC`, `BANC` are considered, last length4 wins; removing B loses coverage. Return BANC.

Tricky source `aa`, target `aa`: initial need[a]=2; first a leaves need1/remaining1, second leaves need0/remaining0. Save `[0,2)`, remove first a to need1/remaining1, stop. Return `aa`, not `a`; distinct-set coverage would be wrong. Source `a`, target `aa` never reaches remaining0 and returns empty.

## G — Approaches

Enumerate every substring and check its symbols: O(n³) simple work, or O(n²) with incremental counters for each start. Sliding windows perform only O(n) endpoint changes. An expected-O(n) map version saves the large fixed alphabet array for sparse text, but adds map overhead. A point-based window can map point indices back to unit offsets; merely replacing charAt with codePointAt while still incrementing by1 is incorrect.

## H — Complexity

Unique O(n+σ) time/O(σ) auxiliary space; coverage O(n+m+σ) time/O(σ) space, σ65,536. Each endpoint advances at most n, so the nested shrink loop is amortized linear, not n². Copying the selected substring costs its length and output space. These methods return text; a length-only variant avoids the final copy.

## I — Recognition

“Longest without repeats” means a forbidden duplicate and a minimal valid left. “Shortest containing all required characters” means a multiplicity deficit and maximal shrinking while valid. Sliding windows do not automatically solve arbitrary signed numeric sum constraints; monotonic feasibility must be justified per problem.

## J — Mistakes

Never decrease left in a last-seen solution. A target set loses repeated requirements. A negative need count is surplus, not an error. Record the valid window before removing its leftmost unit. Handle empty target separately or the shrink loop may run beyond the source.

## K — Practice

[3. Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) (reported Medium), [76. Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/) (Hard). Official metadata/access unverified. Both Must Do; target30/50 minutes; Not Started. Related [424. Longest Repeating Character Replacement](https://leetcode.com/problems/longest-repeating-character-replacement/) (reported Medium) needs a different budget invariant; do not reuse remaining unchanged.

## L — Worked task

For local76 summary source `a`, target `aa`, the output is empty: available multiplicity1<2. For source `AAABBC`, target `AABC`, add until all required symbols arrive at right5, then shrink from0 to1 while still having two A's; next removal loses an A. Output `AABBC` at1..5, length5. Counter-based coverage explains both cases directly.

## M — Exercises

1. Reimplement longest unique and prove why `abba` needs max on left.
2. Implement minimum cover, then compare it with exhaustive range enumeration for short strings containing repeated targets.

[Answers](../SOLUTIONS.md).

## N — Interview checks

**Why is the nested loop linear?** Every left movement permanently consumes one position. **Why negative need?** It records extra copies that may be removed freely. **Can points/graphemes use the same concept?** Yes, with a different symbol extraction and offset mapping policy. **How do ties work?** Save only strictly improved lengths while scanning left-to-right.

## O — Revision

Write the window invariant and exact entry/exit update before code. Trace abba and a/aa from memory. Local oracle tests are the executable evidence; related [references](../../REFERENCES.md) remain clearly labeled by retrieval status.

[Chapter home](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [3. Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) | Medium | Hash Table, String, Sliding Window | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#3) | Not Started |
| [424. Longest Repeating Character Replacement](https://leetcode.com/problems/longest-repeating-character-replacement/) | Medium | Hash Table, String, Sliding Window | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#424) | Not Started |
| [76. Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/) | Hard | Hash Table, String, Sliding Window | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#76) | Not Started |

[Previous lesson](../04-parsing-framing/README.md) · [Next lesson](../06-prefix-kmp/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
