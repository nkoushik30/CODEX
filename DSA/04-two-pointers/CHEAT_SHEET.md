# Two Pointers — compact reference

| Pattern | Invariant/safe move | Cost |
|---|---|---|
| Sorted pair | Low sum discards left, high discards right | O(n)/O(1) after sorting |
| k-sum | Fix distinct same-depth choice, recurse strict suffix, base pair | Fixed k O(n log n+n^(k−1)+k*u), output O(k*u) |
| Unique/at-most | Retained prefix correct, write≤read; compare write−limit | O(n)/O(1) |
| Predicate partition | Accepted prefix/rejected middle/unread suffix | O(n)/O(1), generally unstable |
| Exact palindrome | Removed mirrored pairs agree | O(n)/O(1) for units |
| Container | Shorter retained endpoint cannot improve at smaller width | O(n)/O(1) |
| Rain water | Smaller boundary maximum finalizes a bar | O(n)/O(1); prefix alternative O(n) storage |
| New-output merge | Written prefix is smallest consumed merge | O(m+n), output O(m+n) |
| Backward merge | Written suffix is largest correct merge | O(m+n)/O(1) with spare capacity |
| Finite middle | slow t steps, fast2t, upper even middle | O(n)/O(1) |
| Cycle entry | Relative cycle offset changes1; reset via t≡0 modλ | O(μ+λ)/O(1) |

Sortedness is a precondition for pair/compaction/merge. kSum sorts a copy; fixed k≥2 and unique value tuples differ from all index combinations. Cast before sum/product. Do not retain mutable backtracking paths. Ties/duplicates need explicit policies. Arrays beyond a returned logical prefix are stale storage, not answers.

Identity matters for cycles; compare after the first move and guard fast/fast.next. A two-pointer loop is justified by an invariant and safe-discard proof, not its syntax. Include output copying, sorting and recursion costs.

[Lessons](README.md) · [Exercises](EXERCISES.md) · [Answers](SOLUTIONS.md)
