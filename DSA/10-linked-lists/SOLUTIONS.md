# Linked Lists — separate worked answers

Attempt [EXERCISES.md](EXERCISES.md) first. Complete Java17 sources are linked by family; independent tests verify identities/topology as well as values. Local validation is not online acceptance, and current official metadata/access remain unverified.

## 1. Structures, nodes and sentinels

Singly keeps dummy.next as head, tail as last (dummy when empty), tail.next=null and exact size. Insert saves/links successor before changing predecessor, updates tail if appending; remove bypasses/detaches target and resets tail if needed. Append is O(1), indexed traversal O(index+1), tail removal still requires its predecessor. OptionalInt get preserves every int value and invalid get is empty; invalid insert/remove throws before edits.

Doubly keeps H/T endpoints and reciprocal next/previous links. Indexed access starts at the nearer end; once a node is known, insertion/unlink is O(1). H↔1↔2↔T,insert3 at1→H↔1↔3↔2↔T; removing3 repairs both directions. Empty/single endpoints use the same link operations. Circular tail.next is head; append inserts between them, removeFirst handles the singleton specially and detaches removed. RotateForward1 on[1,2,3] yields[2,3,1];−1 from the original yields[3,1,2] by floorMod, empty safely skips modulo0. Traverse exactly size, not untilnull.

Full [ListStructures.java](examples/ListStructures.java). Snapshots O(n) time/space; retained structures O(n). [ListStructureChecks.java](tests/ListStructureChecks.java) compares arbitrary operations/get policies, reverse directions and circular rotation against ArrayList/Collections.rotate. [MyLinkedList adapter707](leetcode-solutions/707/MyLinkedList.java) explicitly translates conventional invalid−1/ignored-edit/negative-insert rules instead of changing the standalone API.

## 2. Reverse, midpoint, cycles and intersection

Iterative reversal saves next before redirecting current to previous. 1→2→3 transforms to3→2→1 using the same nodes, O(n)/O(1). Recursive reversal solves the tail, points child.next back to current then clears current.next; omitting the cut creates a cycle. It uses O(n) call depth, so conventional206 uses iteration and tests include20,000-node reversal. Empty/single identity policies are explicit.

Middle fast2/slow1 gives upper node3 for1..4 and node3 for1..5; cycles are detected/rejected. Floyd cycleEntry compares after movement by reference, finds meeting then resets one to head. A→B→C→D→E→C meets atD, then reset A/D→B/E→C/C returnsC. A self-loop returnshead after first movement, finite repeated values do not imply a cycle. O(μ+λ)/O(1); finite middle O(n)/O(1).

Intersection switches each null walker to the opposite head, equalizing total path lengths and aligning shared suffixes. A1→A2→C1→C2 and B1→C1→C2 return the exactC1; disjoint equal-valued chains returnnull. O(m+n)/O(1), trusted acyclic inputs. Full [ListAlgorithms.java](examples/ListAlgorithms.java), [identity/visited-set/cycle checks](tests/ListAlgorithmChecks.java). Existing Chapter04 Floyd/middle wrappers remain canonical examples with their own ListNode fixture.

## 3. Stable merging and sorting

mergeSorted consumes disjoint sorted chains, selecting first on ties and appending remaining suffix through a dummy. A1a→3a and B1b→2b give1a,1b,2b,3a, reusing nodes. O(m+n)/O(1). Shared tails violate ownership and must not be destructively merged; they belong to the intersection task.

mergeKSorted holds one frontier node per active list in a PriorityQueue ordered(value,origin). Capturing next before detaching chosen node preserves its remaining input. Input-list ties are explicit because PriorityQueue is not stable. Heads[1a→4a,1b→3b,2c] give1a,1b,2c,3b,4a. Empty/all-null producesnull. Foreach heads avoids quadratic setup on a LinkedList container. Complexity O(k+N log(k'+1))/O(k') heap state, with O(N) transient entry allocations across time, not retained N entries.

List mergeSort chooses lower middle using fast=head.next, cuts its next, recurses on smaller halves and stable-merges. 4a→1b→3c→1d yields1b→1d→3c→4a. Two nodes split1/1, preventing infinite unchanged-half recursion. O(n log n)/O(log n) recursive stack plus constant live merge state; no new payload nodes. Full [ListAlgorithms.java](examples/ListAlgorithms.java). Expected identity lists are independently stable-sorted and compared exactly in tests.

## 4. Rearrangement invariants

removeNth advances fast n from dummy, then fast/slow together until fast reaches last; slow precedes removed. 1..5,n2 returns1,2,3,5 and removed4.next=null. n5 uniformly removes head; n6/0 reject before source edits. K-group prelocates kth; missing kth stops before touching an incomplete tail. 1..5,k2→2,1,4,3,5; k3→3,2,1,4,5; k1/k>n unchanged, nonpositive rejects. Reversal starts previous=afterGroup and reconnects predecessor to old kth, then advances predecessor to old first.

palindromeRestoring splits at lower middle, reverses second half, compares while retaining any mismatch, then reverses it back. 1,2,3,2,1 true and1,2,3,4 false both retain every original next link on normal return. Empty/single true. A stack alternative uses O(n) space without temporary mutation; this method is O(n)/O(1) and needs structural ownership during the check.

rotateRight counts long length, reduces nonnegative amount, temporarily links tail→head then cuts after length−amount−1. 1..5,k2/7/Long.MAX_VALUE all reduce2 and yield4,5,1,2,3. k0/empty/single unchanged; negative rejects. reorder cuts/reverses second half then weaves:1..5→1,5,2,4,3;1..4→1,4,2,3. It must cut halves before weaving to avoid cycles.

Full [ListAlgorithms.java](examples/ListAlgorithms.java), all O(n)/O(1) auxiliary. [ListAlgorithmChecks.java](tests/ListAlgorithmChecks.java) uses independent node-array permutations/selection, exact restoration checks, valid/invalid boundaries and null termination. Diagnostic snapshots allocate separately from core algorithm workspace.

## 5. Topology and copies

Flatten pushes old next then child, making child pop first. Append each original node to the flat tail, repair previous, clear child; finally head.previous=null/tail.next=null. 1→2 with child3 under1 gives1→3→2. Nested1→2→3,2.child7→8,8.child11→12,3.child9 gives1,2,7,8,11,12,3,9. Trust unique acyclic next/child graph; previous back-links are not traversal edges. O(n) time/O(n) worst pending stack, original identities reused.

Random-copy map creates one clone per original identity, then translates next/random through the identity bijection. Equal value7 on A/B does not merge their nodes. A.random=B/B.random=A produces A'.random=B'/B'.random=A', never originals. Map variant validates random membership and never changes source; interleaving trusts valid internal references and temporarily inserts A→A'→B→B', maps random through original.random.next, then separates A→B and A'→B'. Singleton self-random becomes clone self-random; null returnsnull. Source is restored on normal completion.

Full [ListCopies.java](examples/ListCopies.java), [independent topology/DFS/clone checks](tests/ListCopyChecks.java). Map expected O(n)/O(n) workspace plus output; interleave O(n)/O(1) workspace excluding n clone nodes. A count of output nodes is still O(n) total retained memory. External random rejects in map variant with source intact; unsupported interleave domains are not claimed validated. Adapter138 uses the read-only validating map,430 maps previous/value to conventional prev/val fields with separate exact fixtures.

## 6. Manual LRU

Key map and cyclic doubly sentinel bucket maintain one entry/key with least at root.next and most at root.previous. Get hit/existing put unlink known node and append newest; miss leaves order. New full put removes oldest from both map/list. Cap2 put1,put2,get1,put3 evicts2 and leaves[1,3]; FIFO would wrongly evict1. Cap0storesnothing; key0/value−1 remain valid and OptionalInt.of(−1) is present, not absent.

Full `ListCaches.Lru` plus shared Entry/Bucket in [ListCaches.java](examples/ListCaches.java), expected amortized O(1) get/put/O(capacity) state. Snapshot order is O(n) and not part of O(1) claim. [Timestamp/recency model checks](tests/ListCacheChecks.java) compare every public operation/order/capacity and final values. [Manual adapter146](leetcode-solutions/146/LRUCache.java) is canonical here; earlier [library variant](../03-hashing/leetcode-solutions/146/LRUCache.java) remains a separate locally compiled alternative. Both are original implementations and neither claims online acceptance.

## 7. Exact LFU with LRU ties

Key→Entry and frequency→recency Bucket plus minFrequency avoid eviction scans. Each hit/existing put promotes f→f+1 and appends to new bucket. Delete empty old buckets; if the old minimum f becomes empty, the promoted f+1 exists and no lower live count remains, so minimum=f+1. A new entry always frequency1/min1. Full eviction removes least-recent root.next of the minimum bucket. Ties reflect last access because any later access would have promoted that node out of its old bucket.

Cap2 put1,put2,get1,put3 evicts2 (freq1). Get3 makes bucketfreq2[1,3]; put4 evicts1 (older within equal frequency2), then createsfreq1[4]. Existing-key put counts as access. Cap0/missing get no insertion/promotion. Long frequency increment is checked before unlink/value mutation; overflow does not wrap or partially change links. Exact cumulative LFU without aging is the defined policy.

Full `ListCaches.Lfu`: [source](examples/ListCaches.java), expected amortized O(1) operations/O(capacity) live nodes/buckets, no empty historical buckets. frequencies diagnostic O(n) verifies links/membership/minimum separately. Independent reference uses a map with frequency/last-use timestamps and a linear scan for expected victims, deliberately unlike production bucket mechanics. [LFU adapter460](leetcode-solutions/460/LFUCache.java) converts absence to conventional−1. No online submission/acceptance or current official constraints/access claim.

[Lessons](README.md) · [Exercises](EXERCISES.md) · [Adapters](leetcode-solutions/README.md)
