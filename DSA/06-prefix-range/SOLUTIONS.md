# Prefix and Range — separate worked answers

Attempt [EXERCISES.md](EXERCISES.md) first. Sources are complete original Java17 implementations with explicit checked numeric limits. Local checks are not online accepted submissions.

## 1–2. Static cancellation and equilibrium

For[3,−2,4], prefix[0,3,1,5], suffix[5,2,4,0], running[3,1,5]. Half-open range[1,3) gives5−3=2. Empty prefixes/suffixes[0], running[]; sum[0,0)=0. XOR[5,1,5] yields[0,5,4,1], range[1,3) gives1 XOR5=4. XOR cancels by itself rather than subtraction. Nondecreasing prefix order is unnecessary for these exact query identities.

For ababa, cumulative a counts[0,1,1,2,2,3] give[1,5) count2. LowercaseCounts rejects other alphabets. For[1,7,3,6,5,6], index3 has left/right11 and qualifies; [0,0,0] returns all0,1,2. Test before adding current to left; total−left−current excludes the pivot. The conventional724 adapter returns only the first or−1, while the shared method returns every pivot.

Full sources: [PrefixPatterns.java](examples/PrefixPatterns.java), [PrefixExtensions.java](examples/PrefixExtensions.java). Sums/XOR/suffix/running build O(n); queries O(1) word work. Frequency build/store O(26n); equilibrium O(n) time plus output. Arrays are unchanged. [NumArray adapter](leetcode-solutions/303/NumArray.java) converts inclusive query right to the following boundary and narrows checked results to int.

## 3. Products and zeros

Actual checked products of[2,0,−3,4] are[1,2,0,0,0]. They cannot answer[2,4) by division because both boundary products are0. Store nonzero products[1,2,2,−6,−24] plus zero counts[0,0,1,1,1]. If zero-count difference is positive return0; otherwise divide nonzero[right]/nonzero[left]. Range[2,4) gives−24/2=−12, range[1,4) gives0. Empty range cancels to1.

`checkedPrefixProducts` throws when any required long prefix overflows, even if a later zero would make the last prefix0. `ProductIndex` answers exact arbitrary products with BigInteger, including signs and MIN_VALUE. Full [PrefixExtensions.java](examples/PrefixExtensions.java), [independent direct BigInteger tests](tests/PrefixRangeChecks.java). Checked word build O(n); exact build/query cost depends on bit lengths. Worst-case stored prefix bits are quadratic in n, so one big division per query is not constant bit time. All nonzero-prefix denominators are nonzero and divide exactly.

## 4–5. Offline differences and corners

For n5, add[1,4)+2 then[2,5)−1. Boundaries become[0,2,−1,0,−2]; prefix reconstructs[0,2,1,1,−1]. O(1) update changes only boundary cells; materialize costs O(n). Omit the end subtraction outside the output domain instead of storing an unnecessary negated sentinel. Empty ranges return before any arithmetic.

For grid3x4, add rows[0,2),cols[1,3)+5 then rows[1,3),cols[2,4)−2. Result[[0,5,5,0],[0,5,3,−2],[0,0,−2,−2]]. Signed corners are +top-left,−top-right,−bottom-left,+bottom-right; two-dimensional prefixes cancel all exterior contributions. Updates O(1), rebuild/storage O(rows*cols).

Full [DifferenceUpdates.java](examples/DifferenceUpdates.java). Prospective boundary values are all checked before assignments. Starting diff[0,MIN], add[0,1)+1 would need the second cell MIN−1, so throws and leaves the first unchanged. The same atomic policy holds for grid corners. Checked internal representation may reject a valid arbitrary-integer output when its difference cells are not long-representable; that is a documented limit, not silently wrapped behavior.

Materialization validates final long outputs. Grid reconstruction uses BigInteger only for a fixed number of long operands to avoid spurious intermediate overflow: a whole2x2 MAX grid's final cell is0+MAX+MAX−MAX=MAX. The intermediate2MAX is safely exact. Full-MIN works too. Direct cell-update oracles verify after each generated operation; failure tests verify state remains intact.

[1109 adapter](leetcode-solutions/1109/Solution.java) translates flight labels1..n inclusive to half-open[first−1,last). Bookings[1,2,10],[2,3,20],[2,5,25] yield[10,55,45,25,25]. [2536 adapter](leetcode-solutions/2536/Solution.java) translates inclusive rectangles to bottom/right+1 and checks output narrowing.

## 6. Two-dimensional static sums

For[[1,2],[3,4]], P=[[0,0,0],[0,1,3],[0,4,10]]. Query bottom-right rows[1,2),cols[1,2) is10−3−4+1=4. Whole gives10; zero-height/width gives0. For signed[[-2,3],[5,-1]], last-column sum is2; negative values do not break inclusion/exclusion. Static construction is O(rows*cols) and each query O(1) checked word operations.

Canonical methods are `prefix2D(int[][])` and `rectangleSum(long[][],...)` in [ArrayFamilies.java](../01-arrays/examples/ArrayFamilies.java), with rectangularity/overflow checks. Construction uses equivalent running row sums plus the prior prefix row. [Detailed matrix instruction](../01-arrays/09-matrices/README.md), [independent rectangle tests](../01-arrays/tests/ArrayFamiliesChecks.java), [NumMatrix adapter304](../01-arrays/leetcode-solutions/304/NumMatrix.java). The shared prefix result must remain unmodified for queries. Changing one matrix value invalidates many static prefixes; difference updates solve a different offline problem.

## 7–8. Binary search versus hashing

For nonnegative[2,3,1,2,4,3], P=[0,2,5,6,8,12,15]. Target7 searches earliest ends from each strict start suffix, giving lengths4,4,3,3,2,missing; best2. With[0,0,5], target5, duplicate prefixes still give earliest end3 and best1 at start2. Nonnegative prefixes are nondecreasing, so lower_bound is justified. Signed values reject. A checked wanted=P[start]+target overflow means no representable stored prefix can reach it. Target≤0 permits empty0 by this API; missing positive target0.

Full `minimumLengthByPrefixSearch`: [PrefixExtensions.java](examples/PrefixExtensions.java), O(n log n)/O(n). The window alternative is O(n) on the same domain and has separate instruction; this version exposes the lower-bound relation.

For signed exact count[1,−1,1],target1, seed0:1 and current prefixes1,0,1 find prior complements with frequencies1,0,2→total3. Zeros[0,0,0],target0 add1+2+3=6. Query before increment to exclude empty current matches. Full checked `countSubarrays`: [PrefixPatterns.java](examples/PrefixPatterns.java), expected O(n)/O(n). Frequencies answer counts; earliest indices answer longest spans. [Hashing lesson](../03-hashing/05-prefix-relations/README.md) gives that contrast and extra paired traces. Independent quadratic scans validate both algorithms, including long-target boundaries.

## 9. Sparse sweep

For[1,4),[2,5),[5,7), grouped events1:+1,2:+1,4:−1,5:0,7:−1 create positive slabs[1,2):1,[2,4):2,[4,5):1,[5,7):1. Sum positive lengths6; peak2. Touching[1,3),[3,5) gives net0 at3, peak1 and union4. Empty intervals are skipped. Slabs retain event boundaries even if adjacent activity is equal; they are not claimed to be a minimal merged list.

Before applying the current event, previous active describes the preceding coordinate gap. Measure that gap only if active>0; then apply the grouped delta and update peak for the next half-open gap. This separates union length from overlap count and avoids a false simultaneous meeting at end/start ties. Exact full[MIN_LONG,MAX_LONG) distance is2^64−1; convert endpoints to BigInteger before subtracting.

Full [SweepLine.java](examples/SweepLine.java), O(n log n+s) time/O(n+s) space for s event slabs. Long-domain distances/union remain about65 bits, unlike arbitrary prefix-product growth. [DifferenceSweepChecks.java](tests/DifferenceSweepChecks.java) independently counts unit cells on small integer intervals and verifies every slab/peak/union plus extreme endpoints. Weighted passenger intervals require passenger deltas; the unit-count shared method is not silently claimed to implement that adaptation.

[Lessons](README.md) · [Exercises](EXERCISES.md) · [Adapters](leetcode-solutions/README.md)
