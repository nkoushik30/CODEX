# FIFO candidates, priority queues and a nonpreemptive scheduling policy

## A — Purpose and contract

firstUnique returns the earliest still-unique stream value after each event as OptionalInt;any int is legal. shortestAvailable accepts unique int task IDs,arrival≥0,duration>0 as longs and returns immutable(id,start,end) executions for one nonpreemptive CPU. Among arrived tasks it chooses shortest duration,then earlier arrival,then smaller ID. Idle time jumps to the next arrival. This is a declared policy,not a universal optimality/fairness guarantee.

## B — Invariant and correctness

A stream candidate is enqueued only on its first occurrence. The map saturates counts at2 because only unique/repeated matters; repeated-front candidates are removed permanently. Remaining front is the earliest unique first occurrence. Scheduler invariant: arrivals before next are exactly those released so far; ready contains arrived,unfinished tasks,ordered by the policy; clock is the previous completion/idle jump. Admit all arrivals≤clock before selection. remove returns precisely the best available task,then checked completion advances time. Every task enters/leaves ready once.

## C — Model

```text
stream 2,3,2,4,3,4 -> first unique 2,2,3,3,4,absent
candidate queue preserves first occurrence order; map says1or2

arrival-sorted pending -> admit arrival<=clock -> ready min-heap
ready key(duration,arrival,id) -> execute to completion -> advance clock
```

## D — Steps

For stream values,create count1/enqueue if unseen,else set2;discard repeated queue front;emit front optional. For tasks,validate IDs/times,sort arrivals,create PriorityQueue with explicit lexicographic comparator. When ready empty,jump clock to the next arrival. Admit all now-arrived tasks,pop the heap minimum,compute Math.addExact(clock,duration),record execution,and continue. Compare longs with Comparator.comparingLong,not overflowing subtraction.

## E — Complete Java

[QueueApplications.java](../examples/QueueApplications.java) contains both original applications. [QueueChecks.java](../tests/QueueChecks.java) rescans every stream prefix/count and scans all unfinished tasks for each scheduling decision,using no heap or arrival-pointer logic in the oracle. It checks duplicate IDs,invalid times,idle gaps,ties,immutability and completion overflow.

## F — Normal and boundary dry runs

Stream normal[2,3,2,4,3,4]:candidates[2]→[2,3]→remove2,[3]→[3,4]→remove3,[4]→remove4,[];answers[2,2,3,3,4,absent]. Boundary[MIN,MIN,MIN]:MIN,absent,absent;count saturates2instead of growing until overflow. Empty stream→empty result.

Schedule normal tasks(0,arrival0,duration5),(1,1,3),(2,2,1):run0[0,5),then2[5,6),then1[6,9). Shorter jobs arriving during0do not interrupt it. Boundary tasks(9,4,2),(3,4,2):idle[0,4),equal arrival/duration choosesID3[4,6),then9[6,8). Empty tasks→empty. A task arrivingMAX−1withduration1endsMAX;arrivalMAX,duration1rejects completion overflow.

## G — Approaches

A FIFO queue preserves arrival order and supports FCFS; a priority queue selects the minimum comparator key,so later short jobs may pass earlier long jobs. PriorityQueue offer/remove-min areO(log n),peekO(1);iteration order is NOT sorted and equal keys have no stable insertion guarantee,which is why this policy includes explicit unique IDs. A scan-based ready set isO(n) per selection but useful as an independent model. Dynamic streams can require backpressure/retention policies; this batch method retains per-distinct-value state.

## H — Complexity

FirstUnique expectedO(n)time under hash assumptions,O(u+n)space including n outputs and u distinct counts/candidates;each distinct candidate enters/leaves once. SchedulerO(nlog n)time for sorting/heap operations,O(n)workspace/output. Each operation involves fixed-width checked longs; unrepresentable completion rejects without returning a partial schedule. No result for arbitrary-precision time is claimed.

## I — Recognition

Choose FIFO for chronological order;choose a heap when the next work item is selected by a changing available set and fixed priority key. Earliest unique requires both historical frequency and chronological candidates. Scheduling policy must specify readiness,preemption,ties and what happens during idle time before choosing the data structure.

## J — Common mistakes

Do not iterate a heap to obtain sorted execution order,admit future tasks prematurely,forget arrivals during a job,assume shortest-job scheduling is fair under an unending stream,or silently choose a tie rule. Do not enqueue every duplicate in firstUnique;only first occurrences are needed and saturated counts prevent irrelevant overflow.

## K — Practice

Original Must Do: implement firstUnique with a rescanning oracle,and shortestAvailable with a scan-based decision oracle. Recommended[703. Kth Largest Element in a Stream](https://leetcode.com/problems/kth-largest-element-in-a-stream/) after the heap chapter and[621. Task Scheduler](https://leetcode.com/problems/task-scheduler/) after greedy scheduling. These have different contracts from the current policy; metadata/access unverified,Not Started.

## L — Worked task

At time5in the normal trace,both jobs1and2are ready. A FIFO policy would run1[5,8),then2[8,9);the chosen shortest-available policy runs2first. Both finish at9but their individual completion/wait times differ. This example explains the policy's observable behavior without asserting global optimality for tasks with releases or future arrivals.

## M — Exercises

1. Prove firstUnique front correctness after any prefix,including three repeats.
2. Compare FCFS and shortestAvailable on the normal tasks and add an equal-key/idle trace. [Answers](../SOLUTIONS.md#3-priority-stream-and-scheduling).

## N — Interview checks

Does a priority queue preserve FIFO ties? Not automatically. Why sort arrivals separately? Readiness by time and selection by duration are different orders. Why nonpreemptive? A running task completes even when a shorter task arrives. Why saturated counts? Higher exact frequencies cannot change uniqueness.

## O — Revision and references

Pinned OpenJDK PriorityQueue source/docs were retrieved/read;[receipts](../../research/source-checks.json). They support heap operation bounds and unspecified equal-key tie ordering;the explicit scheduling policy/code/oracles are original. No production starvation guarantee or online judge mapping for this custom policy is claimed.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [225. Implement Stack using Queues](https://leetcode.com/problems/implement-stack-using-queues/) | Easy | Stack, Design, Queue | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#225) | Not Started |
| [232. Implement Queue using Stacks](https://leetcode.com/problems/implement-queue-using-stacks/) | Easy | Stack, Design, Queue | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#232) | Not Started |
| [641. Design Circular Deque](https://leetcode.com/problems/design-circular-deque) | Medium | Design, Queue, Array, Linked List | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#641) | Not Started |

[Previous lesson](../02-deques-adapters/README.md) · [Next lesson](../04-monotonic-windows/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
