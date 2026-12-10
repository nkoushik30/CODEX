# Stack overflow, loop conversion and explicit return-frame simulation

## A — Purpose and contract

A long recursive chain can exhaust the JVM thread stack; exact depth depends on settings/methods/platform and no universal threshold is promised. Converting control to iteration may use an accumulator or an explicit heap-backed stack. It avoids recursive call depth but does not erase necessary pending state, BigInteger/output memory or algorithm work. We do not deliberately crash the validation VM to guess a stack limit.

## B — Invariant and correctness

Tail/accumulator factorial converts to a loop by preserving accumulated*remaining! and updating the two variables; linear sum similarly carries its prefix total. For a multi-child sum, a SumFrame(low,high,expanded) encodes the continuation: unexpanded nonleaf pushes a combine frame, right child then left child so LIFO executes left first. Leaves push returned values. Expanded frame pops right/left results and pushes their sum. This simulates the same recursive evaluation order and induction contract. A balanced range tree limits simultaneous pending frames/results to O(log n).

## C — Model

```text
recursive: call left -> call right -> combine return
explicit: push COMBINE, RIGHT, LEFT; pop LEFT first
returned stack before combine: [right result, left result, ...]
heap-backed control stack != JVM recursive call stack
```

## D — Steps

First identify what must survive a child call: bounds, phase and returned partial values. Encode it explicitly, preserve push order, handle empty/single leaves, then combine only after both results exist. Simple tail updates need only loop variables; multiple children need a program-counter/phase representation. Test equivalent semantics on shallow inputs and use nonrecursive/balanced methods for deep cases.

## E — Complete Java

[RecursionLab.java](../examples/RecursionLab.java): factorialIterative,sumIterative,reverseUnitsIterative,sumWithFrames/SumFrame,divideSum. [RecursionChecks.java](../tests/RecursionChecks.java) compares explicit and recursive shallow results and safely tests20,000-element iterative/balanced sums plus long iterative reverse. The test does not assert one environment-specific recursive failure depth.

## F — Normal and boundary dry runs

Normal values[3,−2,4]: root pushes combine(0,3),right(1,3),left(0,1). Left returns3. Right pushes its combine and leaves−2 then4; combine pops4/−2→2. Root pops2/3→5. This matches balanced recursive order with7 frame-processing steps (5 logical calls+2 combines).

Tricky empty frame pushes one returned0, no child; singleton returns its value. A20,000-element all1 array sums20,000 with sumWithFrames/divideSum/loop without linear recursion depth. Factorial loop n0 returns1; iteration cannot prevent enormous exact-number/output allocations from exhausting memory.

## G — Approaches

A simple chain can often become O(1) control-state iteration. Explicit stack preserves more complex DFS/postorder state and usually uses O(height) memory, merely moving it to heap-backed structures. Memoization solves repeated-work problems, not call-depth by itself. Increasing JVM stack size is a runtime tradeoff, not a substitute for bounded algorithm resources.

## H — Complexity

sumWithFrames O(n) total work/O(log n) simultaneously retained frames/results for balanced ranges; it creates O(n) frame objects over time, distinct from live space. JVM call depth O(1) for the simulation. divideSum also logarithmic recursive depth; linear functional/accumulator sums O(n) depth. Iterative reverse O(n) output and O(1) control; factorial loop has O(1) control references but growing numeric storage/bit work.

## I — Recognition

Deep linear paths, postorder traversals, backtracking continuations and recursion disallowed by task rules suggest explicit stacks. Choose a phase frame when results must be combined after children; a simple node stack alone may not reproduce return semantics.

## J — Common mistakes

Do not push left then right expecting left-first LIFO execution, pop results before children, call every iterative version O(1) total memory, rely on StackOverflowError as a normal exit, or infer a guaranteed maximum depth from one successful run. An explicit stack still needs an invariant.

## K — Practice

[94. Binary Tree Inorder Traversal](https://leetcode.com/problems/binary-tree-inorder-traversal/) (reported Easy), [145. Binary Tree Postorder Traversal](https://leetcode.com/problems/binary-tree-postorder-traversal/) (Easy), plus original explicit-frame range-sum exercise. Metadata/access unverified. Recommended,30 minutes each; Not Started. Detailed recursive/iterative tree sources already exist in Chapter13 with their own node contracts.

## L — Worked task

A naive stack containing only[low,high) loses the “combine after both children” continuation. Adding expanded and a return stack recreates it explicitly, as the normal trace shows. Tree postorder uses an analogous visited/phase rule, while tail factorial can discard continuations entirely because it carries the accumulated answer.

## M — Exercises

1. Simulate balanced range sums with explicit phases/returns and compare recursive/loop results, including empty/signed/extreme arrays.
2. Convert accumulator factorial/unit reverse to loops, then state control versus output/numeric memory separately and test deep safe alternatives. [Answers](../SOLUTIONS.md).

## N — Interview checks

What does a frame remember? Resume phase, parameters and pending results. Why reverse push order? LIFO. Does iteration remove all memory? No, it represents needed state differently. Can a larger stack guarantee all depths? Finite resources cannot support unbounded pending calls.

## O — Revision and references

Write continuation state before converting code. OpenJDK17 StackOverflowError reference and actual compiled bytecode are linked in [research](../../research/source-checks.json); diagrams/proofs/code original. [Limits](../../REFERENCES.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [344. Reverse String](https://leetcode.com/problems/reverse-string/) | Easy | Two Pointers, String | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#344) | Not Started |

[Previous lesson](../05-divide-conquer/README.md) · [Next lesson](../../10-linked-lists/01-node-structures/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
