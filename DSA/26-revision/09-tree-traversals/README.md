# Tree traversal templates

## A — Purpose and contract

Retrieve the concept, its domain and proof before relying on a condensed template. Tree traversal templates is a reference for applying already taught methods, with full canonical lessons linked from the chapter.

## B — Key invariant / reasoning

An explicit stack represents suspended recursive work. Preorder’s LIFO push order ensures left is visited first. Inorder saves each ancestor until its left subtree finishes. Reversing root-right-left produces left-right-root when the topology is a proper tree. Shared children/cycles violate these templates’ contract.

## C — Visual reference

| Traversal | Visit order | Iterative state |
|---|---|---|
| Preorder | Node,left,right | Stack; push right before left |
| Inorder | Left,node,right | Stack current left spine |
| Postorder | Left,right,node | Reverse root-right-left, or explicit phases |
| Level order | Increasing edge depth | Queue, fixed current-level size |

## D — How to apply

State the contract, select a row/template, prove its hypothesis for the new input, manually trace the ordinary and boundary examples, then adapt the interface.

## E — Complete Java reference

[Complete Java source](../examples/RevisionTemplates.java). New templates are unexecuted; source comments state domains and ownership. [Full handbook](../../README.md) contains pattern-specific implementations.

## F — Two normal and boundary examples

For root2,left1,right3: preorder[2,1,3],inorder[1,2,3],postorder[1,3,2]. For root1 with right2: preorder[1,2],inorder[1,2],postorder[2,1]. Boundary:null root yields empty lists; a deep chain uses explicit stacks instead of JVM recursive frames.

## G — Approach comparison

Compare the straightforward scan/enumeration baseline with the chosen indexed or summarized approach. The table and invariant above identify the condition that permits the improvement.

## H — Complexity

Use the exact bounds in the linked canonical lesson and [complexity table](../03-complexity-tables/README.md). Separate preprocessing, per-operation, auxiliary/output/stack and arbitrary-precision costs.

## I — Recognition

Use this reference when its operation/constraint matches the current task. Verify assumptions rather than matching only a title.

## J — Failure modes

An explicit stack represents suspended recursive work. Preorder’s LIFO push order ensures left is visited first. Inorder saves each ancestor until its left subtree finishes. Reversing root-right-left produces left-right-root when the topology is a proper tree. Shared children/cycles violate these templates’ contract.

Manual derivations are not execution results. Do not assume an unsupported input domain.

## K — Practice

Use the relevant chapter practice list and the [400-problem index](../../PROBLEM_INDEX.md). All learner statuses remain Not Started; official metadata/access unverified unless a dated official receipt says otherwise.

## L — Worked response

A stack pops the most recently pushed item, so right would run first. Push right then left to visit left first. Traversals take O(n)time; output O(n), explicit stack O(height) for preorder/inorder, while the reversing postorder method stores O(n)output before reversing.

## M — Exercises

Exercise: explain why pushing left before right in preorder reverses the intended subtree order. [Separate answer](../SOLUTIONS.md#9-tree-traversals).

## N — Interview checks

Explain the invariant in one sentence, give a counterexample when a premise is removed, and state time, auxiliary/output and stack costs.

## O — Revision and references

Review after1,3,7,14,30days. These summaries accompany the full lessons, not replace their proofs. [Validation policy](../../VALIDATION_REPORT.md) records the testing waiver.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../08-sliding-window/README.md) · [Next lesson](../10-backtracking/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
