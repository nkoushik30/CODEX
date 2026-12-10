# Difference arrays, offline range updates and two-dimensional corners

## A — Purpose and contract

Difference arrays turn an additive interval update into boundary events and reconstruct all final values with a prefix pass. Our arrays/grids start at0, ranges are half-open, empty ranges/rectangles are no-ops, and negative deltas are allowed. Boundary cells are checked longs; edits that overflow this internal representation reject atomically. A final value outside long rejects during materialization. This is a bounded checked representation, not a promise to represent every arbitrary-integer update sequence.

## B — Invariant and correctness

In1D add delta at left and subtract delta at right if right is inside storage. Prefix accumulation includes delta exactly for left≤i<right. No end sentinel is needed outside the output domain. In2D add at(top,left), subtract at(top,right)/(bottom,left), add at(bottom,right), omitting outside-domain corners. Two-dimensional prefix cancellation leaves delta exactly inside the rectangle. Compute all changed corner values before assigning any, so checked failure does not partially mutate state.

## C — Model

```text
range [left,right):   +delta ........ -delta
rectangle corners:   +delta  -delta
                     -delta  +delta
reconstruct with one-dimensional / two-dimensional prefix accumulation
```

## D — Steps

Validate bounds; return immediately for empty update. Compute every valid boundary's prospective value with checked add/subtract; assign only after all succeed. Materialize without changing difference state. Grid reconstruction uses small BigInteger intermediates for top+left−diagonal cancellation, then longValueExact per output, avoiding needless overflow from two large canceling neighbors.

## E — Complete Java

[DifferenceUpdates.java](../examples/DifferenceUpdates.java): Array/Grid add and materialize, with runnable examples. [DifferenceSweepChecks.java](../tests/DifferenceSweepChecks.java) applies independent direct cell updates and checks after each operation, plus atomic failures and full-MIN/MAX grids. All add operations are O(1) boundary count; materialization is an explicit separate pass.

## F — Normal and boundary dry runs

1D normal n5: add[1,4)+2 gives diff[0,2,0,0,−2]; add[2,5)−1 gives[0,2,−1,0,−2]; prefix yields[0,2,1,1,−1]. Tricky start diff[0,MIN] from add[1,2)MIN; attempted add[0,1)+1 computes first1 but second MIN−1 overflows, so reject and retain[0,MIN]. Empty update with any delta does nothing.

2D normal3x4: add rows[0,2),cols[1,3)+5 then rows[1,3),cols[2,4)−2 yields rows[0,5,5,0],[0,5,3,−2],[0,0,−2,−2]. Tricky whole2x2 MAX update has only top-left stored corner; reconstruction's last cell computes0+MAX+MAX−MAX, so BigInteger intermediate gives valid MAX instead of a needless long overflow. Whole MIN likewise works. An empty dimension rectangle is a no-op.

## G — Approaches

Direct q range edits cost O(qn) or O(q*rows*cols). Offline differences use O(q+n) or O(q+rows*cols). They do not provide cheap arbitrary interleaved value queries; repeated full materialization costs full size each time. Fenwick/segment trees support different dynamic tradeoffs. Sparse coordinates can use an ordered [sweep](../06-sweep-line/README.md).

## H — Complexity

1D update O(1), rebuild Θ(n), storage Θ(n).2D update O(1), rebuild Θ(rows*cols), storage same plus returned output. Grid arithmetic intermediates combine a fixed number of long operands, so their bit widths stay bounded, unlike unbounded product prefixes. No shrinking/copy of caller input occurs. Checked internal bounds may reject a mathematically valid final grid whose required difference cells exceed long; that limitation is explicit.

## I — Recognition

Many batched additive ranges followed by one final output suggest differences. Rectangular batch updates use signed corners. Online arbitrary queries need a dynamic structure; difference arrays do not eliminate all query work.

## J — Common mistakes

Do not subtract at inclusive right instead of its following boundary, mutate the first corner before checking later corners, forget diagonal sign, or apply an empty update as two checked edits that can spuriously fail. Treat outside-domain corners consistently and distinguish internal representation overflow from final output overflow.

## K — Practice

[1109. Corporate Flight Bookings](https://leetcode.com/problems/corporate-flight-bookings/) (reported Medium), [1094. Car Pooling](https://leetcode.com/problems/car-pooling/) (Medium), [2536. Increment Submatrices by One](https://leetcode.com/problems/increment-submatrices-by-one/) (Medium). Official metadata/access unverified. Must Do1109, Recommended1094/2536;30/35/35 minutes; Not Started. Flight labels are1-based inclusive and need translation.

## L — Worked task

Local1109 bookings[1,2,10],[2,3,20],[2,5,25],n5 convert to[0,2)+10,[1,3)+20,[1,5)+25. Difference[10,45,−10,−20,0] reconstructs[10,55,45,25,25]. This is range addition, not repeatedly writing every booked flight. For2536 inclusive rectangles convert bottom/right+1 under checked valid bounds.

## M — Exercises

1. Compare random1D/2D updates with direct cells and test empty/edge ranges.
2. Force a later boundary overflow and verify no partial edit; demonstrate full-MAX cancellation-safe reconstruction. [Answers](../SOLUTIONS.md).

## N — Interview checks

Why corners? Prefixing cancels deltas outside the target rectangle. Why atomic checks? A failed operation should leave reusable state unchanged. Online complexity? Full materialization remains linear in output size. Why long bounds? The implementation makes numeric limits explicit rather than silently wrapping.

## O — Revision and references

Derive signs from a one-cell rectangle, then trace touching updates. Code/proofs are original; [shared matrix instruction](../../01-arrays/09-matrices/README.md) covers related prefix construction. [References](../../REFERENCES.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [2536. Increment Submatrices by One](https://leetcode.com/problems/increment-submatrices-by-one/) | Medium | Array, Matrix, Prefix Sum | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#2536) | Not Started |
| [1109. Corporate Flight Bookings](https://leetcode.com/problems/corporate-flight-bookings/) | Medium | Array, Prefix Sum | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#1109) | Not Started |
| [238. Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) | Medium | Array, Prefix Sum | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#238) | Not Started |

[Previous lesson](../02-prefix-products/README.md) · [Next lesson](../04-two-dimensional-prefix/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
