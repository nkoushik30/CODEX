# Fast/slow pointers: middle and Floyd cycle entry

## A — Pointer identity, not equal payloads

A singly linked path may end at null or enter a cycle. Fast advances two links while slow advances one. On an acyclic path, slow is the middle when fast reaches the end. On a cyclic path, their relative position changes by one per round, guaranteeing a meeting. A second phase finds the cycle entry using O(1) additional state.

The source Node has an int payload and next pointer; repeated payload values do not imply a cycle. Empty middle/entry return null. For even finite length middle returns the upper (second) middle. middleAcyclic detects cycles and throws rather than looping forever. No method changes links.

## B — Proof

After t rounds slow has moved t links and fast2t. A finite path of n nodes stops with slow at index floor(n/2), giving the upper middle. If a cycle exists with tail length μ and cycle length λ, once both pointers enter it their relative offset advances1 modulo λ, so they meet within O(λ) more rounds. If fast reaches null, no reachable cycle exists.

At meeting time t>0,2t−t=t is divisible by λ. The meeting offset from cycle entry is (t−μ) mod λ, hence−μ mod λ. Reset one pointer to head and advance both by one; after μ steps head-pointer reaches entry and meeting-pointer advances to offset0. Before μ, head-pointer is outside the cycle so cannot meet it. This proves the first second-phase meeting is exactly the entry, including μ0. Node reference equality is required throughout.

## C — Diagram

```mermaid
flowchart LR
    A[head A] --> B[B]
    B --> C[entry C]
    C --> D[D]
    D --> E[E]
    E --> C
```

Here μ2, λ3. Shared payloads could all be0 without changing these identities.

## D — Steps

Initialize both at head. While fast and fast.next exist, advance slow once/fast twice, then compare identities. On meeting reset a separate fromHead pointer; move it and slow once until equal, return entry. If the loop terminates, return null. Middle uses the same guarded advance, returning slow on finite termination and rejecting a detected meeting.

## E — Complete Java

[FastSlowPointers.java](../examples/FastSlowPointers.java) includes Node, cycleEntry, middleAcyclic and normal/self-cycle main examples. [FastSlowChecks.java](../tests/FastSlowChecks.java) tests lengths1..80, every possible last-node cycle target, every finite middle, repeated payloads and empty input. The independent entry oracle records node identities in IdentityHashMap until the first repeat; it does not use fast/slow state.

## F — Two dry runs per algorithm

Middle normal A→B→C→D→E→null: initially slowA/fastA; round1 B/C; round2 C/E; fast.next null stops, returnC. Boundary even A→B→C→D: round1 B/C, round2 C/null, returnC (second middle). Empty returns null; singleton returns its head without a round. For a cycle, a meeting rejects rather than producing a fictitious finite middle.

Cycle normal A→B→C→D→E→C: round1 slowB/fastC; round2 C/E; round3 D/D meeting. μ2,λ3,t3. Reset fromHeadA with slowD; advance B/E then C/C, returnC. Notice the meeting D was not the entry C.

Tricky self-cycle A→A: first round A/A meets (comparison occurs after movement, not initially). Reset headA already equals slowA, returnA with zero second-phase moves. Finite A→B→null advances to B/null and returns no cycle. Repeated equal payloads on distinct finite nodes do not produce a reference meeting.

## G — Approaches

A visited identity set finds the first repeated node directly in O(μ+λ) time/O(μ+λ) space. Floyd uses O(1) extra references at the same asymptotic time. Marking/mutating nodes can break caller state. Counting finite nodes then traversing halfway uses two passes but still needs a cycle policy. Other speed ratios need their own entry-reset proof; the1:2 relationship is essential to this derivation.

## H — Complexity

Finite middle/absence detection O(n) time/O(1) space. Cycle detection plus entry O(μ+λ) time/O(1) space. middleAcyclic also terminates on a cycle after O(μ+λ) work by throwing. A set oracle uses linear memory but simpler reasoning; it is appropriate for testing. Recursion is not used, so long finite paths do not consume call-stack depth.

## I — Recognition

Linked-path cycle, repeated state under a deterministic successor function, and finite midpoint suggest fast/slow. Happy-number and duplicate-array applications need a precise finite functional-graph mapping and valid successor domain; do not apply pointer indexing to arbitrary values without proving it.

## J — Mistakes

Comparing pointers before the first move falsely reports every nonempty list cyclic. Guard fast.next before two-link access. Equal values are not equal nodes. Returning the first meeting node is not generally the entry. Even-middle tie policy must be stated. Resetting both pointers to head discards the useful cycle offset.

## K — Practice

[141. Linked List Cycle](https://leetcode.com/problems/linked-list-cycle/) (reported Easy), [142. Linked List Cycle II](https://leetcode.com/problems/linked-list-cycle-ii/) (Medium), [876. Middle of the Linked List](https://leetcode.com/problems/middle-of-the-linked-list/) (Easy), [287. Find the Duplicate Number](https://leetcode.com/problems/find-the-duplicate-number/) (Medium). Official metadata/access unverified. Must Do141/142/876, Recommended287;20/35/20/40 minutes; Not Started.287 needs a separate array-to-successor proof.

## L — Worked task

Local142 summary values[3,2,0,-4] with last.next pointing to the second node returns that node identity, not a fresh node containing2. Fast/slow first meets at the last node; resetting one pointer and advancing both gives the second node. A result containing equal value but different identity would be wrong.

## M — Exercises

1. Implement finite middle with an upper-even tie and a cycle rejection policy; test empty and singleton.
2. Implement cycle entry and compare every short tail/cycle shape with an identity-set oracle, including self-cycles and repeated payloads.

[Separate answers](../SOLUTIONS.md).

## N — Interview checks

**Why meeting?** Relative offset changes1 modulo λ. **Why entry after reset?** Meeting offset≡−μ mod λ. **Why identity?** A cycle is a repeated node, not a repeated payload. **Can another speed ratio use the same reset rule?** It requires new reasoning and may fail unchanged.

## O — Revision and reference

Derive the modular equations and trace both a nonentry meeting and a self-loop. CP Algorithms tortoise-and-hare reference at pinned revision9392ad98aabadd2bc2feab65b91881918dfe560e retrieved2026-12-09; [exact receipt](../../research/source-checks.json). Code/explanations and diagrams are original.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [141. Linked List Cycle](https://leetcode.com/problems/linked-list-cycle/) | Easy | Hash Table, Linked List, Two Pointers, Floyd Cycle Detection | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#141) | Not Started |
| [142. Linked List Cycle II](https://leetcode.com/problems/linked-list-cycle-ii/) | Medium | Hash Table, Linked List, Two Pointers, Floyd Cycle Detection | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#142) | Not Started |
| [287. Find the Duplicate Number](https://leetcode.com/problems/find-the-duplicate-number/) | Medium | Bit Manipulation, Array, Two Pointers, Binary Search, Floyd Cycle Detection, Pigeonhole Principle | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#287) | Not Started |
| [876. Middle of the Linked List](https://leetcode.com/problems/middle-of-the-linked-list/) | Easy | Linked List, Two Pointers | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#876) | Not Started |

[Previous lesson](../04-sorted-merging/README.md) · [Next lesson](../../05-sliding-window/01-fixed-variable/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
