# Linked Lists — compact reference

| Pattern | Key invariant/contract | Time / auxiliary |
|---|---|---|
| Singly dummy/tail | Size nodes,tail.next=null,empty tail=dummy | Append/head edit O(1),index traversal O(n) |
| Doubly sentinels | next.previous reciprocal | Known-node edit O(1),index lookup O(min(index+1,n−index)) |
| Circular tail | tail.next=head,exact size cycle | Append/removeFirst O(1),normalized rotation O(n) |
| Iterative reverse | Reversed prefix/unread suffix | O(n)/O(1),save next |
| Recursive reverse | Solve tail,redirect,cut old next | O(n)/O(n) frames |
| Middle/Floyd |1step/2steps,identity after move | O(n)/O(1);cycle entry reset proof |
| Intersection | Switch heads/equalize paths | O(m+n)/O(1),acyclic/shared identity |
| Stable merge | Smallest heads,first ties | O(m+n)/O(1),sorted/disjoint inputs |
| K merge | One frontier/origin tie | O(k+N log(k'+1))/O(k') |
| List merge sort | Cut into smaller halves then merge | O(n log n)/O(log n) stack |
| Nth removal | Fixed gap from dummy | O(n)/O(1),validate before edit |
| K groups | kth exists before reversal | O(n)/O(1),partial tail unchanged |
| Palindrome | Reverse half/compare/restore | O(n)/O(1),restore on false too |
| Rotation/reorder | Temporary ring-cut / split-reverse-weave | O(n)/O(1),acyclic input |
| Multilevel flatten | Child before saved next | O(n)/O(n) worst stack,reused nodes |
| Random map/interleave | Identity bijection / adjacent clone | Expected O(n)/O(n) map or O(n)/O(1) workspace+output |
| Manual LRU | Map plus total recency bucket | Expected amortized O(1),O(capacity) |
| Manual LFU | Map+freq buckets+min,LRU ties | Expected amortized O(1),O(capacity) |

Sentinels are identities, not payload markers. Known-node O(1) edit does not erase search cost. Cyclic traversal never waits fornull. Destructive merging requires disjoint ownership. Snapshot/diagnostic identity sets/lists allocate O(n), excluded from core constant-workspace claims. Random interleave temporarily mutates/restores trusted source; map version validates external random targets.

Upper public middle differs from lower split middle. Recursive reversal can exhaust stack; use iteration for long judges. LFU existing put increments frequency; empty buckets deleted; min advances only if old minimum empties, new insertion resets1. Cache OptionalInt supports every int; conventional−1 is an adapter policy.

[Lessons](README.md) · [Exercises](EXERCISES.md) · [Answers](SOLUTIONS.md)
