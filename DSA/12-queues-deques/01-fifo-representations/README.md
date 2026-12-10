# FIFO queues: shifting arrays, linked ends and circular reuse

## A — Purpose and contract

A FIFO queue removes the oldest live insertion. offer adds at the rear; poll removes the front; peek observes the front. Linear and RingDeque have explicit nonnegative capacity and reject full offers with false without changes. Empty poll/peek return OptionalInt.empty, preserving every int payload. Linked has no configured capacity, but checks int size growth and allocates nodes. All examples are single-threaded.

## B — Invariant and correctness

Linear keeps the live FIFO sequence in data[0,size); enqueue appends, dequeue shifts remaining values one slot left. Linked keeps head=oldest,tail=newest and tail.next=null; empty requires both endpoints null. RingDeque keeps the logical sequence at data[(head+i)%capacity] for0≤i<size, with0≤size≤capacity. Advancing head after a removal changes physical placement without changing the order of remaining logical entries. Explicit size distinguishes full and empty even when head/tail positions coincide.

## C — Model

```text
capacity3, after enqueue1,2 then dequeue1:
physical [old1, 2, unused], head=1,size=1
append3 -> index2; append4 -> index0
physical [4, 2, 3], logical front->rear [2,3,4]
linked: head -> 2 -> 3 -> 4 <- tail; tail.next=null
```

## D — Steps

Linear checks full, writes data[size],increments; poll checks empty,saves data0,decrements,shifts live suffix. Linked offer links a fresh node after tail,or sets head for the first node; poll advances head and also clears tail when the last entry leaves. Circular enqueue writes index(size), then increments. Circular dequeue reads head,advances modulo capacity and decrements. All capacity0 operations return before modulo, avoiding division by zero; head+offset uses long before modulo to avoid int addition overflow.

## E — Complete Java

[QueueStructures.java](../examples/QueueStructures.java): Linear,Linked,RingDeque. [QueueChecks.java](../tests/QueueChecks.java) compares bounded queues with ArrayList models for capacity0..9, tests wraparound/full/empty transitions and checks linked singleton-to-empty-to-singleton reset. Adapter[622](../leetcode-solutions/622/MyCircularQueue.java) exposes the conventional circular queue API.

## F — Normal and boundary dry runs

Normal capacity3:offer1,offer2 gives logical[1,2];poll→1 leaves[2];offer3,offer4 gives[2,3,4] despite physical[4,2,3]. Three polls return2,3,4. Linear returns the same values by shifting; Linked returns them by advancing head.

Boundary capacity1:offerMIN→true,offer9→false,peekMIN,pollMIN,nextpoll empty. Ring head wraps to0 after the one removal. Capacity0 is both empty and full:offers fail,polls empty,and no modulo is evaluated. Linked offerMAX,pollMAX empties BOTH head/tail; next offerMIN must become both endpoints rather than attaching to a stale tail.

## G — Approaches

A shifting array is simple but O(n) per dequeue. A linear array that only advances a front index without wrapping/compacting eventually wastes available cells. A ring reuses freed positions in O(1), with fixed capacity/backpressure. A linked queue avoids a fixed storage limit but allocates nodes. ArrayDeque provides a resizable ring with amortized end operations and forbids null. These choices implement one FIFO contract with different cost/storage policies.

## H — Complexity

Linear offer/peek O(1),poll O(n) due to shifting,capacity initialization/storageO(capacity). Linked operations O(1) structural work/O(n) live nodes; allocations/GC are separate runtime effects. Fixed RingDeque operations worst-case O(1),storage/initializationO(capacity). Primitive stale array cells outside the live sequence retain no object references. Generic object rings should clear removed slots to avoid retention.

## I — Recognition

Oldest-waiting work, request buffers, level frontiers and stream event order suggest FIFO. An explicit capacity expresses a full condition useful for backpressure; an unbounded-interface queue still needs a policy for real resource limits. Do not infer a queue implementation's semantics solely from its container class name.

## J — Common mistakes

Do not overwrite unread full cells, confuse head==tail with emptiness without another discriminator, compute modulo0, retain linked tail after removing the last node, reserve−1 as an undocumented core sentinel, or promise constant dequeue while shifting. Ring index arithmetic must follow logical offsets, not physical sorted positions.

## K — Practice

Must Do[622. Design Circular Queue](https://leetcode.com/problems/design-circular-queue/) (reported Medium,35min). Original exercises compare shifting/linked/ring behavior under one operation trace. Metadata/access unverified; learner status Not Started.

## L — Worked task

622capacity2,enQueue1,enQueue2,enQueue3→true,true,false;deQueue→true removes1;enQueue3→true reuses index0;Front=2,Rear=3,isFull=true. Its conventional−1 empty observation follows that judge's nonnegative-value domain; the complete core uses OptionalInt for every int payload.

## M — Exercises

1. Trace physical cells,head,size and logical sequence through capacity3 wraparound.
2. Prove correct linked tail reset and explain capacity0 being both empty/full. [Answers](../SOLUTIONS.md#1-fifo-representations).

## N — Interview checks

Why explicit size? Distinguishes full/empty and permits all capacity cells. Why not shift in a ring? Logical head movement already preserves order. Why may a linked queue still fail to grow? Real allocation and finite size counters. What differs from LIFO? FIFO removes the earliest surviving insertion.

## O — Revision and references

Reconstruct logical-index and endpoint invariants. Pinned OpenJDK ArrayDeque/LinkedList source/docs were retrieved/read; [receipts](../../research/source-checks.json). Teaching queues and independent models are original. Exact JDK growth factors are implementation details, not part of this fixed-ring contract.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [622. Design Circular Queue](https://leetcode.com/problems/design-circular-queue) | Medium | Design, Queue, Array, Linked List | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#622) | Not Started |
| [225. Implement Stack using Queues](https://leetcode.com/problems/implement-stack-using-queues/) | Easy | Stack, Design, Queue | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#225) | Not Started |
| [232. Implement Queue using Stacks](https://leetcode.com/problems/implement-queue-using-stacks/) | Easy | Stack, Design, Queue | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#232) | Not Started |

[Previous lesson](../../11-stacks/06-simulations-decoding/README.md) · [Next lesson](../02-deques-adapters/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
