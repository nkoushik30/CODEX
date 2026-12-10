# Double-ended queues, a queue from two stacks and a stack from one queue

## A — Purpose and contract

A deque permits insertion/removal at both ends. RingDeque uses the same bounded/full/empty policies as the queue lesson. TwoStackQueue exposes FIFO using incoming/outgoing LIFO containers. OneQueueStack exposes LIFO using only addLast/removeFirst/peekFirst FIFO operations. Adapters translate empty OptionalInt to the conventional preconditions or sentinels of each judge.

## B — Invariant and correctness

Ring logical index0 is front,size−1rear. offerFirst moves head backward and writes;pollLast reads index(size−1) then reduces size. Two-stack abstract FIFO order is outgoing top→bottom followed by incoming bottom→top. Reversing incoming into outgoing is valid ONLY when outgoing is empty; it converts the entire newer suffix into correct oldest-first removal order. OneQueueStack maintains queue front=newest push: append new value then rotate exactly the former size, leaving that new value at front and preserving all older LIFO order behind it.

## C — Model

```text
TwoStackQueue (tops at left): outgoing [1,2], incoming [4,3]
abstract FIFO [1,2,3,4]; do not transfer until outgoing is empty

OneQueueStack front->rear [2,1], push3:
append -> [2,1,3]; rotate2times -> [3,2,1]
```

## D — Steps

Ring first-insert wraps head backward after checking full; last-remove obtains the old last index before decrement. Queue offer pushes incoming;peek/poll call prepare,which transfers all incoming only when outgoing is empty,then observe/remove outgoing top. Stack push saves old queue size,appends,and performs that many front-to-back rotations;pop removes front. Do not rotate by the new size,which would restore the old order.

## E — Complete Java

[QueueStructures.java](../examples/QueueStructures.java): RingDeque,TwoStackQueue,OneQueueStack. [QueueChecks.java](../tests/QueueChecks.java) uses ArrayList front/rear/last models and mixes peeks,failed operations and interleaved transfers. Isolated adapters[641](../leetcode-solutions/641/MyCircularDeque.java),[232](../leetcode-solutions/232/MyQueue.java),[225](../leetcode-solutions/225/MyStack.java).

## F — Normal and boundary dry runs

Deque normal capacity3:offerLast1,offerLast2,offerFirst3 gives[3,1,2];pollLast→2,pollFirst→3 leaves[1]. Boundary capacity1:offerFirstMIN succeeds,offerLast9 fails,pollLast returnsMIN,nextpollFirst empty; both ends refer to the single live value.

Two-stack normal offer1,offer2;peek transfers incoming[2,1] into outgoing[1,2],returns1;poll1;offer3 stays incoming[3];poll2 before transferring3;nextpoll3. Boundary offer1,poll1 empties both;peek empty;offer2/poll2 still works. One-queue normal push1,push2,push3 yields queue[3,2,1],pops3,2,1. Empty pop is absent; singleton pushMIN rotates0times and top/pop returnMIN.

## G — Approaches

Two-stack eager reversal on every offer makes insertion O(n); lazy transfer gives amortized O(1). A one-queue stack can make push O(n)/pop O(1),as here,or cheap push with expensive pop by rotating at removal. Neither representation magically makes every stack-from-queue operation constant. A deque can directly implement both without conversions when no operation restriction is imposed.

## H — Complexity

Ring operations worst-caseO(1),fixed storageO(capacity). TwoStackQueue offer amortizedO(1),peek/poll amortizedO(1) over a sequence,but one prepare can transferO(n); each item moves incoming→outgoing once,then leaves once. Backing ArrayDeque resizing adds its usual amortization. OneQueueStack pushO(n),pop/peekO(1),O(n)storage; a run of n pushes can costO(n²).

## I — Recognition

Interview constraints “use only stack operations” or “use only queue operations” change the allowed implementation. Describe which primitive calls are permitted before deriving costs. Outside that constraint, ArrayDeque already supplies efficient operations at both ends.

## J — Common mistakes

Do not transfer incoming while outgoing still contains older items, reverse partially, rotate the wrong number of elements, call push/pop directly inside the queue-only stack, or advertise worst-case constant lazy queue removal. A peek may move internal entries while leaving the abstract queue unchanged.

## K — Practice

Must Do232 (reported Easy,30min),225 (Easy,25min),641 (Medium,35min). Pair each with an independent sequence model and record amortized versus worst-case costs. Metadata/access unverified; Not Started.

## L — Worked task

232trace push1,push2,pop→1,push3,pop→2,pop→3 demonstrates why outgoing must drain first. If you transfer3 onto the remaining outgoing2 immediately,3would incorrectly leave before2.225trace push1,push2 leaves FIFO backing[2,1],so top/pop2satisfy the exposed LIFO contract.

## M — Exercises

1. Prove two-stack concatenation order through an interleaved offer/poll/peek trace.
2. Derive the alternative cheap-push/expensive-pop stack and compare a push-heavy workload. [Answers](../SOLUTIONS.md#2-deques-and-adapters).

## N — Interview checks

Can a peek costO(n)? Yes on the first transfer; the sequence bound is amortized. Why is deque not a priority queue? It exposes ends,not arbitrary minimum selection. Does backing LinkedList guarantee FIFO? Only the selected methods/end directions do.

## O — Revision and references

Recall abstract sequence equations instead of memorizing reversal loops. Pinned OpenJDK ArrayDeque/LinkedList docs/source: [receipts](../../research/source-checks.json). Wrappers/core/model tests are original; no online judge acceptance is claimed.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [225. Implement Stack using Queues](https://leetcode.com/problems/implement-stack-using-queues/) | Easy | Stack, Design, Queue | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#225) | Not Started |
| [232. Implement Queue using Stacks](https://leetcode.com/problems/implement-queue-using-stacks/) | Easy | Stack, Design, Queue | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#232) | Not Started |
| [641. Design Circular Deque](https://leetcode.com/problems/design-circular-deque) | Medium | Design, Queue, Array, Linked List | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#641) | Not Started |

[Previous lesson](../01-fifo-representations/README.md) · [Next lesson](../03-priority-stream-scheduling/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
