# Sliding Window — separate worked answers

Attempt [EXERCISES.md](EXERCISES.md) first. Sources are complete original Java17; shared Strings code retains its existing proof/tests rather than introducing conflicting copies. Official current problem metadata/access and online acceptance remain unverified.

## 1. Fixed width

Initialize the first actual width-w sum and best. Each move adds incoming/removes outgoing. [2,-1,5,1],w2 gives1,4,6→best6. [-5,-2,-3],w2 gives−7,−5→best−5, demonstrating why best0 fails. Width1 chooses one value and width n the whole sum. Invalid widths reject. Full `maxFixedWindowSum`: [WindowPatterns.java](examples/WindowPatterns.java), O(n)/O(1).

For maximum average, every candidate has the same positive denominator, so maximize exact long sum then divide as double. [1,12,-5,-6,50,3],w4 has sums2,51,42 and best12.75. [Adapter643](leetcode-solutions/643/Solution.java) performs floating-point division after the maximum, avoiding integer truncation. Floating output uses the normal double approximation contract.

## 2. Shortest nonnegative threshold

On[2,3,1,2,4,3],target7, the first complete window length4 shrinks; subsequent complete suffixes improve best to3 then2 from[4,3]. Once a window becomes too small after deletion, removing more nonnegative elements cannot restore it, so the shrink stopping point is safe. Zeros[0,0,5],target5 remain valid through two zero removals and reveal length1. No positive-target answer returns0; target≤0 permits empty length0; negative inputs reject before that branch.

Full `minimumLengthNonnegative`: [WindowApplications.java](examples/WindowApplications.java), Θ(n)/O(1). The scalar best0 sentinel does not conflate a legitimate maximum-int positive length with missing. Independent quadratic sums validate generated cases. This method's empty policy differs intentionally from signed nonempty shortest below.

## 3–4. Distinct validity and counts

For eceba,K2, longest ece has length3; b forces left past the first e and c, leaving eb, then a forces ba. K0 removes every new unit and returns0. Full `longestAtMostKDistinct`: [WindowPatterns.java](examples/WindowPatterns.java), O(n+65,536) time/O(65,536) storage. Negative K rejects. Units are not code points/graphemes.

For arrays maintain positive value frequencies and remove keys reaching0. After shrinking to distinct≤K, all right−left+1 suffixes ending here qualify; earlier removed starts cannot become valid by adding more symbols. Exactly K is countAtMost(K)−countAtMost(K−1), a difference of nested sets, not optimal lengths.

[1,2,1],K2 gives atMost2=6,atMost1=3→exact2=3. [1,2,1,2,3],K2 gives12−5=7. [1,1],K1 gives3−0=3. At-most negative and exactly nonpositive bounds return0 for these nonempty-array counting APIs. Full `countAtMostDistinct`/`countExactlyDistinct`: [WindowApplications.java](examples/WindowApplications.java), expected O(n)/O(d) space under hash assumptions. Long counts support quadratically many ranges; independent enumeration uses fresh sets.

## 5. Fixed permutations and all starts

Deficit need=patternCount−windowCount, remaining=sum positive deficits. On entry, satisfy one remaining occurrence only if its previous need>0; on removal, lose one only if the incremented need>0. Keep window length exactly m before testing. At remaining0 and width m, no surplus symbols can coexist with missing required positions, so counts match exactly.

ab/eidbaooo succeeds on ba starting3; aa/ab fails despite a being present. All starts for abc/cbaebabacd are[0,6], for ab/abab are[0,1,2]. Empty pattern matches all boundaries; existence stops at boundary0, while collecting against abc returns[0,1,2,3]. Full `containsPermutation` and `permutationStarts` share `visitPermutationStarts` in [WindowApplications.java](examples/WindowApplications.java). The visitor requests early termination only for existence; collection records every match and continues. Complexity O(n+m+σ+output), O(σ) working space plus output. Direct sorted-substring oracles validate both APIs independently.

## 6. Minimum cover

Unlike exact-width permutations, a cover permits surplus copies. Expand until all target occurrences are present, then record/shrink while complete. ADOBECODEBANC/ABC returns BANC; AAABBC/AABC returns AABBC, retaining two A's. a/aa has no answer; aa/aa needs both; empty target returns empty.

Full `minimumWindow`: [StringWindows.java](../02-strings/examples/StringWindows.java), [dedicated A–O proof/traces](../02-strings/05-sliding-windows/README.md), [separate answers](../02-strings/SOLUTIONS.md). O(n+m+65,536) time/O(65,536) auxiliary counters plus output. UTF-16 unit offsets and leftmost shortest ties remain explicit. Independent map/range tests are executed by the full validator.

## 7. Positive exact product

For incoming v<K, shrink until product≤(K−1)/v before multiplication; then product*v is both<K and long-safe. If v≥K, every crossing range is invalid because other factors≥1, so reset. Each valid window contributes every suffix, length right−left+1. [10,5,2,6],K100 adds1,2,2,3→8. Product100 is excluded by strict inequality. [1,1],K2 contributes3; K≤1 gives0 after validating all factors positive.

Three MAX_VALUE factors exceed long when multiplied together. The guard removes an earlier factor before that third multiply. Full `countProductLessThan`: [WindowApplications.java](examples/WindowApplications.java), Θ(n)/O(1). [WindowChecks.java](tests/WindowChecks.java) compares every tested product with exhaustive BigInteger multiplication at extreme thresholds. Zero/negative factors reject; extending this domain requires new reasoning rather than suppressing division errors.

## 8. Monotonic extrema

Store increasing indices and decreasing values for maxima (increasing for minima). Expire front≤right−width. Remove dominated tails before appending: a newer at-least-as-large max candidate is better and lasts longer, so removed tails cannot win later. Drop equal older candidates deliberately. Each index enters/leaves once, giving amortized O(n), O(width) candidates plus output.

[1,3,-1,-3,5,3,6,7],w3 maxima[3,3,5,5,6,7], minima[-1,-3,-3,-3,3,3]. [4,4,4],w2 keeps the newest equal index and gives[4,4]. Increasing[1,2,3],w2 minima[1,2] demonstrate front expiry even without tail pops. Width1 echoes values, width n gives one extreme, invalid widths reject.

Full `windowMax`/`windowMin`/`extrema`: [WindowApplications.java](examples/WindowApplications.java), [complete trace/proof](05-monotonic-deque/README.md). Independent direct rescans test every width of each generated array. One update can pop many entries; “amortized constant” is not a per-update worst-case guarantee.

## 9. Signed failure and prefix dominance

Ordinary shortest-sum[1,-1,5],target5 records length3, removes1→sum4 and stops, missing[5] length1 because removing−1 would increase sum. Fixed-size sums remain correct with signs; variable monotone feasibility is what fails.

Use prefix P and start candidates with increasing indices/strictly increasing values. At each end, qualifying front start gives its shortest possible completion; pop after recording since later completions only lengthen it. Pop tails with prefix≥current prefix because the newer start is at least as good in sum and shorter in length for all future ends. Query before appending current end to enforce nonempty ranges.

Prefixes0,1,0,5: end2 prefix0 dominates indices1 and0; end3 qualifies start2 with length1. For[-2,-1],target−1, final prefix−3 minus prefix−2 yields length1; target0 has none. Empty has no nonempty answer even for target≤0. Full `shortestSignedAtLeast`: [WindowApplications.java](examples/WindowApplications.java), O(n)/O(n). Prefix differences are actual int-array range sums and fit long; comparison needs no overflowing target subtraction. [Adapter862](leetcode-solutions/862/Solution.java) converts missing0 to conventional−1.

[Lessons](README.md) · [Exercises](EXERCISES.md) · [Judge adapters](leetcode-solutions/README.md)
