# Singly, doubly and circular lists: nodes, sentinels, insertion and deletion

## A — Purpose and contract

A list separates payload from links; node identity is not payload equality. Standalone ListAlgorithms.Node exposes mutable int value/next for algorithms. ListStructures encapsulates its own private nodes to protect size/tail/sentinel invariants. Singly has a dummy predecessor and tail, doubly separate head/tail sentinels, circular a tail whose next is logical head. All int payloads valid; OptionalInt get/missing avoids sentinel-value collisions. Index insertion0..size/removal0..size−1 reject invalid bounds; get invalid returns empty.

## B — Invariant and correctness

Singly: dummy.next begins exactly size nodes, tail is last or dummy when empty, tail.next=null. Insert links new.next=previous.next before previous.next=new; delete bypasses removed, updates tail if needed and detaches it. Doubly: every adjacent pair satisfies node.next.previous=node, head.previous/tail.next null. Insert connects both neighbors to the new node; unlink reconnects both and detaches removed. Circular: empty tail=null,size0; otherwise tail.next=head and exactly size nodes return to head. Append inserts between tail/head then advances tail; removeFirst adjusts tail.next or empties a singleton. Dummy values are never counted as data.

## C — Model

```text
singly: D -> 1 -> 2 -> null (tail2)
doubly: H <-> 1 <-> 2 <-> T
circular: tail3 -> head1 -> 2 -> tail3
sentinels D/H/T are identities, not a reserved payload value
```

## D — Steps

Validate indices/counter growth before edits. Save neighbor links before overwriting. Use a dummy for uniform head deletion, a stored tail for constant-time append, and nearest-end lookup for indexed doubly operations. Circular traversal must be bounded by size/return-to-head, never wait for null. rotateForward changes which node is tail using floorMod, including negative amounts; it does not relink the cycle.

## E — Complete Java

[ListStructures.java](../examples/ListStructures.java): Singly,Doubly,Circular; [ListAlgorithms.java](../examples/ListAlgorithms.java): public algorithm Node and finite diagnostic traversals. [ListStructureChecks.java](../tests/ListStructureChecks.java) compares arbitrary edits/gets/rotations with ArrayList/Collections.rotate and verifies bidirectional links. Source snapshots of JDK LinkedList confirm indexed traversal cost, not a promise that its null-ended internal design matches our sentinels.

## F — Normal and boundary dry runs

Singly normal append2,insert0→[1,2],append3→[1,2,3],remove1→[1,3],tail3. Tricky deleting the sole node returns size0,dummy.next=null,tail=dummy; invalid insert/remove leaves unchanged, invalid get empty even though−1/MIN can be valid values.

Doubly normal H↔1↔2↔T, insert3 at1 gives H↔1↔3↔2↔T; deleting3 reconnects1/2 in both directions. Tricky empty insert0 creates both endpoint links; backward order is reverse forward, not an independent chain.

Circular normal[1,2,3],rotateForward1 advances tail3→1,view[2,3,1]. Tricky rotate−1 uses floorMod(−1,3)=2 and view[3,1,2] from the original; remove sole node clears tail and detaches its self link. Empty rotation safely skips modulo0.

## G — Approaches

Arrays provide O(1) indexed access but may shift on insertion/deletion. Linked lists allow O(1) edits only once the needed node/predecessor is known; finding it costs traversal. Singly saves backward pointers, doubly supports backward navigation, circular suits cyclic scheduling. Sentinels simplify cases at a small constant node cost.

## H — Complexity

Retained nodes O(n). Singly head edit/tail append O(1), general indexed lookup/edit O(index+1); removing tail needs predecessor traversal. Doubly index lookup O(min(index+1,n−index)), link edit O(1). Circular append/removeFirst O(1), rotation O(floorMod(amount,n))≤O(n), snapshots O(n) time/space. Diagnostic public nodes/values traversals also allocate identity/output state and are not part of core constant-workspace algorithms.

## I — Recognition

Frequent known-position edits suggest links; frequent arbitrary indexing suggests arrays. Cyclic scheduling needs an explicit traversal stop. A sentinel is a structural node that can carry any unused payload, not a valid-data marker such as0/−1.

## J — Common mistakes

Do not lose the old successor during insertion, forget tail reset on last removal, update only one doubly direction, loop circular until null, count sentinels in size, or call indexed linked deletion universally O(1). Encapsulation prevents callers silently breaking private invariants.

## K — Practice

[707. Design Linked List](https://leetcode.com/problems/design-linked-list/) (reported Medium), [203. Remove Linked List Elements](https://leetcode.com/problems/remove-linked-list-elements/) (Easy), plus original circular/doubly tasks. Official metadata/access unverified. Must Do707, Recommended203;40/25 minutes; Not Started.707 conventional−1/ignored-index policies are adapter translations, not this stronger OptionalInt/exception API.

## L — Worked task

Local707 sequence addAtHead1,addAtTail3,addAtIndex1,2 yields[1,2,3]; get1→2,deleteAtIndex1 leaves[1,3],get1→3. The adapter maps invalid get to−1, ignores out-of-range edits and clamps negative insertion to head; the underlying educational structure retains explicit validation/absence distinctions.

## M — Exercises

1. Implement and model-test indexed singly/doubly edits/gets with empty/single/tail cases.
2. Implement circular append/remove/rotation, verify exact cycle length and explain sentinel/identity versus payload. [Answers](../SOLUTIONS.md).

## N — Interview checks

When is deletion O(1)? When the required node and predecessor links are known. Why dummy? Uniform predecessor even for head. Why two doubly writes? Both directions must agree. Why not null loop circular? A valid nonempty cycle never terminates at null.

## O — Revision and references

Draw links before mutation and state ownership/size/tail invariants. OpenJDK17 LinkedList reference retrieved2026-12-09; [receipt](../../research/source-checks.json). These int/sentinel implementations and proofs are original.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [203. Remove Linked List Elements](https://leetcode.com/problems/remove-linked-list-elements/) | Easy | Recursion, Linked List | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#203) | Not Started |
| [707. Design Linked List](https://leetcode.com/problems/design-linked-list/) | Medium | Design, Linked List | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#707) | Not Started |
| [21. Merge Two Sorted Lists](https://leetcode.com/problems/merge-two-sorted-lists/) | Easy | Recursion, Linked List | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#21) | Not Started |

[Previous lesson](../../09-recursion-divide-conquer/06-iteration-stack/README.md) · [Next lesson](../02-reversal-cycles/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
