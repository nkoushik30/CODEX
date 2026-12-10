# Monotonic queues: expiry at the front, dominance at the back

## A — Purpose and contract

For an int[] and1≤window≤n,return maximum/minimum for each full fixed window without changing input. Empty arrays admit no valid positive window in this API. Reuse the complete canonical WindowApplications.windowMax/windowMin implementation from Chapter05;the deque stores indices,not values,so expiration and duplicates are unambiguous.

## B — Invariant and correctness

Deque indices increase from front to back and remain within the current window. For maxima,values strictly decrease:before appending right,pop back values≤current because the newer index is at least as large and expires later. Such dominated indices can never improve any future window containing them. Expire front indices≤right−window. Every remaining eligible candidate is no larger than the front,so front supplies the maximum. Reverse the inequality for minimum.

## C — Model

```text
window [left..right]
front: oldest eligible candidate, also maximum
back: newest; remove dominated <= incoming value
expiry removes front; dominance removes back; append at back
```

A monotonic deque differs from the previous stack:sliding windows additionally remove expired candidates from the opposite end.

## D — Steps

At each right,first discard expired front indices;then remove dominated back indices;append right;once right≥window−1emit value at front. For minima pop≥current. Indices preserve which duplicate occurrence remains. The later equal candidate subsumes the older one because it remains eligible longer.

## E — Complete Java

[Canonical WindowApplications.java](../../05-sliding-window/examples/WindowApplications.java):windowMax/windowMin/private extrema. [WindowChecks.java](../../05-sliding-window/tests/WindowChecks.java) independently rescans every window. [Detailed shared lesson](../../05-sliding-window/05-monotonic-deque/README.md),[239 adapter](../../05-sliding-window/leetcode-solutions/239/Solution.java). Sources remain canonical rather than duplicated under a second chapter.

## F — Normal and boundary dry runs

Normal values[1,3,−1,−3,5,3,6,7],window3:maxima[3,3,5,5,6,7],minima[−1,−3,−3,−3,3,3]. At right4,value5removes back−3/−1and the expired old3alreadyleft;newfront4produces5. At right6,value6dominates5and3,front6produces6.

Boundary[2,2,2],window2:at each equal arrival remove the older equal back;newer index remains eligible longer,result[2,2]for both extrema. window1returns every input value;window=nreturns one global extremum. window0 or>nrejects rather than manufacturing an empty answer.

## G — Approaches

Direct scan isO(nw),useful as an oracle. A balanced multiset can maintain counts inO(log w)per insertion/removal. A heap with lazy expiration may retain many stale entries unless carefully cleaned,so its memory bound needs analysis. A monotonic deque exploits dominance to achieveO(n)time andO(w)candidate storage.

## H — Complexity

O(n)time:each index appends once,pops at most once from front OR back. O(w)auxiliary candidate storage andO(n−w+1)output. One step can remove many candidates;the bound is amortized across the run. Equal-value removal does not discard the answer because the new equal index covers all future windows where the old could matter.

## I — Recognition

“Maximum/minimum over every fixed sliding window” combines chronological expiration and value dominance. If you need the median or arbitrary rank,one monotonic deque does not retain enough information;an ordered multiset/rank structure may be required.

## J — Common mistakes

Do not store only values then expire the wrong duplicate,forget expiry,pop the wrong inequality,emit before the window is full,or confuse output size with window size. A stack alone cannot efficiently expire the oldest candidate while also deleting dominated newest candidates.

## K — Practice

Must Do[239. Sliding Window Maximum](https://leetcode.com/problems/sliding-window-maximum/) (reported Hard,45min),shared with Chapter05. Original min-window and all-equal exercises. Metadata/access unverified;Not Started. Reuse the same learner problem record instead of counting duplicate chapter mappings as unique problems.

## L — Worked task

For[1,3,−1],window3,the front candidate is index1,value3,even though the newest value is−1. The deque is not the window contents:it omits1because3dominates it. When index1eventually expires,its removal exposes the next undominated eligible candidate.

## M — Exercises

1. Trace both index/value deque views on the normal example.
2. Prove why keeping only the newer equal candidate is safe and explain window1/n boundaries. [Answers](../SOLUTIONS.md#4-monotonic-windows).

## N — Interview checks

Why front maximum? Decreasing candidate values plus no lost better eligible index. Why O(w)storage? Every stored index is within the last wpositions. Why both ends? Age expires the front while domination invalidates the back. Why not count239twice? It is one unique problem reused in two instructional contexts.

## O — Revision and references

Pinned CP-Algorithms minimum-stack/queue article and OpenJDK ArrayDeque sources were retrieved/read;[receipts](../../research/source-checks.json). The shared implementation/proof/oracle are original. Final ledger links both instructional contexts without copying or overcounting coverage.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [225. Implement Stack using Queues](https://leetcode.com/problems/implement-stack-using-queues/) | Easy | Stack, Design, Queue | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#225) | Not Started |
| [232. Implement Queue using Stacks](https://leetcode.com/problems/implement-queue-using-stacks/) | Easy | Stack, Design, Queue | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#232) | Not Started |
| [641. Design Circular Deque](https://leetcode.com/problems/design-circular-deque) | Medium | Design, Queue, Array, Linked List | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#641) | Not Started |

[Previous lesson](../03-priority-stream-scheduling/README.md) · [Next lesson](../05-breadth-first-frontiers/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
