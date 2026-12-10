# Nth removal, K-group reversal, restored palindrome, rotation and reorder

## A — Purpose and contract

These methods rearrange existing nodes of a trusted finite acyclic list. removeNth rejects invalid n before changing links and detaches the removed node. reverseKGroup reverses only full positive-sized groups. Palindrome temporarily reverses a half then restores every link even after mismatch. rotateRight takes nonnegative long amount; reorder produces first,last,second,second-last... in place. Values and surviving node identities are preserved.

## B — Invariant and correctness

Nth removal advances fast n links from dummy; moving fast/slow together until fast.next=null leaves slow immediately before the nth-from-end node. A dummy unifies head removal. K-group finds kth before any change; if absent the incomplete suffix remains untouched. Reverse a complete group with previous initialized to the after-group node, reconnect its predecessor to kth, then move predecessor to old first. Palindrome compares corresponding halves after reversing second; reversing again restores its original identity order. Rotation closes one temporary cycle and cuts after length−k−1, preserving all nodes once. Reorder cuts/reverses second half then weaves one from each, with the first half possibly one node longer.

## C — Model

```text
K2: 1->2->3->4->5 ->2->1->4->3->5
rotate2: 1->2->3->4->5 ->4->5->1->2->3
reorder: 1->2->3->4->5 ->1->5->2->4->3
```

## D — Steps

Validate n/k/rotation before edits. Save successors during every relink. Use lower middle for splitting (contrast public upper middle). RemoveNth completes its gap validation before touching source. Palindrome accumulates mismatch without early return so restoration always runs normally. Rotation reduces amount modulo length before closing/cutting the cycle. Reorder cuts halves before weaving to avoid accidental back cycles.

## E — Complete Java

[ListAlgorithms.java](../examples/ListAlgorithms.java): removeNthFromEnd,reverseKGroup,palindromeRestoring,rotateRight,reorder and lowerMiddle/reverse. [ListAlgorithmChecks.java](../tests/ListAlgorithmChecks.java) compares exact reference-node arrays against independent index permutations and verifies restored identity order, removal detach and no mutation on invalid n. No method needs a new payload list.

## F — Normal and boundary dry runs

Nth normal1..5,n2 skips node4→[1,2,3,5],removed4.next=null. Tricky n5 removes head via dummy; n6 throws with original links unchanged, n0 rejects.

K normal1..5,k2→[2,1,4,3,5]. Tricky k3→[3,2,1,4,5] (last2 unchanged); k>n leaves all untouched,k1identity,nonpositive rejects.

Palindrome normal1,2,3,2,1 reverses2,1→1,2, compares two outer pairs, restores1,2,3,2,1. Tricky1,2,3,4 returnsfalse but still restores3→4 in the second half; empty/single true unchanged.

Rotate normal1..5,k2 closes5→1, cuts after3, returns4. Tricky k7 reduces2, Long.MAX_VALUE%5=2 too; k0 preserveshead, empty/single unchanged, negative rejects.

Reorder normal1..5 cuts1,2,3 and4,5; reverse5,4; weave1,5,2,4,3. Tricky even1..4→1,4,2,3; empty/single require no work.

## G — Approaches

Array-of-node references gives simple independent rearrangement oracles but O(n) memory. Pointer methods achieve O(1) workspace with stronger invariants. Stack-based palindrome O(n) memory can avoid temporary mutation; our method restores normal-completion input and requires exclusive structural ownership during the check. Rebuilding nodes loses identity and is a different output contract.

## H — Complexity

All core methods O(n) time/O(1) auxiliary storage; reverseK scans/reverses each complete node only a constant number of times, even if k is large. Rotation count/amount are long, no huge-step loop after modulo. Palindrome uses two reversals plus comparisons, still linear. Diagnostic snapshots in tests cost O(n), not part of these core bounds.

## I — Recognition

End-relative deletion suggests a fixed gap; whole-group reversal suggests prechecking kth and preserving partial tail; symmetric list equality suggests half reversal; cyclic shift suggests temporary ring; alternating ends suggests split/reverse/weave.

## J — Common mistakes

Do not mutate before validating n, reverse an incomplete K tail accidentally, omit connecting to after-group, return early on palindrome mismatch, forget breaking the rotation cycle, or weave uncut halves. Lower/upper middle must match the exact split proof.

## K — Practice

[19. Remove Nth Node From End of List](https://leetcode.com/problems/remove-nth-node-from-end-of-list/) (reported Medium), [25. Reverse Nodes in k-Group](https://leetcode.com/problems/reverse-nodes-in-k-group/) (Hard), [234. Palindrome Linked List](https://leetcode.com/problems/palindrome-linked-list/) (Easy), [61. Rotate List](https://leetcode.com/problems/rotate-list/) (Medium), [143. Reorder List](https://leetcode.com/problems/reorder-list/) (Medium). Official metadata/access unverified. Must Do all;25–50 minutes; Not Started.

## L — Worked task

Local25 summary1→2→3→4→5,k3 returns3→2→1→4→5. Finding no third node in the final group stops before changing4/5. Local234 restoration is an additional useful API guarantee beyond merely returning true/false: tests compare the same original node sequence after both successful and failed comparisons.

## M — Exercises

1. Compare all transformations with identity-array permutations, including invalid/empty/incomplete cases.
2. Verify exact palindrome restoration and prove every temporary cycle/split is repaired before normal return. [Answers](../SOLUTIONS.md).

## N — Interview checks

Why kth before reversal? Avoid half-edited incomplete groups. Why dummy gap? Head removal becomes ordinary predecessor edit. Why not early palindrome return? It must restore links. Why modulo first? Bound rotation work by n rather than amount.

## O — Revision and references

Draw before/after links and retain overwritten successors. Code/proofs original; [Floyd/link references](../../research/source-checks.json) retrieved2026-12-09 support related Java/identity assumptions. [Research limits](../../REFERENCES.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [19. Remove Nth Node From End of List](https://leetcode.com/problems/remove-nth-node-from-end-of-list/) | Medium | Linked List, Two Pointers | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#19) | Not Started |
| [143. Reorder List](https://leetcode.com/problems/reorder-list/) | Medium | Stack, Recursion, Linked List, Two Pointers | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#143) | Not Started |
| [25. Reverse Nodes in k-Group](https://leetcode.com/problems/reverse-nodes-in-k-group/) | Hard | Recursion, Linked List | Advanced | 65 min | [Three prompts](../../PRACTICE_HINTS.md#25) | Not Started |
| [61. Rotate List](https://leetcode.com/problems/rotate-list/) | Medium | Linked List, Two Pointers | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#61) | Not Started |
| [234. Palindrome Linked List](https://leetcode.com/problems/palindrome-linked-list/) | Easy | Stack, Recursion, Linked List, Two Pointers | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#234) | Not Started |
| [92. Reverse Linked List II](https://leetcode.com/problems/reverse-linked-list-ii/) | Medium | Linked List | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#92) | Not Started |

[Previous lesson](../03-sorted-merges/README.md) · [Next lesson](../05-topology-copies/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
