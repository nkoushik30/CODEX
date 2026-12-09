# Searching — compact reference

| Task | Maintained structure | Cost/condition |
|---|---|---|
| Linear first | Prior entries not equal | O(n), no sorting |
| Lower/upper | Prefix<target /≤target; half-open unknown | O(log n), sorted random access |
| Exact first/last | Check lower equality; last=upper−1 | O(log n), recursive stack O(log n) |
| Distinct rotation | One identifiable sorted half | O(log n), valid distinct rotation |
| Duplicate rotation/min | Equal endpoints may hide cut | O(n) worst-case |
| Weak local peak | Retained region contains a local≥ peak | O(log n), not necessarily global |
| Ternary maximum | Strict unimodal shoulders/optional top plateau | O(log n), any maximum |
| First feasible | False→true; lower middle, retain high | O(C log R), pure monotone predicate |
| Last feasible | True→false; upper middle, retain low | O(C log R), nonnegative long bounds |
| Shipping | Greedy earliest maximal day | O(n log capacity-range), preserve order |
| Placement gap | Greedy earliest legal next position | O(n log n+n log width), sorts copy |
| Integer sqrt | r≤n/r rather than r*r | O(log n), n≥0 |
| Exponential first | Capped doubling then lower bound | O(log(p+2)) near first match; finite array |
| Matrix global | Flattened global order, long dimension product | O(rows+log cells) incl shape checks |
| Matrix staircase | Corner discards one impossible row/column | O(rows+cols) incl shape checks |

Lower bound can be n and does not prove target exists. Upper(target) is not safely lower(target+1) at MAX. Midpoint safety depends on bound domain; generic predicate methods deliberately restrict0≤low≤high. Upper middle uses difference/2+difference%2 to avoid difference+1 overflow.

Duplicate ambiguity can destroy logarithmic progress. Weak local versus strict/global are distinct outputs. Ternary equal comparisons require strictness outside the global maximum plateau; flat low shoulders are unsafe. Count predicate work, sorting, shape validation and output costs explicitly.

[Lessons](README.md) · [Exercises](EXERCISES.md) · [Answers](SOLUTIONS.md)
