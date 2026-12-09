# Traversal exercise solutions

Attempt [the traversal lesson exercises](README.md#detailed-traversal-lessons) before reading this file. The runnable source is [TraversalExercises.java](examples/TraversalExercises.java), tested by [TraversalExercisesChecks.java](tests/TraversalExercisesChecks.java).

## Preorder 1: values with depth

`preorderDepths` stores `(node,depth)` pending entries. Emit the current value/depth, then push right and left with depth+1. The stack invariant is the same as preorder, with the extra fact that each pending depth equals its distance from root. Time Θ(n), auxiliary stack O(h), returned output Θ(n). Empty input returns an empty list.

## Preorder 2: serialization with nulls

`serialize` appends value,left,right recursively, writing `#` for a null reference. For root 7 with only right child 8: `7,#,8,#,#`. The grammar `tree := # | value,tree,tree` determines a unique parse and therefore records shape. Without nulls, the same values may encode a left or right child. StringBuilder avoids repeated immutable concatenation; runtime is O(n + total digits), call stack O(h), output O(n + digits). This implementation is recursive and does not claim arbitrary-depth safety. Deserialization is a separate later lesson.

## Inorder 1: lazy iterator

`BstIterator` begins by pushing the root's left spine. Its top is the smallest unreported node. `next` pops that node and pushes the left spine of its right subtree. Each node enters/exits once: total Θ(n), per-call O(h) worst and O(1) amortized over full traversal; retained stack O(h). Exhaustion throws `NoSuchElementException`. The iterator works for any binary tree's inorder, but numeric sortedness requires a BST and no concurrent mutation.

## Inorder 2: strict BST validation

`strictBst` visits values through the iterator and rejects any value ≤ its predecessor. A strict BST has increasing inorder. Conversely, if the full inorder is strictly increasing, every value of a node's left subtree precedes and is less than the node; the right side is greater, proving the global invariant. Keep a nullable `Long` predecessor so Integer.MIN_VALUE is a valid first value. Θ(n) time, O(h) stack. This validates strict ordering only; equality-on-one-side policies need a different test.

## Postorder 1: subtree sizes

`subtreeSizes` computes size(null)=0 and size(node)=1+size(left)+size(right) after child recursion. Induction gives correct size at each node. Use `IdentityHashMap` because distinct nodes may carry equal integer values. Θ(n) time, O(h) stack, Θ(n) returned map. Null gives an empty map. Java list/map capacities bound practical n before int size overflow here.

## Postorder 2: expression evaluation

`Expression` distinguishes a literal from a binary operator. Evaluate both operands first, then apply the operator. `Math.addExact`, `subtractExact`, and `multiplyExact` reject overflow. Integer division truncates toward zero; reject zero denominators and Long.MIN_VALUE / -1 overflow explicitly. A malformed operator/operand is rejected in the constructor. Θ(n) evaluation time, O(h) stack; arithmetic is constant time for fixed-width longs. The literal expression 2+3, multiplied by 4, yields 20.

## Level order 1: sums

Capture the current queue size, sum exactly that many nodes using long, then append the sum. The sample gives `[1,5,15]`. Two Integer.MAX_VALUE children sum to 4294967294, proving why int is insufficient. Θ(n) time, O(w) queue, O(h) output sums (h counted in levels). For representable finite in-memory int-valued trees this accumulator is ample; no arbitrary-precision arithmetic is claimed.

## Level order 2: zigzag

Build ordinary levels, reverse lists at odd depths in place, and return them. Total reversed elements are at most n, so Θ(n) time, O(w) frontier, O(n) returned groups. `ArrayList.add(0,value)` at every insertion can produce quadratic shifting within a broad level; reversal avoids it. Empty root gives `[]` and a singleton remains unchanged.

## Regression scope

The script executes 25 exercise assertions, including null outputs, sparse serialization, iterator exhaustion, duplicate BST rejection, arithmetic failure and large level sums. Broader expression parsing, concurrent mutation and deserialization are outside these eight exercises.
