# Edit distance and exact indexed subsequence counts

## A — Purpose and contract

editDistance is unit-cost Levenshtein insert/delete/substitute over raw char units, no transposition. distinctSubsequences counts indexed selections from the source whose sequence equals the target, returning BigInteger. “Distinct” refers to different source index choices producing the requested target, not different output text values. Empty target has one empty selection; an empty source cannot produce a nonempty target.

## B — State and correctness

D[i][j] is minimum edits converting the first i units to the first j. Empty prefix bases are i or j. The final operation is deletion(D[i−1][j]+1), insertion(D[i][j−1]+1), or match/substitution(D[i−1][j−1]+0/1); taking minimum over these complete alternatives proves the recurrence.

Ways[i][j] counts source-prefix index subsets producing target prefix j. Excluding current source keeps Ways[i−1][j]; if units match, including it adds Ways[i−1][j−1]. These classes are disjoint by whether the current index is used. One-row j descending preserves prior-source counts and prevents reusing one occurrence.

## C — State diagram

```text
horse → rorse → rose → ros :3 edits
rabbbit / rabbit: choose2 of3 source b indices →3 selections
same prefix grid, different combine operator/minimum versus exact sum
```

## D — Algorithm steps

Edit: initialize previous[j]=j, then each source row starts current0=i and compares three predecessor costs. Replace previous only after the whole row. Count: seed ways0=1, other0; for each source unit scan target indices backward and add when matching. Nonmatching source units leave counts unchanged.

## E — Executable Java

[DpText.java](../examples/DpText.java), [DpTextChecks.java](../tests/DpTextChecks.java). All methods use raw UTF-16 units and require non-null strings. A product guard (n+1)(m+1)≤2,000,000 bounds the conceptual cell/work domain; exceeding it throws, never returns a partial answer. This is not a universal JVM resource guarantee.

## F — Normal and boundary dry runs

Edit normal horse/ros yields successive final-column costs3(base),3,2,2,2,3; terminal3 matches the displayed operations. Boundary empty→abc costs3 insertions; identical strings cost0. Deleting an emoji string costs2 raw-unit deletions, not1 code-point deletion.

Count normal rabbbit/rabbit yields3 from choosing any2 of the3 b occurrences, while other required units are fixed. Boundary any source/empty target returns1; empty source/nonempty target returns0. Source100 a units/target50 a units returns exactC(100,50), which exceeds long.

## G — Approaches

A direct edit-operation tree or index-mask enumeration provides small independent oracles. Memoization and tables share repeated prefix states; rolling rows save memory for value-only edits. Producing an edit script needs parent choices/recomputation. Counting with a set of resulting strings would collapse all equal-target index choices and answer the wrong question.

## H — Complexity

Both perform O(nm) transitions. Edit uses O(m) ints and O(nm) primitive time; distances≤n+m and the cell guard bounds supported lengths. Counts use O(m) BigInteger values; each count≤2^n, giving safe O(n²m) bit work and O(nm) live payload bits. No recursive core frames; test operation trees run only on small strings.

## I — Recognition

Convert one sequence into another→edit minimum; count how many index selections form a target→subsequence counting. Equal table dimensions do not imply equal semantics, bases or operators.

## J — Mistakes and failures

Do not add a transposition transition and still call the result ordinary Levenshtein, initialize all edit boundaries0, count empty target0, scan subsequence j forward, deduplicate repeated source units, or return a fixed-width wrapped count.

## K — Practice

LC72 Edit Distance (reported Medium) and115 Distinct Subsequences (Hard),50/55 minutes, Not Started. Official metadata/access unknown.115 uses checked BigInteger→int at the judge interface; the generic core retains wider exact results.

## L — Worked reasoning

For source aaa,target aa, choose index pairs(0,1),(0,2),(1,2), so3. A forward target loop could let the first source a update target positions1 and2 in the same iteration, inventing a repeated use of one index. Descending order prevents that.

## M — Exercises

16. Trace horse/ros, derive the b-choice count and compare descending/ascending counts for a/aa. [Answers](../SOLUTIONS.md#16-edit-counts).

## N — Interview checks

Is edit distance a number of differing positions? Only when insert/delete options are irrelevant. Why exact addition? Indexed choices can grow combinatorially. Does one-row edit DP contain an edit script? No.

## O — Revision and references

Original recurrence proofs, raw-unit contracts and Java17 implementations. Shared [DP/reference notes](../../REFERENCES.md) and actual [retrieval receipts](../../research/source-checks.json) distinguish retrieved material from original derivations. Independent mask, interval, edit-tree, repeat-expansion and cut-mask oracles validate local behavior. No official LeetCode verification/online acceptance is claimed.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [72. Edit Distance](https://leetcode.com/problems/edit-distance/) | Medium | String, Dynamic Programming | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#72) | Not Started |
| [115. Distinct Subsequences](https://leetcode.com/problems/distinct-subsequences/) | Hard | String, Dynamic Programming | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#115) | Not Started |
| [121. Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Easy | Array, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#121) | Not Started |

[Previous lesson](../15-lcs-substring/README.md) · [Next lesson](../17-pattern-grammars/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
