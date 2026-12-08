# Java control flow assessment answers

1. Evaluation order can avoid unsafe access via short circuit. Check null and range before indexing.
2. Exclusive branch takes at most one path. Two independent checks can both run.
3. One value for the selected exhaustive rule. Block arms may use `yield`.
4. Unknown strings can occur and should map to a declared failure.
5. Yield supplies an expression value, break exits an applicable statement, and return leaves a method or compatible lambda body.
6. Counted loop exposes an index explicitly; enhanced loop supplies values.
7. When one iteration is required before checking a bounded condition.
8. Ensure guaranteed progress and use a deliberate return or labelled break to leave nesting.
9. The visited prefix has no match. Each iteration advances its position.
10. A copy of reference is passed. Element mutation is shared; parameter reassignment is local.
11. Applicable primitive widening can be chosen before boxing or variable-arity resolution.
12. Overload uses static call types. Instance override resolution dispatches against runtime receiver under its rules.
13. Outer clone retains row object identity. Row copying creates detached inner arrays.
14. It stores assignable references to separately allocated `int[]` arrays, or null.
15. Represent no valid result as empty Optional or a sentinel in a disjoint domain. Raise or report malformed input separately.
16. 13 units, one empty, one unavailable.
17. `(2,1)` with 8 units.
18. -1 with a legitimate exhausted position and no read.
19. Nothing. The iteration variable receives each primitive value copy.
20. No. Both unrelated reference overloads are applicable without a unique most specific choice.
21. Use `i < row.length` to avoid reading the sentinel position.
22. Use dedicated returning search or appropriate outer label.
23. Outer clone is shallow. Copy each inner array for independence.
24. Use a full-validation operation or single scan that records first match without returning before validation completes.
25. State a contract. Empty is a valid present shelf with zero bins; null can be malformed or explicitly missing.
26. Use arrow rules and `case "summary", "sum" -> value`, default invalid, `yield` for a multi-statement result.
27. Store first location once and continue scanning. Return combined record only after validating last visited bin.
28. Summary counters are O(1) extra; deep copy needs O(rows+bins) new storage.
29. Use separately compiled invocations for int, widened value, explicit wrapper and varargs. Confirm typed null is rejected at runtime and sum increases beyond max int without int wrap.
30. Accumulate using checked long or an appropriately specified wider value type. Keep invalid status nonzero and avoid emitting successful summary to stdout when rejected.
