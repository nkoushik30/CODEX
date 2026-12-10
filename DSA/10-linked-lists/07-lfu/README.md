# Exact LFU cache: frequency buckets with LRU ties and constant-time promotion

## A — Purpose and contract

LFU evicts the smallest access frequency, with least-recent access breaking ties. Key map gives Entry; frequency map gives a doubly recency Bucket; minimumFrequency locates eviction bucket without scanning. New keys start at1; get hit and existing-key put increment frequency/move to newest in its new bucket; misses do nothing. Capacity≥0,cap0empty, allint values/OptionalInt. Frequencies are checked longs; overflow rejects before node movement rather than silently wrapping.

## B — Invariant and correctness

Invariant: each entry occurs in its exact frequency bucket and key map, buckets are nonempty, and minimumFrequency is the smallest live frequency. Within a bucket, order is last access because every successful access leaves that bucket for the next frequency and appends in time order. Promotion removes the old node; if its bucket empties, delete it. If that bucket was minimum f, the promoted entry at f+1 exists and no other frequency is below f+1, so new minimum=f+1. New insertion resets minimum1. Full eviction pops oldest from minimum bucket and removes its key. Public-operation return restores the complete invariant.

## C — Model

```text
keys -> Entry(key,value,frequency,previous,next)
frequency1: root <-> older <-> newer <-> root
frequency2: root <-> ... <-> root
minimumFrequency -> exact eviction bucket
hit f -> unlink f; append f+1; remove empty bucket
```

## D — Steps

Lookup key; hit computes checked nextfrequency before edits, unlinks, removes empty oldbucket/updates minimum, appends at next bucket. Put existing promotes then updates value. Put new at full capacity evicts oldest of minimum bucket; append frequency1 and setminimum1. Never keep empty historical frequency buckets. Diagnostics verify membership/frequencies/links/minimum in O(n); ordinary get/put perform no global scan.

## E — Complete Java

[ListCaches.java](../examples/ListCaches.java): Lfu,touch and shared Entry/Bucket. [ListCacheChecks.java](../tests/ListCacheChecks.java) independently models LFU with a map of value/frequency/last-use timestamps and a full scan for each expected eviction. This deliberately different slower oracle checks randomized updates/ties/cap0/negative values and diagnostic invariants.

## F — Normal and boundary dry runs

Normal cap2: put1,put2→freq1bucket[1,2],min1;get1→freq1[2],freq2[1];put3 evicts2,createsfreq1[3];get3 moves it tofreq2[1,3],oldfreq1empty→min2;put4 evicts1 (older withinfreq2),createsfreq1[4],min1. Frequencies, not global recency alone, choose the victim.

Tricky tie: put1,put2,get1,get2 makes bothfreq2 in order[1,2];new3 evicts1. Existing put1 while present counts as another access; simply changing value without promotion would violate this API. Cap0never inserts; missing get never increments anything. Checked long increment is done before unlink, preserving state on that counter overflow.

## G — Approaches

Scanning all entries for minimum frequency/oldest is O(n) and useful as an oracle. Ordered trees/heaps give O(log n) policy work. Frequency buckets plus known-node unlink and a tracked minimum exploit exactly+1 promotions to achieve expected O(1). This is exact cumulative LFU without aging; approximate/decaying production policies are different semantics.

## H — Complexity

Expected amortized O(1) get/put under hash-map assumptions, O(capacity) live entries/buckets; empty buckets are removed so one bucket per distinct live frequency at most. Pointer edits/minimum maintenance constant. Diagnostic frequencies O(n) time/space excluded from that bound. Long frequency checked range is finite; no unbounded-integer constant-cost claim. LRU tie order is local to one frequency, not one global list.

## I — Recognition

“Least frequently used, least recent on ties” requires both count ordering and recency within a count. +1-only promotion permits minimum adjustment without a search. Arbitrary frequency decreases or aging would invalidate this exact min update and need new reasoning.

## J — Common mistakes

Do not reset frequency on hits, forget existing-key put promotion, evict most recent on ties, retain empty buckets, scan all frequencies while promising O(1), or update minimum to f+1 when the old minimum bucket is still nonempty. Never compare long frequencies by overflowing subtraction.

## K — Practice

[460. LFU Cache](https://leetcode.com/problems/lfu-cache/) (reported Hard), [146. LRU Cache](https://leetcode.com/problems/lru-cache/) (Medium) for contrast, plus original timestamp-model tie exercises. Metadata/access unverified. Must Do460, Recommended146;60/45 minutes; Not Started. The two caches share linking mechanics but choose different victims.

## L — Worked task

Local460 cap2 put1,put2,get1,put3 evicts2 even though1 was inserted earlier, because frequency1<frequency2. Once both survivors reach frequency2, the older last-access entry is evicted. The independent oracle explicitly scans(frequency,lastUse), while production source uses min/bucket order; agreement tests the intended policy rather than replaying its pointer operations.

## M — Exercises

1. Implement exact buckets/minimum and compare with timestamp-scan LFU for all small capacities.
2. Trace empty-minimum promotion, existing put, equal-frequency tie, cap0 and bounded frequency arithmetic; verify no empty buckets remain. [Answers](../SOLUTIONS.md).

## N — Interview checks

Why minimum increments safely after last f leaves? Its promoted f+1 entry is present and all other frequencies≥f+1. Why bucket order LRU? Entries enter at their latest access and any next access promotes them. Why remove empties? Bound state by live capacity. Can aging use same proof? No, it changes transition structure.

## O — Revision and references

Prove key/bucket bijection, local recency and minimum after each operation. Java map/linked sources retrieved2026-12-09; [receipts](../../research/source-checks.json). LFU implementation/model/proofs original; official access remains unverified.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [460. LFU Cache](https://leetcode.com/problems/lfu-cache/) | Hard | Design, Hash Table, Linked List, Doubly-Linked List | Advanced | 65 min | [Three prompts](../../PRACTICE_HINTS.md#460) | Not Started |
| [21. Merge Two Sorted Lists](https://leetcode.com/problems/merge-two-sorted-lists/) | Easy | Recursion, Linked List | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#21) | Not Started |
| [206. Reverse Linked List](https://leetcode.com/problems/reverse-linked-list/) | Easy | Recursion, Linked List | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#206) | Not Started |

[Previous lesson](../06-lru/README.md) · [Next lesson](../../11-stacks/01-stack-contracts/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
