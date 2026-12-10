# Matrix traversal, rotation, search and two-dimensional prefixes

## A — Representation and contracts

A Java int[][] is an array of row references, not one guaranteed contiguous rectangular block. Rows can have different lengths or be null. These algorithms require a rectangular matrix and validate that shape; square in-place rotation additionally requires row count=column count. An empty matrix or rows of length zero are supported where a meaningful empty result exists.

Use a flattened index only when the representation and ordering permit it. Traversal decides visit order; rotation changes coordinates; searching relies on a monotone order; prefix sums preprocess repeated immutable rectangle queries. They are separate operations, not one generic “matrix pattern.” Prerequisites are row/column bounds, loops and half-open intervals.

## B — Invariants and mathematical reasoning

### Spiral layers

Maintain the unvisited rectangle bounded by top,bottom,left,right. Emit its top row, right column, bottom row if one remains, then left column if one remains; shrink each boundary after its side is consumed. Before each outer loop, all cells outside those boundaries have been emitted exactly once. Guards before bottom/left prevent duplicated cells when only one row/column remains. The unvisited area strictly shrinks.

### Clockwise rotation

A cell(r,c) in an R×C matrix moves to(c,R−1−r), producing a C×R result. For square matrices, transpose maps(r,c)→(c,r); reverse each row maps(c,r)→(c,n−1−r), composing the desired rotation without an additional matrix. Rectangular rotation generally changes row lengths, so use the copied version instead of forcing an in-place square template.

### Two search contracts

If the entire row-major sequence is ascending, flattened index k maps to row=k/cols, column=k%cols, and ordinary lower-bound binary search applies. Merely sorting every row and every column is weaker: `[[1,4],[2,5]]` has sorted rows/columns but flattened sequence1,4,2,5 is not sorted. Binary search on that flattened sequence is invalid.

For sorted rows/columns, start top-right. If current<target, every remaining value to its left in that row is also too small, so discard the row. If current>target, every remaining value below in that column is also too large, so discard the column. Each step removes one row or column while preserving every possible target location.

### Prefix sums

Define P[r][c] as the sum of matrix rows[0,r), columns[0,c), with an all-zero padded row/column. The implementation accumulates each current row prefix and adds the sum above it; these areas are disjoint. A half-open query[r1,r2)×[c1,c2) is:

`P[r2][c2] − P[r1][c2] − P[r2][c1] + P[r1][c1]`.

The two subtractions remove top/left excess; their shared overlap was removed twice, so add it back. Negative cells are valid. The matrix must remain unchanged relative to the built table for answers to reflect current data.

## C — Coordinate and prefix sketches

```text
Clockwise copy:
1 2 3       4 1
4 5 6   ->  5 2
            6 3

Prefix for [[1,2],[3,4]]:
0 0  0
0 1  3
0 4 10
```

A flat row-major search requires row-boundary ordering too. A two-axis staircase search requires both row and column ordering, without requiring that additional boundary relation.

## D — Procedures

Spiral: validate shape; initialize four inclusive boundaries; emit/shrink guarded sides until rectangle empty. Rotation: validate square, transpose upper-triangle pairs, reverse each row; or allocate C×R and copy using the coordinate formula. Row-major search: lower-bound over long indices[0,R·C), then check equality. Staircase: start(0,C−1), compare, move left/down. Prefix: allocate(R+1)×(C+1), accumulate checked long values, then answer validated half-open bounds using inclusion-exclusion.

## E — Complete Java

[ArrayFamilies.java](../examples/ArrayFamilies.java) implements `spiral`, `spiralCoordinates`, `rotateClockwise`, `rotateClockwiseCopy`, `searchRowMajor`, `searchRowsAndColumns`, `prefix2D`, and `rectangleSum`. Shape is validated; sortedness is a **caller precondition**, not rechecked by a full matrix scan. Search algorithms must only be used with their stated ordering. Prefix construction/query arithmetic uses checked long operations; unsupported prefix/intermediate ranges throw rather than wrap.

[ArrayFamiliesChecks.java](../tests/ArrayFamiliesChecks.java) uses an independent visited-cell spiral oracle, coordinate-rotation checks, brute membership, and exhaustive rectangle sums on small generated matrices. Run the root script with an actual Java17 JDK.

## F — Normal and boundary traces

### Spiral normal3×3

For `[[1,2,3],[4,5,6],[7,8,9]]`:

| Frame | Side emitted | Values | Unvisited boundaries after |
|---:|---|---|---|
| 1 | top row | 1,2,3 | top1,bottom2,left0,right2 |
| 2 | right column | 6,9 | top1,bottom2,left0,right1 |
| 3 | bottom row | 8,7 | top1,bottom1,left0,right1 |
| 4 | left column | 4 | top1,bottom1,left1,right1 |
| 5 | inner top row | 5 | rectangle becomes empty |

Return `[1,2,3,6,9,8,7,4,5]`.

### Spiral single row/empty

For `[[1,2,3,4]]`, top emits all four values and increments top beyond bottom. Right/bottom/left loops emit nothing further; return `[1,2,3,4]` once each. Empty input returns[] and a single column is similarly consumed without repeating cells. The bottom/left guards prevent a duplicate traversal of the already emitted row/column.

### Rotation normal and singleton

`[[1,2],[3,4]]` transposes to`[[1,3],[2,4]]`, then row reversals give`[[3,1],[4,2]]`. Cell(1,0), value3, lands at(0,0), matching(c,n−1−r). For `[[7]]`, no transpose swap or row swap is needed; it remains7. The rectangular2×3 copy in C produces3×2 and preserves input; attempting the square in-place method on it is rejected.

### Row-major binary search normal

Matrix `[[1,3,5],[7,9,11]]`, target9:

| lo,hi exclusive | mid | Mapped cell/value | Update |
|---|---:|---|---|
| 0,6 | 3 | (1,0)=7 | lo4 |
| 4,6 | 5 | (1,2)=11 | hi5 |
| 4,5 | 4 | (1,1)=9 | hi4 |

Boundary4 equals target, so true. For target6 the boundaries go(0,6)→(0,3)→(2,3)→(3,3); value7 at index3 is not6, so false. Zero columns return false before division by column count.

### Staircase normal and ordering counterexample

For `[[1,4],[2,5]]`, target2: start(0,1)=4>2, move left to1<2, move down to(1,0)=2 and succeed. For target3:4→1→2→outside rows, false. This very matrix would violate `searchRowMajor`'s precondition; failure of flattened search there is not a counterexample to the valid-contract binary-search proof.

### Prefix normal

The padded table in C gives bottom-row query[1,2)×[0,2):10−3−0+0=7. Right-column query[0,2)×[1,2):10−0−4+0=6. A zero-height/zero-width rectangle returns0 algebraically. These half-open endpoints map directly to the Java method signature.

### Prefix negatives/empty

For `[[-1,2],[3,-4]]`, prefix rows are `[0,0,0]`, `[0,-1,1]`, `[0,2,0]`. Full query gives0; bottom-right single cell gives0−1−2+(−1)=−4. An empty matrix creates a1×1 zero table, and query(0,0,0,0) returns0. Out-of-bounds or reversed query limits are rejected.

## G — Baselines and useful optimizations

A visited-cell spiral simulation stores a boolean grid and moves directions when blocked; it is a useful O(RC)-space oracle. Four boundaries remove that storage while preserving visit order. Rotation by copying is simplest and works for rectangles; square transpose/reverse reduces auxiliary space. Search by scanning all cells costs O(RC); flattened binary search improves it only under global row-major order, while staircase uses the weaker row/column order. Repeated rectangle scans cost O(area) each; one prefix preprocessing pass supports O(1) queries, trading storage and immutability assumptions.

## H — Complexity including validation

Shape validation costs O(R), not O(RC). Spiral visits each cell once: O(R+RC) time, O(1) scalar workspace beyond O(RC) output. Square in-place rotation takes Θ(n²) time/O(1) workspace; rectangular copy takes O(R+RC) time/O(RC) result storage. Row-major search costs O(R+log(RC+1)) including shape validation, rather than claiming the whole method is unconditionally logarithmic. Staircase costs O(R+C), including shape validation. Prefix construction is O(R+RC) time/O((R+1)(C+1)) storage; query is O(1) fixed-width arithmetic. No recursion is used.

An empty-width matrix may have R empty row objects, so validation can still cost Θ(R) even though RC=0. Exact Java row-object byte counts are JVM-dependent and not asserted.

## I — Recognition

Spiral order suggests boundary peeling. Ninety-degree square rotation suggests transpose+reverse. Ordered matrix search requires identifying which order actually holds. Many static rectangular sum queries suggest padded prefixes; frequent point/range updates suggest Fenwick/segment or other dynamic structures instead. A multidimensional prefix generalizes inclusion-exclusion over2^d corners; do not assume query work stays independent of dimension d when d varies.

## J — Common mistakes

Java rows can be ragged; validate before mutation. Flattening index products in int can overflow, so the search uses long. Inclusive problem statements require endpoint conversion before calling half-open queries. Forgetting the overlap add-back corrupts prefixes. Rotating a rectangle with square index swaps breaks dimensions. Updating the original matrix after building prefixes makes the table stale; the current immutable preprocessing contract does not update automatically.

## K — Practice candidates

| Candidate official link | Reported difficulty* | Pattern | Priority | Time | Status |
|---|---|---|---|---|---|
| [54. Spiral Matrix](https://leetcode.com/problems/spiral-matrix/) | Medium | Boundary layers | Recommended | 35 min | Not Started |
| [48. Rotate Image](https://leetcode.com/problems/rotate-image/) | Medium | Square transpose/reverse | Recommended | 30 min | Not Started |
| [74. Search a 2D Matrix](https://leetcode.com/problems/search-a-2d-matrix/) | Medium | Global row-major search | Must Do | 25 min | Not Started |
| [240. Search a 2D Matrix II](https://leetcode.com/problems/search-a-2d-matrix-ii/) | Medium | Row/column staircase | Recommended | 30 min | Not Started |
| [304. Range Sum Query 2D - Immutable](https://leetcode.com/problems/range-sum-query-2d-immutable/) | Medium | Padded prefix queries | Recommended | 35 min | Not Started |

*Official metadata/access remains unverified. Check the central candidate catalog and exact judge constraints/signatures before submitting. These local methods have explicitly documented shape and numeric contracts.

## L — Worked representative tasks

Candidate54's local traversal task uses the3×3 matrix in F and produces the exact nine-value spiral. Candidate48's square rotation maps the2×2 example to`[[3,1],[4,2]]` using the proven coordinate composition. Candidate74/240 search tasks differ as the two traces demonstrate; do not select a method by title alone. Candidate304 motivates repeated region sums: build one padded table, then use the four corners with the problem's inclusive endpoints converted to exclusive limits. The original examples and correctness derivations above cover normal and edge behavior independently of online acceptance claims.

## M — Exercises

1. Implement boundary spiral and compare with a visited-grid direction oracle; include single row, single column and empty shapes. Add a coordinate-emitting variation as a separate extension when coordinates rather than values are requested.
2. Implement rectangular copy rotation and square in-place rotation; verify cell(c,R−1−r) mappings and input preservation for the copy.
3. Generate row/column-monotone matrices with duplicates and compare staircase membership with a full scan; contrast them with globally row-major inputs for binary search.
4. Compare every rectangle query with direct summation on small signed matrices; include empty rectangles, full matrix and single cells. Explain why point updates invalidate a static table.

Separate runnable answers/oracle reasoning are in [SOLUTIONS.md](../SOLUTIONS.md). `spiralCoordinates` now implements the coordinate-output extension using the same private boundary walker as value traversal. Generated tests verify positions are in bounds/unique and map back to the independent value-order oracle.

## N — Interview questions

**Is int[][] contiguous?** Rows are separate referenced arrays; rectangularity is not guaranteed. **Why search top-right?** Comparisons safely discard a row or column under the two-axis order. **Why padded prefixes?** They remove special top/left boundary branches in queries. **Follow-up:** adapt to online updates and explain the changed data structure and costs.

## O — Revision

State shape/order/mutation contracts, map coordinates, guard spiral boundaries and use half-open prefix limits. Five checks: trace a degenerate spiral, derive the rotation map, disprove row-major order from row/column order alone, derive the overlap add-back, and include validation in search complexity.

References: [Java17 array language reference](https://docs.oracle.com/javase/specs/jls/se17/html/jls-10.html) is a further verification target; direct page access has not been checked for this chapter. [Research status](../../REFERENCES.md). APIs used by examples are compiled/executed on Java17.

[Previous: cyclic/permutation](../08-cyclic-and-permutation/README.md) · [Chapter home](../README.md) · [Main handbook](../../README.md) · [Next: array practice](../PROBLEMS.md) · [Practice](../PROBLEMS.md)

[Self-contained judge adapters](../leetcode-solutions/README.md) cover the listed matrix candidates; NumMatrix uses its own matching filename and inclusive endpoint adapter.

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [57. Insert Interval](https://leetcode.com/problems/insert-interval/) | Medium | Array | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#57) | Not Started |
| [994. Rotting Oranges](https://leetcode.com/problems/rotting-oranges/) | Medium | Breadth-First Search, Array, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#994) | Not Started |
| [417. Pacific Atlantic Water Flow](https://leetcode.com/problems/pacific-atlantic-water-flow/) | Medium | Depth-First Search, Breadth-First Search, Array, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#417) | Not Started |

[Previous lesson](../08-cyclic-and-permutation/README.md) · [Next lesson](../../02-strings/01-java-text/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
