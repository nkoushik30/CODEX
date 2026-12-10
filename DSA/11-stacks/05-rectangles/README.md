# Histogram boundaries and row-wise maximal binary rectangles

## A — Purpose and contract

histogram takes nonnegative int heights of unit-width adjacent bars and returns a long maximum rectangle area; empty yields0. maximalRectangle takes a rectangular binary int[][], allowing empty rows/columns; ragged/nonbinary data rejects. Neither mutates input. A rectangle consists of consecutive columns and a height limited by every covered bar.

## B — Invariant and correctness

Keep indices with strictly increasing heights. When current height≤stack top, pop bar h: current i is its first processed blocker on the right under this tie rule, and new top left is the preceding strictly lower candidate. Width=i−left−1 is a valid interval with all heights≥h. Every optimal rectangle has a minimum bar; popping its representative evaluates an interval at least as wide, including equal-height ties via the later representative. A synthetic end event flushes remaining bars without reading past the input. For a binary matrix, heights[c] is the consecutive ones ending at the current row; every all-one rectangle has some bottom row and is represented in that row's histogram.

## C — Model

```text
heights: 2 1 5 6 2 3
indices: 0 1 2 3 4 5
at i=4,height2: pop6 -> width1,area6
                 pop5 -> width2,area10

matrix bottom row r -> heights of consecutive 1s ending at r
histogram maximum over each r -> global all-one rectangle
```

## D — Steps

Validate heights; scan i=0..n inclusive. While stack nonempty and(i==n or topheight≥current), pop, obtain left from the new stack top or−1 and update long area. Push only real indices i<n. For each validated matrix row, reset zero-column heights to0 or increment a one-column height; run histogram and update the best. Do not allocate an extra sentinel cell or mutate the caller's array.

## E — Complete Java

[MonotonicStacks.java](../examples/MonotonicStacks.java): histogram,maximalRectangle. [StackChecks.java](../tests/StackChecks.java) enumerates all histogram ranges with their minimum and every small matrix rectangle with every cell checked. Adapters[84](../leetcode-solutions/84/Solution.java),[85](../leetcode-solutions/85/Solution.java) use checked conversion to judge int areas;85 converts char bits to the validated int-matrix core.

## F — Normal and boundary dry runs

Histogram normal[2,1,5,6,2,3]:i1 pops2 width1→2;i4 pops6 width1→6 then5 width2→10;end pops3width1→3,2width4→8,1width6→6;best10. Boundary[2,2]:i1 pops first2width1→2,then end pops second2width2→4;best4. Empty flushes nothing→0;[0,0] stays0. TwoMAX bars yield4294967294, requiring long.

Matrix normal rows10100/10111/11111/10010 produce heights[1,0,1,0,0],[2,0,2,1,1],[3,1,3,2,2],[4,0,0,3,0]; row histogram maxima1,3,6,4,global6. Boundary rows11/10 give heights[1,1]best2 then[2,0]best2; returning the row's total sum would wrongly claim area3. Empty matrix or zero columns→0, and all-zero rows repeatedly reset heights.

## G — Approaches

For a histogram, enumerate every range and rescan its minimum in O(n³), or update the minimum incrementally in O(n²). Divide at the minimum can be O(n²) with poor splits; a segment tree supports minimum queries but adds machinery. Nearest-smaller boundary arrays give another O(n) method with careful equal handling. For a matrix, direct rectangle enumeration is much slower; reducing each bottom row to a histogram reuses the proven one-dimensional solver.

## H — Complexity

Histogram O(n) time/O(n) stack space, using push-once/pop-once amortization. Area≤MAX_INT*n fits long for int-indexed arrays. Matrix with R rows/C columns takes O(RC) time including validation and O(C) auxiliary space; the85 adapter's explicit char→int copy uses O(RC) extra space, unlike the core. Result itself is O(1); row height array and stack are workspace.

## I — Recognition

Largest all-covered axis-aligned rectangle in a histogram or binary matrix suggests heights and nearest lower blockers. Sum/average is insufficient: the shortest bar limits height across a chosen range. In the matrix, consecutive vertical ones connect the current row to earlier rows without storing every rectangle.

## J — Common mistakes

Do not omit final flush, multiply in int before casting, use i−left instead of i−left−1, dereference heights[n], allow negative heights, or confuse maximal rectangle with maximal square. Equal-bar tie policies can differ, but their left/right boundary proof must match the implementation. Do not attribute the adapter's O(RC) copy bound to the O(C)-space core.

## K — Practice

Must Do84 (reported Hard,45min),85 (Hard,50min); practice histogram[2,2], increasing/decreasing and zero-separated bars before the matrix. Official metadata/access unverified; Not Started. [Problem table](../PROBLEMS.md), [worked answers](../SOLUTIONS.md).

## L — Worked task

The maximal rectangle of the third normal matrix row is height2 over columns2..4 inclusive, area6. Its bottom is row2 and its top is row1. The first row has zeros in columns3/4, preventing a height3 rectangle there. This witnesses the returned area rather than just repeating the numeric maximum.

## M — Exercises

1. Trace every pop/width for[2,1,5,6,2,3] and[2,2].
2. Derive all row heights for10100/10111/11111/10010 and identify a concrete six-cell rectangle. [Answers](../SOLUTIONS.md#5-rectangles).

## N — Interview checks

Why maximum over every bottom row suffices? Every nonempty rectangle has one bottom row. Why long? Height*width may exceed int even when both fit. Why equal pops are safe? A later equal bar eventually represents the full combined span. Why no sentinel append? End handling can flush while preserving the caller array.

## O — Revision and references

Re-derive width from exclusive blockers and draw its inclusive cells. Shared ArrayDeque source reference is pinned in [receipts](../../research/source-checks.json); implementations and independent enumeration oracles are original. No external acceptance claim.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [84. Largest Rectangle in Histogram](https://leetcode.com/problems/largest-rectangle-in-histogram/) | Hard | Stack, Array, Monotonic Stack, Range Query | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#84) | Not Started |
| [85. Maximal Rectangle](https://leetcode.com/problems/maximal-rectangle/) | Hard | Stack, Array, Dynamic Programming, Matrix, Monotonic Stack | Advanced | 65 min | [Three prompts](../../PRACTICE_HINTS.md#85) | Not Started |
| [20. Valid Parentheses](https://leetcode.com/problems/valid-parentheses/) | Easy | Stack, String, Parentheses | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#20) | Not Started |

[Previous lesson](../04-monotonic-neighbors/README.md) · [Next lesson](../06-simulations-decoding/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
