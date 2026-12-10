# Exact computational geometry predicates

## A — Purpose and contract

Use immutable points with long coordinates. Orientation and squared distance are exact BigInteger computations. Segment intersection includes touching endpoints and collinear overlap. The convex hull returns extreme vertices counterclockwise, removes duplicates and interior collinear points, and does not repeat the first point.

## B — State and correctness

The cross product (B−A)×(C−A) is positive for a left turn, negative for a right turn and zero for collinearity. Widen coordinates before subtraction. A point belongs to a segment iff it is collinear and inside both coordinate bounds. Proper crossings require opposite orientation signs against both supporting lines; separate collinear checks cover touching and overlap. The monotone-chain hull removes nonleft turns from each sorted chain. A removed middle point lies on or above the prospective lower boundary and cannot be its extreme vertex; the symmetric argument applies to the upper chain.

## C — State diagram

```text
(0,0) -> (2,0) -> (1,1): cross = 2, left turn
(0,0)--(2,2) crosses (0,2)--(2,0)
Sorted (0,0),(1,0),(1,1),(2,0): lower chain discards interior points
```

## D — Algorithm steps

Construct exact differences and products, then orientation and inclusive bounds. Handle point segments and collinearity explicitly. For a hull, sort and deduplicate points, form lower and upper chains by removing turns with cross ≤ 0, and concatenate without duplicating endpoints.

## E — Java implementation

[ExactGeometry.java](../examples/ExactGeometry.java) supplies all predicates and the monotone-chain hull. It is shared with advanced geometry in Chapter 24. Newly generated code is unexecuted.

## F — Normal and boundary dry runs

Normal orientation: (0,0),(2,0),(1,1) gives 2×1−0×1=2, a left turn. Squared distance from (0,0) to (3,4) is 25. The two diagonal segments in the diagram intersect. Boundary: collinear [0,2] and [2,3] on the x-axis intersect at 2, while [0,1] and [2,3] do not. A zero-length segment intersects another only if its point lies on it. A hull of (0,0),(1,0),(2,0) returns the two endpoints. Empty and singleton inputs return empty and singleton hulls.

## G — Approaches

Floating-point epsilon rules may suit approximate measurements, but integer predicates need no rounding. BigInteger avoids fragile assumptions about long-product headroom. Brute-force supporting-line enumeration is a slower hull baseline; monotone chain shares sorted boundary work.

## H — Complexity

Each predicate uses a constant number of arbitrary-precision operations on bounded coordinate widths. A difference of two signed long values may require 65 signed bits; products and their difference can exceed 128 signed bits. Sorting costs O(n log n) point comparisons; each point enters and leaves each chain at most once, giving O(n) chain work and O(n) storage. There is no recursive stack.

## I — Recognition

Geometry algorithms depend on a consistent orientation and boundary policy. Decide whether endpoint contact counts and whether collinear boundary points must be retained before choosing an implementation.

## J — Mistakes and failures

Do not subtract extreme longs before conversion to BigInteger. Do not cast cross products to int. Collinearity alone does not establish segment membership. Changing the hull policy to retain every collinear point requires special treatment of the all-collinear case.

## K — Practice

Original orientation, intersection and hull tasks appear in the exercises. Chapter 24 extends the algorithmic discussion. No synthetic judge identifier or official verification claim is supplied.

## L — Worked reasoning

At extreme coordinates, b−a can overflow long before multiplication even begins. Compute BigInteger.valueOf(b).subtract(BigInteger.valueOf(a)) first. For crossing segments, check collinear endpoint cases before requiring strictly opposite orientation signs.

## M — Exercises

9. Draw ordinary, touching, overlapping, disjoint and point-segment cases. Trace both hull chains for a square with an interior point. [Answers](../SOLUTIONS.md#9-geometry).

## N — Interview checks

Why is collinearity insufficient? A point can lie on the supporting line outside the segment. Why remove cross ≤ 0? This API excludes interior collinear boundary vertices. Why does the hull pass take linear time after sorting? Each point is pushed and popped at most once per chain.

## O — Revision and references

Revisit exact arithmetic and degeneracies on days 1, 3, 7, 14 and 30. Java sources and traces are generated without further execution; see the [validation policy](../../VALIDATION_REPORT.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [48. Rotate Image](https://leetcode.com/problems/rotate-image/) | Medium | Array, Math, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#48) | Not Started |
| [189. Rotate Array](https://leetcode.com/problems/rotate-array/) | Medium | Array, Math, Two Pointers | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#189) | Not Started |
| [202. Happy Number](https://leetcode.com/problems/happy-number/) | Easy | Hash Table, Math, Two Pointers, Floyd Cycle Detection | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#202) | Not Started |

[Previous lesson](../08-probability-nim-grundy/README.md) · [Next lesson](../../23-advanced-data-structures/01-fenwick-bit/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
