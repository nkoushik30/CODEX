# Reversal, midpoint, Floyd cycle entry and identity intersection

## A — Purpose and contract

Iterative/recursive reversal consumes a finite acyclic next-chain and returns its new head, reusing original nodes. Middle returns the upper even middle, rejecting a cycle. cycleEntry accepts cyclic/acyclic heads and returns exact entry identity ornull. Intersection accepts finite acyclic chains that may share a suffix and returns their first shared node, not a matching payload. Empty policies are explicit; cyclic general-intersection is outside this method's contract.

## B — Invariant and correctness

Iterative reverse maintains reversed processed prefix previous and untouched suffix head; save next, redirect current, advance. Recursive reverse solves the tail, redirects child.next to current then clears current.next to prevent a cycle. Middle slow moves1/fast2. Floyd after both enter a λ-cycle closes relative distance1 moduloλ; at meeting time t divisible byλ, meeting offset≡−μ modλ, so reset one pointer to head and move both1 to meet at entry afterμ steps. Compare after movement and by reference. Intersection walkers switch to the other head on null, equalizing combined path lengths; they align on shared tail or meet at null without modifying links.

## C — Model

```text
reverse: previous <- processed | current -> unread
cycle: head -- μ steps --> entry -- λ-cycle --> entry
intersection: A-prefix -> shared C -> tail
              B-prefix -> shared C -> tail
same value alone does not make C shared
```

## D — Steps

Save next before reversing a link. Recursive base null/single; on unwind current.next.next=current then current.next=null. Use fast!=null&&fast.next!=null guards. Floyd first finds meeting then entry; first meeting need not be entry. Middle detects a meeting and rejects instead of inventing a finite midpoint. Intersection switches heads, not values, and trusts acyclicity.

## E — Complete Java

[ListAlgorithms.java](../examples/ListAlgorithms.java): reverse,recursiveReverse,middleAcyclic,cycleEntry,intersectionAcyclic. [ListAlgorithmChecks.java](../tests/ListAlgorithmChecks.java) verifies exact identity orders, every cycle-entry target through40 nodes, upper middles and shared-suffix oracle sets. It uses iterative reversal on20,000 nodes; recursive reversal is a bounded learning version. [Fast/slow lesson](../../04-two-pointers/05-fast-slow/README.md) supplies additional full proofs/traces with its own standalone node type.

## F — Normal and boundary dry runs

Iterative normal1→2→3: previous/head states(null,1),(1→null,2),(2→1,3),(3→2→1,null). Tricky empty→null,single keeps the same node. Recursive normal descends1,2,3; unwind2 makes3→2 and2.next=null; unwind1 makes2→1 and1.next=null, returning3. Tricky2-node clearing prevents1↔2; deep chains use iteration.

Middle normal1..5 returns3; even1..4 returns3 (upper), empty null. Floyd normal A→B→C→D→E→C meets atD after3 rounds, reset A/D then B/E then C/C→entryC. Tricky self-loop meets after first movement and entry ishead; repeated equal payloads in a finite chain do not imply a cycle.

Intersection normal A1→A2→C1→C2 and B1→C1→C2 aligns after switching and returnsC1. Tricky two disjoint lists with identical values returnnull; shared head returns that head immediately; one empty yieldsnull. No method copies values to fabricate identity matches.

## G — Approaches

Reverse by copying values/nodes uses O(n) storage and can lose identity; pointer reversal uses O(1). Recursive reversal adds O(n) frames. Cycle detection with identity set uses O(μ+λ) memory versus Floyd constant. Intersection can use identity set O(m+n) space or lengths then align; head switching achieves O(1) auxiliary state under the same acyclic promise.

## H — Complexity

Iterative reverse/middle finite O(n)/O(1); recursive reverse O(n) frames and may overflow. Floyd O(μ+λ) time/O(1). Middle cyclic rejection also terminates in O(μ+λ). Intersection O(m+n) time/O(1), not a promise for cyclic inputs. Diagnostic list snapshots allocate O(n) separately from these algorithms.

## I — Recognition

Direction changes need saved successors; midpoint/cycle deterministic successors suggest fast/slow. “Intersection” in a linked structure means shared object identity, unlike set intersection of values. Read whether cycles are allowed before selecting a terminating algorithm.

## J — Common mistakes

Do not lose next, omit recursive tail cut, compare values for cycle/intersection, compare initial equal slow/fast before any move, return the first meeting as entry, or call recursive reversal constant-space. Always keep upper/lower middle choices distinct.

## K — Practice

[206. Reverse Linked List](https://leetcode.com/problems/reverse-linked-list/) (reported Easy), [876. Middle of the Linked List](https://leetcode.com/problems/middle-of-the-linked-list/) (Easy), [141. Linked List Cycle](https://leetcode.com/problems/linked-list-cycle/) (Easy), [142. Linked List Cycle II](https://leetcode.com/problems/linked-list-cycle-ii/) (Medium), [160. Intersection of Two Linked Lists](https://leetcode.com/problems/intersection-of-two-linked-lists/) (Easy). Official metadata/access unverified. Must Do all;20–35 minutes; Not Started.

## L — Worked task

Local160 two lists may both contain value8 but still have no shared node. The fixture attaches the very same suffix object for a true intersection and compares returned references. Local206 returns original tail identity, not merely a new list of reversed values. These identity assertions are part of the independent tests.

## M — Exercises

1. Reverse by both forms and compare exact node order; test finite middles and all short cyclic entry targets.
2. Compare head-switch intersection with a visited-identity oracle, including identical values on disjoint nodes. [Answers](../SOLUTIONS.md).

## N — Interview checks

Why save next? Reversal overwrites the route to unread nodes. Why identity? Topology is repeated/shared objects. Why two Floyd phases? Meeting offset differs from entry. Why head switching? Both walk equal combined path lengths.

## O — Revision and references

Trace links, then pointer positions; separate finite and cyclic domains. CP Floyd and JDK identity sources retrieved2026-12-09; [receipts](../../research/source-checks.json). Code/proofs original.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [206. Reverse Linked List](https://leetcode.com/problems/reverse-linked-list/) | Easy | Recursion, Linked List | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#206) | Not Started |
| [160. Intersection of Two Linked Lists](https://leetcode.com/problems/intersection-of-two-linked-lists/) | Easy | Hash Table, Linked List, Two Pointers | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#160) | Not Started |
| [21. Merge Two Sorted Lists](https://leetcode.com/problems/merge-two-sorted-lists/) | Easy | Recursion, Linked List | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#21) | Not Started |

[Previous lesson](../01-node-structures/README.md) · [Next lesson](../03-sorted-merges/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
