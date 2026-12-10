# Advanced structures worked answers

Manual reasoning; new code unexecuted.

## 1. fenwick-bit

The one-based Fenwick cells are [4,3,2,5]. Updating index2 adds3 to cells3 and4, yielding [4,3,5,8]. sum[1,4)=prefix4−prefix1=8−4=4, matching −1+5+0. Empty sums return0.

## 2. segment-lazy

Arrays become [2,3,5,4], then [1,2,4,3]. The full second update can remain at the root as lazy−1 with sum10,min1,max4. Before the partial query, push to both children. The query returns sum6,min2,max4. Pushing changes representation, not values.

## 3. persistent-sums

The sums are 10,17,6. v1 copies its root, left child and first leaf; its entire right subtree and second leaf are shared with v0. v2 copies the rightmost path from v0, retaining v0’s original left subtree. No pointer from an existing immutable node changes.

## 4. sparse-table

Levels are [5,2,7,1,3], [2,2,1,1], [1,1]. [0,3) uses overlapping two-element minima2 and2, giving2; [1,5) uses the four-element block minimum1. Empty returns OptionalLong.empty. Sum would count duplicated positions twice.

## 5. sqrt-decomposition

Block sums begin [3,7,11,15,9]. The first query is 2+7+11+15=35. Assigning index4 from5 to10 makes its block16. [4,7) is10+6+7=23. The incomplete last block is read elementwise unless it lies wholly inside the query.

## 6. mo-compression

Ranks are [0,1,0,2]. [0,3) has counts[2,1,0] and distinct2. Add rank2 at index3: counts[2,1,1],distinct3. Remove rank0 at index0: counts[1,1,1],distinct3. To empty [2,2), remove rank1 at index1, rank2 at index3 and rank0 at index2: counts all0 and distinct0. Actual endpoint adjustment order follows the implementation, but every step maintains the window invariant.

[Exercises](EXERCISES.md)


## 7. disjoint-sets

Normal: on five elements, union(0,1), union(2,3), union(0,2) leave two components; connected(1,3)=true and size(0)=4. A second normal operation find(3) compresses 3→2→0 to 3→0 under the shown linking order. Boundary: union(1,1) changes nothing; n=0 has zero components; invalid element indices reject.

A repeated edge within a component has equal roots; returning false detects a redundant undirected connection without modifying sizes. Distinct roots certify that merging decreases the component count by exactly one.

Complexity: O(n) initialization/storage; m operations take O((n+m)α(n)) amortized with both heuristics. A single operation is not promised constant worst-case time. Iterative find uses O(1) auxiliary space.

## 8. ordered-multiset-treap

Normal bag: add4, add4, add1, removeOne4 gives sorted snapshot {1=1,4=1}, size2, first1 and ceiling2=4. Second normal: add−3 changes first to−3 while count4 remains1. Treap keys1,3,5 split at3 give {1} and {3,5}; joining ordered parts restores all keys. Boundary: remove absent key returns false; empty first/ceiling are empty; duplicate treap keys do not add multiplicity.

Bag multiplicity is independent of ordered distinct rank: {1:1,4:2} has total3 but only2 keys. A treap subtree-size field in the supplied ordered SET counts keys, not bag copies. Adding bag order statistics would require count-weighted subtree metadata.

Complexity: TreeMap bag operations O(log d), d distinct keys; size O(1), snapshot O(d) time/space. Treap operations have expected O(log n) height/time and O(n) worst case; recursive stack follows height. Fixed seeded pseudorandom priorities aid reproducibility but do not guarantee balance against informed adversaries.

## 9. interval-tree

Normal: insert [5,8] and [1,3]; query [3,4] finds [1,3] because touching counts. Query [6,7] finds [5,8]. Boundary: query [9,10] finds nothing; point interval [3,3] can overlap at3; an empty tree returns empty. Reversed endpoints reject and duplicate insertion changes no represented interval.

For query [3,4], [5,8] itself fails because5>4. The left max equals3, which is enough for closed contact, so [1,3] is a valid answer. Replacing >= with > would incorrectly discard it.

Complexity: O(log n) insertion and one-overlap search, O(n) storage. Recursive insertion uses O(log n) stack; search is iterative. Reporting every overlap is a separate output-sensitive traversal, not this method.

## 10. suffix-array

Normal banana: SA=[5,3,1,0,4,2], LCP=[0,1,3,0,0,2], count(ana)=2. Second normal aaaa: SA=[3,2,1,0], LCP=[0,1,2,3], count(aa)=3. Boundary: empty text gives empty arrays and zero indexed suffix matches, even for the empty pattern. A one-character text has SA[0], LCP[0].

The maximum LCP for banana is3, identifying ana at starts1 and3. Every pair with a common prefix appears in a contiguous lexicographic interval, so a longest repeated substring is witnessed by adjacent suffixes.

Complexity: O(n log² n) construction, O(n) auxiliary arrays including sorting workspace; O(n) Kasai LCP; O(m log n) naive pattern bounds for length m. Code-unit comparisons are constant-cost. Boxed indices have substantial JVM overhead.

## 11. suffix-tree

Normal aba: contains(ab)=true but isSuffix(ab)=false; isSuffix(ba)=true and isSuffix(a)=true. Second normal banana: contains(nan)=true, isSuffix(nan)=false, isSuffix(ana)=true. Boundary: empty text contains and ends with the empty pattern; no nonempty pattern matches. Repeated aaaa creates terminal boundaries along a compressed chain rather than losing shorter suffixes.

For aba, inserting suffix a stops inside the existing aba edge after one unit. Split into a terminal a vertex and ba child. Without the split/terminal marker, exact suffix(a) would be incorrectly rejected or every prefix incorrectly accepted.

Complexity: O(n²+n log σ) construction under TreeMap child lookup, O(n) nodes/edge references and O(n) original text storage; O(m log σ) pattern lookup in the general ordered-map bound. No recursive construction. Explicit text cap5000 reflects quadratic work, not a performance measurement.

## 12. suffix-automaton

Normal aba: occurrences(a)=2, occurrences(aba)=1, distinctSubstrings=5. Second normal banana: occurrences(ana)=2 and distinctSubstrings=15. Boundary: empty text has0 nonempty substrings, occurrences(empty)=1 and no nonempty matches. For aaaa, distinct nonempty substrings are a,aa,aaa,aaaa and occurrences(aa)=3, counting overlaps.

For aaaa, states have longest lengths1,2,3,4 and consecutive suffix links. Each contributes1 distinct string. Propagated counts are4,3,2,1, exactly the overlapping occurrence counts. This connects length intervals and end-position counts without enumerating all substrings.

Complexity: O(n) states and total transitions in the standard SAM bound; TreeMap lookup/update adds log σ factors to ordinary transition operations. Copying a clone’s ordered map additionally costs O(d log(d+1)) for its d copied transitions; under fixed UTF-16 alphabet this is bounded by an alphabet-dependent constant per state, while a variable-alphabet analysis must retain these copying costs. O(n) length ordering/count propagation and O(m log σ) lookup. Counts fit long under the200000-unit input cap.

## 13. bloom-filter

Normal: add bytes[1,2,3], then lookup of equal bytes returns true because all its positions are set. A second added key also remains present: insertion cannot clear the first key’s bits. Boundary: a fresh filter returns false for every key since k≥1. With m=1, adding any key makes every future key return true, demonstrating saturation. Empty byte keys are valid; changed bytes describe another key.

With one bit and one or more hash probes, every key addresses bit0. After one insertion, every lookup passes, even if the key was never inserted. The no-false-negative property still holds; usefulness and correctness of rejection are separate concerns.

Complexity: Hashing is O(key length), then O(k) bit accesses; storage O(m) bits. Under ideal independent uniform hashes, false-positive rate is approximately (1−exp(−kn/m))^k and optimal k≈(m/n)ln2. These approximations guide sizing; they are not proven bounds for this fixed educational double-hash implementation or hostile inputs.

## 14. heavy-light

Normal values[1,2,3,4,5] on the shown tree: path(3,2)=4+2+1+3=10; subtree(1)=2+4+5=11. After set(1,10), path(3,2)=18 and subtree(1)=19. Boundary: path(v,v) equals its value; a one-vertex tree works; disconnected/wrong-edge-count graphs and invalid vertices reject. An empty tree is outside this API.

When chain heads differ, remove the segment whose head is deeper. Its parent remains on the unresolved path, and no removed vertex appears again. Once heads match, position order agrees with depth within that chain and one final interval finishes the path.

Complexity: O(n) tree and flattening build; O(n) Fenwick build; O(n) storage. Point assignment and subtree sum O(log n), vertex path sum O(log² n). Preprocessing avoids JVM recursion; arrays/stacks are O(n). A faster logarithmic path query needs a different aggregate/index strategy.

## 15. centroid

Normal on the shown tree: before activation query2 is empty. Activate3; query2 returns3 and query4 returns2. Activate0; query2 becomes1. Boundary: activating the same vertex twice changes nothing; querying an active vertex returns0. A singleton tree has empty before activation and0 afterward. Invalid/disconnected input rejects.

For active3 and query2, centroid1 lies on 3→1→0→2, yielding1+2=3 exactly. If both vertices remain in the same centroid component, recurse conceptually until their separating centroid; that membership supplies the exact candidate.

Complexity: O(n log n) preprocessing time and stored memberships, because every decomposition level visits disjoint components and each vertex has O(log n) ancestors. Update/query O(log n), O(n) construction scratch. Distance precomputation avoids an additional LCA factor. Construction is iterative.

## Worked practice adapter: LC307

The external range is inclusive, so sumRange(l,r) becomes internal query[l,r+1). Assignment uses the tree’s point set operation. For[1,3,5], sumRange(0,2)=9; update(1,2)changes it to8. A singleton[4]has sumRange(0,0)=4. The checked int result matches the declared practice return type; generic tree sums are long. O(n)construction/O(log n)per operation/O(n)storage. [Standalone NumArray](leetcode-solutions/307/NumArray.java). This is a manual explanation; no execution or judge acceptance is claimed.
