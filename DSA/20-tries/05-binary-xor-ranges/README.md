# Binary tries, unsigned maximum XOR and persistent ranges

## A — Purpose and contract

BinaryTries models all32int bits. XOR results are ordered UNSIGNED and returned as long0..2^32−1. Multiset supports insert/delete/query. maximumPair requires two distinct indices, absent for fewer than2 values. RangeIndex queries[L,R) of an immutable captured input using persistent prefix roots. pairsInXorRange counts i<j whose unsigned XOR lies in an inclusive supported range.

## B — State and correctness

For maximum XOR, at the most significant differing bit, choosing XOR1 dominates every combination of lower bits. Follow the opposite child if nonempty, otherwise same. Counts preserve duplicates and safe deletion.

Persistent root[r] contains the first r occurrences. Branch-count difference root[R]−root[L] is exactly the subarray population; choose only positive differences. For countXorLess, when the bound bit is1, all same-XOR0 descendants are already smaller and can be counted, while XOR1 must continue comparison. A bound0 forces XOR0. Pair counting queries only prior indices, then inserts current.

## C — State diagram

```text
[3,10,5,25,2,8] maximum pair5 xor25 =28
[1,4,2,7],inclusive XOR2..6 →6 unordered index pairs
range[1,3) of[3,10,5,25],x7 →max(10xor7,5xor7)=13
```

## D — Algorithm steps

Insert bits31..0; query with1L<<bit to avoid signed-result loss. Delete only after finding a full populated path. Persistent insertion copies one root-to-leaf path (33nodes), sharing the rest. Validate half-open indices/value bounds. Inclusive highMAX uses high+1=2^32 in long, which the less-than routine handles as all stored values.

## E — Executable Java

[BinaryTries.java](../examples/BinaryTries.java), Multiset/RangeIndex/maximumPair/pairsInXorRange. Newly generated; no tests executed.

## F — Normal and boundary dry runs

Maximum normal5/25 yields28. Boundary duplicate[7,7] yields0 with distinct indices; singleton absent. Query x0 against−1 returns4294967295, showing unsigned semantics.

Range normal above returns13; empty[L,L) is absent. Pair-range normal has all six XOR values5,3,6,6,3,5 inside2..6. Boundary high2^32−1 must not wrap high+1 to0, and low>high rejects.

## G — Approaches

Brute pair scans O(n²·wordWidth) conceptually; fixed binary tries useO(32n). Rebuilding a trie per subarray wastes prefixes; persistent counts answer ranges without deletion. Sorting/ordered numeric neighbors do not generally maximize XOR. These are value-bit queries, not numeric maximum queries.

## H — Complexity

Multiset operations O(32) time/path storage, persistent build O(32n) nodes and each range queryO(32). Pair countO(32n), long count≤n(n−1)/2. Persistent insertion uses fixed33-level recursion, independent of n; query is iterative. Node/object overhead is substantial versus a flat array representation.

## I — Recognition

Bitwise lexicographic objectives suggest most-significant-bit tries. Distinguish index ranges, XOR-value count ranges and value-threshold queries; this code explicitly implements the first two.

## J — Mistakes and failures

Do not compare XORs as signed int, use1<<31 for a nonnegative long result, choose an absent range branch, count each pair twice, remove a nonexistent occurrence, or conflate same numeric value with same input index.

## K — Practice

LC421 Maximum XOR of Two Numbers(Medium),40minutes, plus original persistent/count-range tasks. Official metadata/access unknown. The421 boundary maps a singleton to0 for its practice convention; generic distinct-pair API returns absence.

## L — Worked reasoning

At x7 and candidate10 (1010), XOR1101=13; candidate5 gives0010=2. Root differences select only the second/third input entries, excluding25 even though it could yield a larger unrestricted XOR.

## M — Exercises

5. Trace bits/count differences and high+1 handling. [Answers](../SOLUTIONS.md#5-binary-xor).

## N — Interview checks

Why greedy at the highest bit?2^b exceeds the sum of every lower power. Why persistence needs counts? A shared branch may exist in both roots but contribute zero to the requested range.

## O — Revision and references

Original implementations/proofs and manually derived traces. Further execution/testing was explicitly waived on2026-12-10. [Historical research receipts](../../research/source-checks.json) are not a claim of new source/online verification. See [validation policy](../../VALIDATION_REPORT.md); all learner practice statuses remain Not Started.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [208. Implement Trie (Prefix Tree)](https://leetcode.com/problems/implement-trie-prefix-tree/) | Medium | Design, Trie, Hash Table, String | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#208) | Not Started |
| [211. Design Add and Search Words Data Structure](https://leetcode.com/problems/design-add-and-search-words-data-structure/) | Medium | Depth-First Search, Design, Trie, String | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#211) | Not Started |
| [212. Word Search II](https://leetcode.com/problems/word-search-ii/) | Hard | Trie, Array, String, Backtracking, Matrix | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#212) | Not Started |

[Previous lesson](../04-board-backtracking/README.md) · [Next lesson](../06-radix-compression/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
