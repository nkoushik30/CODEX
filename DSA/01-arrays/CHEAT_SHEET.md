# Arrays — invariants and contract cheat sheet

Use this after the detailed lessons. It summarizes algorithms; it does not replace their proofs or mark learner progress.

| Family | Invariant / formula | Time | Extra storage / limitation |
|---|---|---|---|
| Fixed versus dynamic | Logical size can differ from backing capacity | get O(1), dynamic append amortized O(1) | Resize can take O(n); growth policy is implementation-specific. |
| Nonempty subarrays | n(n+1)/2 index intervals | O(1) fixed-width count | Copying all value arrays costs Θ(n³) elements. |
| Positional subsets/subsequences | Each index take/skip→2^n | Count uses O(n) output bits | Equal values can produce duplicate printed outputs. |
| Frequency map | Count current prefix exactly | Expected O(n) | O(d) distinct keys; no iteration order guarantee. |
| Bounded counters | index=value−min, validate width in long | O(n+W) | O(W), unsuitable for sparse huge domain. |
| Missing0..n XOR | Present values cancel with full index range | O(n) | Trusted O(1); checked uniqueness uses O(n). |
| Stable compaction | write≤read; retained prefix preserves order | Θ(n) | O(1); logical length matters. |
| Reversal | Outside[left,right] already final | Θ(n) | O(1) in place; copied variant O(n). |
| Right rotation | AB→BA with three reversals | Θ(n) nontrivial | O(1); handle empty before floorMod. |
| Predicate partition | true / unknown / false | Θ(n) | O(1), unstable; stable copy O(n). |
| DNF | zeros / ones / unknown / twos | Θ(n) | O(1), validate0/1/2. |
| Quickselect | Target rank remains in active interval | Expected O(n) random pivots; worst O(n²) | O(1) iterative; output array need not be sorted. |
| Majority voting | Cancel unlike pairs, verify survivor | Θ(n) | O(1); balance is not true frequency. |
| General threshold | At most k−1 candidates, then verify | Expected O(n)+output sort | O(min(n,k)); strict count>n/k. |
| Maximum subarray sum | E(i)=max(a[i],E(i−1)+a[i]) | Θ(n) | O(1); initialize nonempty state from first value. |
| Maximum product | Track max/min ending at i | Θ(n) fixed-width model | Checked long overflow can reject unsupported states. |
| Merge intervals | Sorted processed union normalized | O(n log n) | O(n) copy/output; closed endpoint equality overlaps. |
| Insert/intersect normalized ranges | Strict-before/overlap/after; smaller end advances | O(n), O(m+n) | O(output), validates normalized inputs. |
| Product except self | Prefix excluding i × suffix excluding i | Θ(n) | Output O(n), scalar workspace O(1); explicit zero/signed range handling. |
| Trapped water | min(leftWall,rightWall)−height | Θ(n) | Prefix arrays O(n); two maxima/pointers O(1). |
| Cyclic placement | Valid positive v goes to v−1; skip duplicate home | Θ(n) | O(1), mutates; missing answer≤n+1. |
| Next permutation | Rightmost ascent, smallest successor, minimal suffix | O(n) worst, O(1) best | O(1); wrap reverses to first arrangement. |
| Matrix spiral | Unvisited rectangle shrinks after guarded sides | O(R+RC) | Output O(RC), scalar O(1). |
| Square rotation | (r,c)→(c,n−1−r) | Θ(n²) | O(1); rectangular copy requires output storage. |
| Matrix search | Global row-major vs row/column order differ | O(R+log(RC+1)) / O(R+C) | Includes rectangular-shape validation. |
| 2D prefix | P[r2,c2]−P[r1,c2]−P[r2,c1]+P[r1,c1] | Build O(R+RC), query O(1) | O(RC) table; static snapshot. |

## Numerical habits

Promote before multiplication/index addition. Distinguish int output from a standalone long extension. Product magnitudes can exceed long even when sums cannot; use checked arithmetic or an explicitly arbitrary-precision contract. The exclusion-product code permits legal negative2^63 without inventing positive2^63 and avoids an unnecessary full product.

## Mutation and ownership

Compaction returns a logical prefix. Selection/partition do not promise sorted output. Array-returning copies and interval results own their data; do not infer that mutating a result changes input. Predicate callbacks must obey purity/determinism. Invalid-domain color validation precedes mutation; other APIs document whether invalid inputs can leave partial rearrangements.

## Fast pattern decisions

Contiguous maximum→endpoint state; original-index pair→hashing; sorted pair→two pointers; one rank→selection; strict frequency threshold→voting; small label set→classification; bounded missing positive→home placement; static rectangle queries→prefix table. Confirm each assumption rather than relying on keywords.

[Detailed chapter](README.md) · [Worked answers](SOLUTIONS.md) · [Practice](PROBLEMS.md) · [Revision](REVISION.md)
