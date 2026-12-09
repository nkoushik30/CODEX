# Reconstruction from preorder/inorder or postorder/inorder with unique values

## A — Purpose and contract

Accept two equal-length int arrays containing the same DISTINCT values. Return a freshly allocated binary tree matching preorder+inorder or postorder+inorder. Empty arrays return null. Duplicate values, different sets, lengths or inconsistent orderings reject; arrays are unchanged. Distinctness is essential to the stated uniqueness guarantee, although a null-marked codec can support duplicate payloads.

## B — Invariant and correctness

Preorder visits root then left/right; inorder identifies the point where traversal returns from a node's left side. The stack holds ancestors whose inorder completion is pending. If top is not the next inorder value, the next preorder node starts/continues its left subtree. Otherwise pop every completed inorder ancestor and attach the next node as the last popped ancestor's right child. Postorder scanned backward is root/right/left, so reverse inorder and swap child roles. Final stack/cursor exhaustion verifies all obligations.

## C — Model

```text
preorder [1,2,3], inorder [2,1,3] -> root1,left2,right3
postorder[2,3,1] read backward   -> root1,right3,left2
inorder direction: forward for preorder; backward for reversed postorder
```

## D — Steps

Validate length, build unique inorder value→position map and mark every traversal value once to validate set equality. Create the first root in the selected traversal direction. For each next value, compare stack top with current inorder token: attach on the first side if unequal; otherwise pop matching ancestors and advance the inorder cursor, then attach on the second side. Push the new node. After all values, pop remaining inorder matches; reject leftover stack or cursor.

## E — Complete Java

[TreeCodec.java](../examples/TreeCodec.java):fromPreorderInorder,fromPostorderInorder,reconstruct. [TreeCodecChecks.java](../tests/TreeCodecChecks.java) generates independent proper trees, extracts all three orders, reconstructs both variants and compares a separate null-marked serialization. Adapters[105](../leetcode-solutions/105/Solution.java),[106](../leetcode-solutions/106/Solution.java).

## F — Normal and boundary dry runs

Normal pre[1,2,3]/in[2,1,3]:root1/top1 differs from next inorder2,attach2left. Next token3:top2matches2,pop;top1matches1,pop;attach3right of last popped1. Final pop3 consumes inorder,tree complete. Post[2,3,1]read backward starts1;next3attachesright while cursor expects3;then pop3/1 and attach2left;finish identically.

Boundary pre[1,2]/in[1,2] pops1before attaching2right; in[2,1] instead attaches2left. Both have the same preorder but different inorder. Empty arrays return null. Pre[1,2,3]/in[3,1,2] has equal sets but cannot finish the stack/cursor consistently,so rejects. Duplicate[1,1]inputs reject rather than guessing identities.20000-node right-chain arrays reconstruct iteratively.

## G — Approaches

Recursive range-splitting with an inorder position map is another O(n)expected algorithm, but its call depth can be linear. Linear searching each subtree's root in inorder can become O(n²). This stack method shares the ordering logic without recursion. Preorder alone is insufficient unless shape/nulls or another domain rule such as BST ordering is supplied.

## H — Complexity

O(n)expected time for validation/maps and push-once/pop-once construction. O(n)validation/stack storage plus O(n)fresh nodes. Each while loop pop is charged to one earlier push. All values are compared directly,not by subtraction. The input arrays are not sorted or rewritten.

## I — Recognition

Two traversal sequences with known node identities can reconstruct shape. Ask which orders, whether values are unique and whether the input is guaranteed consistent. Reversing postorder changes visit order to root/right/left,which requires reversing inorder and swapping attachment sides too.

## J — Common mistakes

Do not use array indices as payload identities,ignore duplicate/set validation,pop only one completed ancestor,attach the second-side child to the current top instead of the LAST popped ancestor,or claim equal value sets guarantee consistent traversal order. Do not reuse recursive code for unbounded depth without a policy.

## K — Practice

Must Do[105.Preorder/Inorder Construction](https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/),[106.Inorder/Postorder Construction](https://leetcode.com/problems/construct-binary-tree-from-inorder-and-postorder-traversal/),reportedMedium,40minutes each. Metadata/access unverified;Not Started.

## L — Worked task

105normal[1,2,3]/[2,1,3] demonstrates that the inorder cursor can consume multiple ancestors before one new right attachment.106uses the same core with opposite direction;keeping forward inorder while reading postorder backward would incorrectly build a mirror or fail validation.

## M — Exercises

1. Trace every stack/cursor/attachment for both normal variants and the two-node boundaries.
2. Generate trees independently, round-trip all traversals, preserve input arrays and reject invalid sets/orderings. [Answers](../CODEC_DP_SOLUTIONS.md#2-reconstruction).

## N — Interview checks

Why last popped? Its first-side subtree just completed,so the next traversal token begins its second-side subtree. Why unique values? Inorder matching would otherwise not identify a unique completion point. Why final drain? Every node must also be accounted for in inorder.

## O — Revision and references

Original codec/reconstruction suite passed30,025 focused assertions on Java17,including independent grammar and deep iterative cases. Code/proofs/oracles are original;shared references:[receipts](../../research/source-checks.json). No online acceptance claim.

[Chapter](../README.md) · [Exercises](../CODEC_DP_EXERCISES.md) · [Separate answers](../CODEC_DP_SOLUTIONS.md)
