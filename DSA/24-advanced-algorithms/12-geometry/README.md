# Exact geometry, convex hulls and inclusive intersections

## A — Purpose and contract

Reuse exact long-coordinate orientation, squared distance, closed segment intersection and Andrew monotone-chain hull. Hull output retains only extreme vertices, counterclockwise without repeating the start. Endpoints touching and collinear overlaps count as intersections.

## B — Invariant and correctness

Sort points lexicographically and build lower/upper chains. If the newest triple turns right or is collinear, its middle point cannot be an extreme lower-chain vertex: replacing its two edges by the outer pair leaves that point on/above the candidate boundary. Repeated popping restores convex left turns. Upper construction is symmetric; both chains cover all extreme points. Each point can enter/leave each chain only once. For segments, opposite orientation signs give proper crossing, while collinear endpoint bounds cover every degenerate contact.

## C — State diagram

```text
sort -> lower left-turn chain + upper left-turn chain -> hull
```

## D — Algorithm steps

Widen coordinates before differences/products. Deduplicate points, build chains by popping cross≤0 and concatenate without duplicate endpoints. For intersection, check each zero-orientation endpoint with bounding coordinates, then require both strict sign products to be negative.

## E — Java implementation

[Complete Java implementation](../../22-mathematics/examples/ExactGeometry.java). New sources are generated without compilation/execution; canonical sources retain their historical status. Read declared dependencies and domains before adapting interfaces.

## F — Two normal and boundary traces

Square corners plus center(1,1) give hull[(0,0),(2,0),(2,2),(0,2)]. Diagonals intersect. Second normal set(0,0),(1,0),(2,0),(1,1) gives triangle[(0,0),(2,0),(1,1)]. Boundary: all-collinear returns extreme endpoints; duplicate/singleton/empty inputs preserve the declared policy. Segments touching at(2,0) intersect; disjoint collinear segments do not.

## G — Baseline and optimized approaches

Brute hull supporting-edge checks are O(n³) in a straightforward all-pairs/all-points form. Graham scan sorts angularly; Jarvis march takes O(nh) for h hull vertices. Monotone chain uses simple exact lexicographic sorting. All-pairs segment intersection is O(n²); a full sweep for all intersections needs additional event/status handling.

## H — Complexity

Hull O(n log n) sorting/O(n) chain storage/work. Each exact predicate is a constant count of BigInteger operations on coordinate-dependent widths. Intersection uses O(1) such operations and storage. No recursion is needed.

## I — Recognition

State integer versus approximate coordinates, boundary-point retention, closed versus half-open segments and desired output order before selecting formulas.

## J — Mistakes and failures

Do not use a long cross product without proving headroom, drop collinear bounds checks, or assume keeping every boundary point works by changing one comparison alone. An orientation primitive does not solve polygon containment automatically.

## K — Practice

LC587 Erect the Fence requires retaining all boundary collinear points, unlike this strict-extreme API; adapt its policy before submitting. LC223 Rectangle Area is related arithmetic practice. Metadata/access unverified; Not Started.

## L — Worked reasoning

Sort points lexicographically and build lower/upper chains. If the newest triple turns right or is collinear, its middle point cannot be an extreme lower-chain vertex: replacing its two edges by the outer pair leaves that point on/above the candidate boundary. Repeated popping restores convex left turns. Upper construction is symmetric; both chains cover all extreme points. Each point can enter/leave each chain only once. For segments, opposite orientation signs give proper crossing, while collinear endpoint bounds cover every degenerate contact.

Square corners plus center(1,1) give hull[(0,0),(2,0),(2,2),(0,2)]. Diagonals intersect. Second normal set(0,0),(1,0),(2,0),(1,1) gives triangle[(0,0),(2,0),(1,1)]. 

## M — Exercises

12. Work both ordinary examples, then a boundary variant. State the numeric/domain hypotheses and compare the baseline. Use [separate exercises](../EXERCISES.md) before [answers](../SOLUTIONS.md#12-geometry).

## N — Interview checks

Why can a popped point never be an extreme on that chain? The supporting convex boundary bypasses it via the outer pair. Why widen before subtraction? Even differences can exceed signed-long range before any product.

## O — Revision and references

Review on days 1,3,7,14,30. Original derivation/manual traces. Metadata/access remain unverified. No new execution checks were run. [Validation policy](../../VALIDATION_REPORT.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../11-line-envelopes/README.md) · [Next lesson](../13-fft/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
