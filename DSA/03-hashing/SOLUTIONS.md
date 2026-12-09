# Hashing — separate worked answers

Attempt [EXERCISES.md](EXERCISES.md) first. Linked Java files are complete runnable implementations; the reasoning below states the contracts and why they work. Local tests do not imply online acceptance. Current official metadata/access remains unverified.

## 1. Chaining

Use bucket index `(key^(key>>>16))&(capacity-1)`. Keep one entry per key, scan for replacement, otherwise insert a head. Remove relinks the head or predecessor. Before the fourth distinct insertion into capacity4, grow to8 because load would exceed3/4. Keys0/8 now belong to bucket0,4/12 to bucket4. Rehash recomputes buckets and preserves all values; it saves each old next pointer before relinking. Missing is OptionalInt.empty, not a reserved payload. Full `Chaining`: [HashTables.java](examples/HashTables.java). Expected O(1) bounded-load operations under suitable hashing; worst O(n), resize Θ(m+n).

## 2–4. Probing, deletion and cleanup

Use slots NEVER/LIVE/TOMBSTONE and the same probe route for find/insert/remove. NEVER proves absence; TOMBSTONE does not. Search for an existing key before choosing an insertion slot, avoiding duplicates behind tombstones. Bound every loop to capacity. A deleted slot remains a tombstone until reused or rebuilt.

For capacity8/home0, routes are linear0,1,2,3,4,5,6,7; triangular0,1,3,6,2,7,5,4; double step3 gives0,3,6,1,4,7,2,5. The odd-step coprimality proof and triangular permutation proof are in [the lesson](02-open-addressing/README.md). i² repeats0,1,4,1,...; step2 reaches only even slots. Full coverage proves reachability, not constant expected cost.

Growth uses live limit1/2 capacity. Same-capacity cleanup uses occupied limit3/4, discarding tombstones. Without slack, a nearly full table could clean after every delete/insert. After cleanup live≤1/2, leaving about1/4 capacity of occupied slack to pay for another cleanup. `OpenAddressed` in [HashTables.java](examples/HashTables.java) implements all variants. Worst rehash can be O(m²) with collisions; expected amortized O(1) operations require the documented hashing model. Tests compare each strategy to a reference map, including updates behind tombstones.

## 5–6. Java semantics and custom keys

HashMap null→null yields get(null)==null and containsKey(null)==true; absent key also gets null but containsKey false. Linked map puts3,1 then updates3 retain[3,1]; remove/reinsert3 gives[1,3]. TreeMap sorts keys by comparator, with0 comparison defining one key. Length-only string comparison merges ab/cd as one tree key despite unequal strings; add a content tie-break for consistency.

`record Cell(int row,int column)` supplies compatible value equality/hash from immutable ints; a new Cell(2,3) finds an equal stored key. Two unequal keys may have the same hash and remain separate after equals checking. Fresh int[] instances instead have reference equality unless explicitly wrapped with content-aware immutable semantics. A record containing an array does not automatically gain deep array equality or immutable contents. Full demonstrations/model checks: [HashDesign.java](examples/HashDesign.java), [HashDesignChecks.java](tests/HashDesignChecks.java). No test depends on undefined behavior from mutating a stored key.

## 7. Two Sum and pair multiplicity

Query a complement among prior positions before inserting current value. For[3,3,3],6, prior frequencies are0,1,2, producing3 distinct index pairs. A unique value-pair answer would contain only(3,3), a different task. For two MAX_VALUEs,target4294967294L, checked long difference finds one pair; int arithmetic would wrap. `twoSum` in [HashPatterns.java](examples/HashPatterns.java) returns one earliest-encountered pair; `pairCount` in [HashApplications.java](examples/HashApplications.java) returns a long multiplicity count. Expected O(n) time/O(n) space; reference tests enumerate every index pair.

## 8. Triplets

Fix i and scan j>i with seen values from i+1..j−1. Query target−a[i]−a[j], then insert a[j], ensuring three different positions. Canonicalize each discovered triple by sorting its three values and deduplicate in a set. For[-1,0,1,2,-1,-4] the sorted final answer is[(-1,-1,2),(-1,0,1)]. For four zeros there is one unique value triple, not four output duplicates; two zeros cannot supply three positions.

Full `triplets`: [HashApplications.java](examples/HashApplications.java). Expected O(n²+u log u) time including final deterministic sorting of u outputs, O(n+u) extra space. Sorting+two pointers is a later deterministic O(n²) alternative with a different implementation. [Adapter15](leetcode-solutions/15/Solution.java) translates immutable Triple records to the conventional list-of-lists interface.

## 9–10. Prefix maps

Seed prefix frequency0→1. For[1,−1,1],k1, prefixes1,0,1 add1,0,2 matching prior prefixes, total3. Three zeros at target0 add1+2+3=6. Query before insertion prevents counting empty current ranges. A long target subtraction can overflow even though actual int-array prefix sums fit long; checked subtraction treats such an unrepresentable wanted prefix as impossible, not a wrapped match.

For binary balance map0 to−1 and1 to+1. Earliest balance0 is virtual index−1. On[0,1,0,1] repeated balances yield longest length4; keeping a later occurrence would discard useful length. Count questions store frequencies, longest questions store earliest indices. Full `countSubarrays` and `longestEqualZeroOne`: [HashApplications.java](examples/HashApplications.java). Expected O(n) time/O(n) space. Independent tests enumerate all ranges. Long count supports the quadratically many results without enumerating them.

## 11. Canonical anagram groups

Count26 lowercase symbols and use delimiter-separated Arrays.toString(counts) as immutable key. Equal vectors mean exactly equal multisets; HashMap still checks exact key equality if hashes collide. LinkedHashMap preserves first group appearance; appending each word preserves members and duplicates. eat,tea,tan,ate,nat,bat gives[[eat,tea,ate],[tan,nat],[bat]]. Empty strings group under the zero vector. Uppercase/non-a..z rejects explicitly.

Full `groupLowercaseAnagrams`: [HashApplications.java](examples/HashApplications.java), expected O(total characters+26*words) work under fixed-width Java count/key bounds, O(words) stored references/keys. A sorted-string-key oracle independently verifies group and member ordering. A fresh int[] cannot act as a content key without additional equality semantics.

## 12. Start-only consecutive runs

Deduplicate values, and expand only when the predecessor is absent. Every maximal value component has exactly one start, so expansions visit each distinct value once in total. For[100,4,200,1,3,2], run1→2→3→4 wins length4. MIN_VALUE has no representable predecessor and MAX_VALUE no successor; guard before arithmetic. [MAX,MIN,MIN+1] has length2, not a wraparound length3. [3,1,2] has consecutive-value answer3 but LIS length2, separating the tasks.

Full `longestConsecutive`: [HashPatterns.java](examples/HashPatterns.java). Expected O(n) time/O(n) set space; input order is irrelevant. Reference tests intentionally scan from every input value with direct membership checks to avoid mirroring the optimized start-only implementation.

## 13. LRU

An access-order LinkedHashMap iterates least→most recent. get hits refresh an entry, misses do nothing; put updates/creates a most-recent entry, then evicts the first key if over capacity. Capacity2 put1,put2,get1,put3 leaves[1,3], evicting2; insertion-order would incorrectly evict1. Capacity0 evicts immediately. Full `LruCache`: [HashDesign.java](examples/HashDesign.java). Expected amortized O(1) operations/O(capacity) space, snapshots O(n). [LRUCache adapter](leetcode-solutions/146/LRUCache.java) translates missing to conventional−1; the broader local API uses OptionalInt.

## 14. Randomized set

Array slots and inverse indices form a bijection over live values. Insert appends once. Remove deletes the target mapping, pops the last value and, if needed, puts that last value into the hole and updates its inverse index. [7,9,4] remove9 becomes[7,4] with4→1. Removing last needs no move; duplicate insertion/missing removal return false. Each live value occupies one index, so uniform index sampling implies uniform value sampling. Swap-delete intentionally discards order.

Full seeded `RandomizedSet`: [HashDesign.java](examples/HashDesign.java), expected amortized O(1) operations/O(n) space under hash/array-growth assumptions. Local empty random retrieval is OptionalInt.empty; [conventional adapter](leetcode-solutions/380/RandomizedSet.java) throws on empty rather than fabricating a value. Model tests verify membership/index consistency and returned samples; they do not claim finite samples prove uniformity.

[Exercises](EXERCISES.md) · [Lessons](README.md) · [Judge adapters](leetcode-solutions/README.md)
