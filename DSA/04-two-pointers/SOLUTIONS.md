# Two Pointers — separate worked answers

Attempt [EXERCISES.md](EXERCISES.md) first. Each source link contains complete Java17 code; linked shared array/string implementations avoid conflicting duplicate versions of the same algorithm. Local execution is not online acceptance.

## 1. Sorted pair existence

Maintain remaining candidates inside[left,right]. If endpoint sum is low, every available partner with left is at most current right and therefore also too low; discard left. If high, every partner with right is at least current left and therefore too high; discard right. Equal returns true. The loop uses left<right to enforce distinct positions. Empty/single arrays return false. Promote before sum; two MAX_VALUEs match4294967294L.

Full `hasPairSumSorted`: [TwoPointerPatterns.java](examples/TwoPointerPatterns.java), O(n) time/O(1) workspace on trusted sorted input. [Adapter167](leetcode-solutions/167/Solution.java) returns1-based indices, a different output contract, while preserving the same proof.

## 2. General k-sum

Clone/sort input. Fix each distinct value at one recursion depth and solve its strict suffix for k−1; use endpoint pair enumeration at k2. Skip equal fixed choices at the same depth and equal endpoint values after emitting; repeated values at different depths remain legal positions. Min/max remaining sums prune impossible targets before recursive subtraction. Copy each completed path so backtracking cannot change results.

For[-1,0,1,2,-1,-4],k3,target0 return[[-1,-1,2],[-1,0,1]]. For[1,0,-1,0,-2,2],k4,target0 return[[-2,-1,1,2],[-2,0,0,2],[-1,0,0,1]]. Four zeros with k3 produce just[0,0,0]. k>n returns empty; k1 rejects. Large feasible int-value sums use long; Long.MAX_VALUE targets prune as impossible.

Full `kSum`/`search`: [PointerApplications.java](examples/PointerApplications.java). Fixed-k work O(n log n+n^(k−1)+k*u), with O(n+k) workspace and O(k*u) outputs. Variable k retains its factors/combinatorial growth; large recursion depths can overflow the Java stack. Independent mask enumeration compares k2..5 on short arrays and checks lexicographic output/input immutability.

## 3–4. Same-direction output boundaries

Unique[1,1,2,2,3] returns3/prefix[1,2,3]. At-most2 on[1,1,1,2,2,3] returns5/prefix[1,1,2,2,3]. The write prefix already contains the processed answer; sortedness makes comparing current with retained[write−limit] sufficient to detect an already-full duplicate group. Limit0 returns0 and negative rejects. Every write is at/before read, preserving unread input. Full code: [TwoPointerPatterns.java](examples/TwoPointerPatterns.java), [PointerApplications.java](examples/PointerApplications.java); O(n)/O(1).

Predicate partition[3,-1,2,-2], negatives first, swaps to[-1,-2,2,3], boundary2; rejected3/2 reversed order. It is in-place O(n)/O(1), not stable. A copy-stable alternative writes all accepted values in original order then all rejected in original order into a new O(n) array. Full generic routines, stable filter/move-zero and tests are in [ArrayBasics.java](../01-arrays/examples/ArrayBasics.java) and [its dedicated lesson](../01-arrays/01-array-foundations/README.md). Dutch colors maintain three regions plus unknown suffix and must reclassify a value swapped from the right; [complete source](../01-arrays/examples/ArrayAlgorithms.java), [proof/traces](../01-arrays/03-partition-selection/README.md).

## 5. Mirrored text

Exact units abba compare a/a and b/b, true; abca fails b/c. Empty is true. Emoji 😀 consists of unequal surrogate units but one point, so its unit palindrome is false and point palindrome true. Neither method applies normalization/casing/filtering. Full `palindromeUnits`/`palindromeCodePoints`: [StringBasics.java](../02-strings/examples/StringBasics.java), [dedicated explanation](../02-strings/02-frequency-order/README.md). Unit scan O(n)/O(1); point validation/conversion O(n)/O(n).

## 6–7. Container versus rain water

Container[1,8,6,2,5,4,8,3,7] has best49 at indices1/8. Any narrower pair retaining the shorter endpoint has no greater limiting height and smaller width, so that endpoint can be discarded. Equal-height[3,3,3] gives6. [MAX,0,MAX] gives4294967294L; empty/single0; negative heights reject. Full `maxContainer`: [PointerApplications.java](examples/PointerApplications.java), O(n)/O(1). Brute tests enumerate every pair.

Rain water instead sums per-bar min(left maximum,right maximum)−height. [2,0,2] traps2; [3,2,1] traps0. A smaller known boundary maximum allows finalizing that side's bar because the opposite side is already high enough; this is not a width proof. Full `trappedWater` and `trappedWaterPrefix`: [ArrayFamilies.java](../01-arrays/examples/ArrayFamilies.java), with complete normal/edge traces and brute-oracle validation in [the water lesson](../01-arrays/07-products-and-water/README.md). Both O(n) time; pointer workspace O(1), prefix storage O(n).

## 8. Forward/backward merge

Forward choose the smaller unread head, taking first on ties, then append remainder. [1,3]/[2,4] yields[1,2,3,4]. New output costs O(m+n) time/space. Backward with first[1,3,0,0],m2 and second[2,4],n2 writes4,3,2 into positions3,2,1; first1 remains correct. Writing forward would destroy unread first values. Backward takes second on ties, matching first-source-before-second-source stability when equal payloads have identities.

Full `mergeSorted` and `mergeIntoFirst`: [PointerApplications.java](examples/PointerApplications.java). Backward O(m+n)/O(1), assumes sorted meaningful prefixes and distinct arrays, rejects invalid counts/capacity/alias. Empty second leaves first unchanged; empty first prefix copies second. Placeholder zeros outside the meaningful prefix are capacity, while actual prefix zeros remain data. Tests compare with concatenation-and-sort.

## 9–10. Fast/slow identity

For finite A→B→C→D→null, one/two-step rounds yield B/C then C/null, returning upper middleC. Null returns null, singleton its head. The same traversal detects reference meetings in cycles and middleAcyclic rejects instead of claiming a finite middle.

For A→B→C→D→E→C, rounds B/C, C/E, D/D detect a meeting atD. Reset one pointer toA, keep other atD, move together: B/E then C/C, giving entryC. With tail μ and cycle λ, meeting time t satisfies t≡0(mod λ), so the meeting offset is−μ modulo λ; another μ steps reaches entry. For self-loopA, first movement meetsA and second phase takes0 steps. Compare references, not payload values; equal-valued distinct finite nodes are not a cycle.

Full `cycleEntry` and `middleAcyclic`: [FastSlowPointers.java](examples/FastSlowPointers.java), O(μ+λ) cyclic/O(n) finite time and O(1) workspace. [FastSlowChecks.java](tests/FastSlowChecks.java) compares every last-link target through length80 to an IdentityHashMap visited oracle, checks finite middles and cyclic rejection. The source never changes list links. Conventional adapters141/142/876 use a temporary ListNode fixture during local validation.

[Lessons](README.md) · [Exercises](EXERCISES.md) · [Adapters](leetcode-solutions/README.md)
