# Heap scheduling, greedy merge costs and bounded lazy invalidation

## A — Purpose and contract

meetingRooms accepts nonempty half-open long intervals and returns peak simultaneous demand;touching endpoints reuse rooms. optimalMergeCost accepts nonnegative long lengths,returns the least pairwise merging cost with checked arithmetic;empty/singleton cost0. VersionedScheduler stores current tasks by int ID,deadline and increasing version;rescheduling replaces an ID,cancel invalidates it,poll returns earliest current deadline/version. It is single-threaded in-memory data structure code and executes no external work.

## B — Invariant and correctness

Meeting heap contains ends of intervals active at the next start;remove ends≤start before adding. Its peak is necessary concurrent demand and sufficient with reuse. Optimal merging can place the two smallest weights at deepest sibling positions by exchange without increasing cost;collapse them and induct,so repeatedly joining the two minima is optimal. Lazy scheduler heap may contain old records;only live.get(id)==recordis current. Discard stale roots before observation. Immutable records avoid in-place priority mutation;version breaks deadline ties by latest scheduling order.

## C — Model

```text
reschedule id1: (deadline10,v1) remains stale in heap
current map points to (deadline3,v3)
peek/pop discard any heap root that is not its ID's current record
merge lengths2,3,4,6 ->5(cost5),9(cost14),15(cost29)
```

## D — Steps

Meetings sort by start/end,expire finished ends and track maximum active count. Merge cost heap joins two smallest,checks sum and accumulated cost,and reinserts combined length. Scheduler schedule creates a checked new version record and appends it;cancel removes only the live map entry. Peek/poll prune stale roots. Rebuild fresh map AND heap when physical entriesP>2*live+32or allocation high-water>4*live+64. Fresh containers shrink retained historical capacity even when ordinary polls leave no stale records.

## E — Complete Java

[HeapApplications.java](../examples/HeapApplications.java):meetingRooms,optimalMergeCost;[VersionedScheduler.java](../examples/VersionedScheduler.java);[HeapApplicationChecks.java](../tests/HeapApplicationChecks.java)uses overlap scans/all-pair merge enumeration;[MedianSchedulerChecks.java](../tests/MedianSchedulerChecks.java)uses a full live-task scan and checks lazy/compaction bounds. Adapters[253](../leetcode-solutions/253/Solution.java),[1167](../leetcode-solutions/1167/Solution.java). Shared[nonpreemptive ready-job policy](../../12-queues-deques/03-priority-stream-scheduling/README.md)is a different explicit scheduling contract.

## F — Normal and boundary dry runs

Meetings normal[0,10),[5,8),[10,12)need2rooms;at10both previous ends expire before insertion. Boundary[0,1),[1,2)needs1;emptylist0;empty/reversed intervals reject. MIN..0and0..MAXtouch safely without subtraction.

Merge normal[4,3,2,6]:2+3=5,cost5;4+5=9,cost14;6+9=15,cost29. Boundary[]/singleton5cost0,allzero0,negative lengths reject;MAX+1rejects overflow rather than wraps.

Lazy normal schedule1@10(v1),2@5(v2),1@3(v3):peek1@3v3;pollReady2empty;pollReady3returns1v3;cancel2thenpollprunes stale records and returns empty. Equal-deadline A(v1),B(v2),rescheduleA(v3)pollsBthenA. Emptycancel false/peek absent;10000updatesoneIDkeep referenced records bounded,while draining20000distinct tasks triggers capacity rebuilding even without stale records.

## G — Approaches

An ordered map can support direct deletion/updates in O(log n)but has different navigation/overhead. PQ remove(Object)is linear;immutable versions permit cheap append and deferred invalidation. Lazy deletion without compaction can retain unbounded obsolete entries. Meeting-room peak can also be computed by grouped sweeps from Chapter06. Exhaustive pair choices are a small-instance merge oracle,not a scalable algorithm.

## H — Complexity

Meetings/merge costO(nlog n)time/O(n)heap. Scheduler ordinary operations are logarithmic plus expected map lookup;one prune/rebuild may costO((m+32)log(m+32)). Across updates,stale buildup or geometric high-water shrink pays for rebuilds,so amortized bounds use logarithmic maximum live size with a constant floor. After public mutationsP≤2m+32andhighWater≤4m+64;replacing both containers bounds their live capacity by O(m+64)under the pinned implementations,excluding unreachable garbage pending GC. Diagnosticvalid isO(P+m),not part of cheap API bounds.

## I — Recognition

Priorities that can change/cancel suggest indexed deletion or immutable versions. Define readiness,tie order and rescheduling semantics. Greedy heap algorithms still need exchange/invariant proofs;using a PQ alone does not prove optimality.

## J — Common mistakes

Do not mutate an enqueued priority,return a cancelled task,compare only IDs without version/current-record checks,assume every poll is worst-case logarithmic,clear a queue while claiming its backing capacity shrank,or reuse the merge-cost greedy proof for unrelated scheduling objectives. Half-open expiry uses≤start.

## K — Practice

Must Do253(Meeting Rooms II,reportedMedium),1167(Minimum Cost to Connect Sticks,reportedMedium),and original lazy-reschedule/cancel models. Canonical[253](https://leetcode.com/problems/meeting-rooms-ii/),[1167](https://leetcode.com/problems/minimum-cost-to-connect-sticks/). Metadata/access unverified;premium status unknown,Not Started. Suggested35–45minutes each.

## L — Worked task

A queue cleared with clear()can retain its large internal array;the live HashMap can also retain table capacity. This scheduler creates new containers when the high-water ratio is too large,so a long drain does not leave capacity tied forever to peak live size. Every task is still selected by(deadline,version),independent of hash-map rebuild iteration.

## M — Exercises

1. Prove meeting peak/merge exchange arguments and reproduce normal/boundary traces.
2. Model reschedules,cancellations,equal deadlines and readiness by full scanning;assert stale-reference and high-water bounds after bulk updates/drains. [Answers](../SOLUTIONS.md#6-scheduling-greedy-and-lazy-deletion).

## N — Interview checks

Why current-record identity? Rescheduling the same ID leaves old immutable records with different identities. Why version tie order? Equal deadlines need a declared deterministic rule. Why high-water trigger beyond stale count? Capacity can remain large after ordinary valid polls. Why amortized rather than per-call bound? One call can collect many deferred deletions.

## O — Revision and references

Actual HeapApplicationChecks111,508andMedianSchedulerChecks182,045focused assertions passed. New1167metadata came only from a pinned secondary header;official access remains unknown. Pinned PQ/HashMap sources support allocation behavior;[receipts](../../research/source-checks.json). Algorithms/proofs/models are original,no online acceptance claim.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [1167. Minimum Cost to Connect Sticks](https://leetcode.com/problems/minimum-cost-to-connect-sticks) | Medium | Greedy, Array, Heap (Priority Queue) | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#1167) | Not Started |
| [253. Meeting Rooms II 🔒](https://leetcode.com/problems/meeting-rooms-ii/) | Medium | Greedy, Array, Two Pointers, Prefix Sum, Sorting, Heap (Priority Queue) | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#253) | Not Started |
| [215. Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/) | Medium | Array, Divide and Conquer, Quickselect, Sorting, Heap (Priority Queue) | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#215) | Not Started |

[Previous lesson](../05-two-heap-medians/README.md) · [Next lesson](../../16-backtracking/01-state-undo-pruning/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
