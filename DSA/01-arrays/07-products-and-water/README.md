# Exclusion products and trapped water: prefix information versus two boundaries

## A — Two different problems

Product-except-self returns, for each index, the product of every other element. It does not ask for a contiguous range optimum, and dividing a total product fails on zeros and can overflow an unnecessary intermediate. Trapping rainwater asks how much volume is held above each unit-width nonnegative bar, constrained by the tallest walls on both sides. Both can start with prefix/suffix information, but their arithmetic and invariants differ.

Prerequisites are prefix scans, signed fixed-width ranges, and monotone pointers. Product output includes the empty product1 for a single element. Water output is0 for empty or too-short landscapes; negative heights are rejected.

## B — Mathematical basis

### Exclusion product

For each i, output[i]=product(values[0..i)) × product(values(i..n)). Prefix/suffix products avoid rescanning every exclusion set. Zeros need a separate count: at least two zeros make every output zero; exactly one zero leaves only that zero index potentially nonzero. With no zeros, output sign is total negative parity XOR current-value sign.

The Java implementation extends the ordinary prefix/suffix method to the entire signed-long output range. Magnitudes are stored as **negative** longs: −1 represents magnitude1, and Long.MIN_VALUE can represent magnitude2^63. A positive long cannot represent that last magnitude. This avoids falsely rejecting a legal negative Long.MIN_VALUE output. Intermediate required magnitudes larger than2^63 cannot become smaller later because every nonzero integer factor has absolute value≥1. Checked overflow therefore signals an unsupported output magnitude, not an avoidable full-product calculation.

### Water height

For bar i, water[i]=min(maxHeightOnLeftIncludingI,maxHeightOnRightIncludingI)−height[i]. The nonnegative heights ensure a nonnegative result. Prefix maxima compute both walls directly. For two pointers, maintain maxima of already processed left/right sides. If leftMax≤rightMax, the left side can be finalized: if the next bar is below leftMax, a sufficient right wall already exists; if it exceeds leftMax, it contributes zero water and becomes the new wall. The symmetric argument handles rightMax<leftMax. Each decision finalizes one bar, proving termination and preventing double-counting.

## C — State sketches

```text
Exclusion i=2: [a0 a1] | skip a2 | [a3 a4]
              left prefix       right suffix

Water bars:    3 0 2 0 4
Water above:   0 3 1 3 0   => volume7
```

The product result array is initially used to store negative prefix magnitudes, then overwritten from right to left with final signed outputs. The water scan stores only two boundaries and maxima.

## D — Algorithms

For products, count zeros. Handle the zero cases; otherwise compute negative prefix magnitudes into the output and total sign parity, then sweep right-to-left with negative suffix magnitude. Combine magnitudes without producing a positive2^63; apply the final sign using checked negation where positive output is required. Never compute the full n-factor product merely to produce n−1-factor outputs.

For water, either build left/right max arrays and sum their minima, or scan inward using the smaller known maximum as described above. Validate every height before accumulation. A long stores the total volume.

## E — Java implementations

[ArrayAlgorithms.productExceptSelf](../examples/ArrayAlgorithms.java) contains the zero/signed-magnitude algorithm. [ArrayFamilies.java](../examples/ArrayFamilies.java) contains `trappedWaterPrefix` and `trappedWater`. The brute-force water oracle scans both directions at every bar inside [ArrayFamiliesChecks.java](../tests/ArrayFamiliesChecks.java). [ProductExceptSelfChecks.java](../tests/ProductExceptSelfChecks.java) independently multiplies each exclusion set with BigInteger and checks exact result versus required overflow.

Run the root verification script with `DSA_JAVA_HOME` pointing to a Java17 installation. Outputs or checked failures, not silent wraparound, define the numeric contract.

## F — Two dry runs per main algorithm

### Products: `[1,2,3,4]`

After the prefix pass, output storage contains negative magnitudes `[-1,-1,-2,-6]`; total negative parity is false.

| i descending | Stored negative prefix | Negative suffix before | Combined negative magnitude | Final output[i] | Suffix after |
|---:|---:|---:|---:|---:|---:|
| 3 | −6 | −1 | −6 | 6 | −4 |
| 2 | −2 | −4 | −8 | 8 | −12 |
| 1 | −1 | −12 | −12 | 12 | −24 |
| 0 | −1 | −24 | −24 | 24 | unchanged |

Return `[24,12,8,6]`. The full product is not needed as a separate value.

### Products: one zero and a signed boundary

Input `[Integer.MIN_VALUE,Integer.MIN_VALUE,2,-1,0]`. Four nonzero factors have product Long.MIN_VALUE, which is legal; intermediate positive magnitude2^63 would not fit as a positive long. The negative-magnitude accumulator goes−1→−2^31→−2^62→−2^63→−2^63. Sign parity goes false→true→false→false→true. Only the zero index receives−2^63; other outputs are0. With two zeros all outputs are0 without multiplying the nonzero factors. With single-element `[0]`, the only exclusion product is1.

### Water: `[3,0,2,0,4]`

| Processed index | leftMax/rightMax before | Selected side | New maximum | Added | Total |
|---:|---|---|---:|---:|---:|
| 0 | 0/0 | left | left3 | 0 | 0 |
| 4 | 3/0 | right | right4 | 0 | 0 |
| 1 | 3/4 | left | left3 | 3 | 3 |
| 2 | 3/4 | left | left3 | 1 | 4 |
| 3 | 3/4 | left | left3 | 3 | 7 |

### Water: monotone landscape

For `[1,2,3]`, process left0 (max1,add0), right2 (max3,add0), then left1 (new max2,add0). No trapped volume. Empty input validates no heights and returns0. `[MAX,0,0,MAX]` holds4294967294 units, showing why total must use long.

## G — Multiple approaches

Exclusion products: rescan every other element for O(n²) time; use prefix/suffix arrays for O(n) time and O(n) working storage; reuse output plus one suffix for O(n) time/O(1) scalar workspace. A “total product then divide” shortcut is neither zero-safe nor full-range-safe. The original code handles zeros and signed magnitudes explicitly rather than relying on an unstated bounded-product assumption.

Water: repeated per-index wall scans cost O(n²); prefix/suffix maxima reduce to O(n) time with O(n) auxiliary arrays; two boundaries keep O(n) time and reduce working memory to O(1). All three approaches are available in original Java implementation/oracle code, so a learner can compare outputs on the same tests.

## H — Complexity

Product scans are Θ(n) fixed-width operations and output O(n), with constant scalar workspace beyond that output. Checked magnitude operations stay within a bounded long range or throw; no unbounded multiplication is claimed. The BigInteger test oracle has different bit costs and is not the production complexity model.

Prefix-water work is Θ(n) time and O(n) extra storage. Pointer-water validates then processes each bar once, Θ(n) time and O(1) workspace. n int heights can produce a total above int range but within long for practical/representable array sizes. Neither algorithm recurses.

## I — Recognition

“Everything except this index” suggests separating left and right contributions, provided the operation supports that decomposition. “Water between bars” suggests local wall minima; it is not the same objective as container-with-most-water, which chooses two endpoints and an area. Dividing by an element requires invertibility and nonzero input; do not assume it for arbitrary integer arrays.

## J — Common mistakes

Computing an unnecessary full product can overflow when every output fits. Zero handling must distinguish one from multiple zeros. `Math.abs(Integer.MIN_VALUE)` overflows int; the implementation first promotes to long. A magnitude2^63 is legal only for a negative long result. Water accumulation must compare the smaller boundary, not simply add the tallest wall. Confusing water with maximum-container area gives different answers and proof requirements.

## K — Practice

| Candidate official link | Reported difficulty* | Pattern | Priority | Time | Status |
|---|---|---|---|---|---|
| [238. Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) | Medium | Prefix/suffix exclusion | Must Do | 35 min | Not Started |
| [42. Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/) | Hard | Wall minima/two boundaries | Must Do | 50 min | Not Started |
| [11. Container With Most Water](https://leetcode.com/problems/container-with-most-water/) | Medium | Related but different endpoint objective | Must Do | 30 min | Not Started |

*Official metadata/access remains unverified. See [the recorded candidate catalog](../../problems.json); do not treat the container task as solved by the trapping-water implementation.

## L — Worked numeric debugging example

Candidate [238. Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) motivates exclusion products. This example extends the standalone numeric contract to long outputs; the [judge wrapper](../leetcode-solutions/238/Solution.java) uses checked int narrowing. For three Integer.MAX_VALUE inputs, every requested two-factor output is4611686014132420609, which fits long, but the full three-factor product does not. A routine that multiplies all values before exclusion fails unnecessarily. The corrected code computes only bounded prefix/suffix magnitudes and returns all three outputs. Additional independent BigInteger tests distinguish real output overflow from unnecessary intermediate overflow, including Long.MIN_VALUE and zero cases.

## M — Exercises

1. Implement exclusion products without division, state zero/range behavior, and compare with a BigInteger exclusion oracle on small arrays containing0,±1,±2 and integer extremes.
2. Implement all three water approaches and compare generated landscapes, including a monotone case and wide zero valley between Integer.MAX_VALUE walls.

Complete production code and independent oracle answers are linked in [SOLUTIONS.md](../SOLUTIONS.md).

## N — Interview questions

**Why not divide?** Zeros and unnecessary full-product overflow. **Why negative magnitudes?** The signed range includes−2^63 but not+2^63. **Why can one water side be finalized?** The other known wall is already tall enough for the smaller maximum. **Follow-up:** return per-index water or extend a two-dimensional terrain, which needs a different frontier algorithm.

## O — Revision

Separate exclusion decomposition from wall minima; count zeros; preserve signed range; process a bar once. Five checks: derive prefix/suffix products, trace one zero, explain the MAX³ counterexample, prove the smaller-wall step, and distinguish container area from trapped volume.

References: [Java17 Math API](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/Math.html) is a reference target with direct page access unverified; used APIs are compiler/runtime checked in the actual Java17 run. [Research receipts](../../REFERENCES.md).

[Previous: intervals](../06-intervals/README.md) · [Chapter home](../README.md) · [Main handbook](../../README.md) · [Next: array practice](../PROBLEMS.md) · [Practice](../PROBLEMS.md)

[Self-contained judge wrappers](../leetcode-solutions/README.md) are compiled in isolation. Official current constraints and online acceptance remain unverified.

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [57. Insert Interval](https://leetcode.com/problems/insert-interval/) | Medium | Array | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#57) | Not Started |
| [994. Rotting Oranges](https://leetcode.com/problems/rotting-oranges/) | Medium | Breadth-First Search, Array, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#994) | Not Started |
| [417. Pacific Atlantic Water Flow](https://leetcode.com/problems/pacific-atlantic-water-flow/) | Medium | Depth-First Search, Breadth-First Search, Array, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#417) | Not Started |

[Previous lesson](../06-intervals/README.md) · [Next lesson](../08-cyclic-and-permutation/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
