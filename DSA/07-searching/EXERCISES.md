# Searching — exercises

Attempt before [SOLUTIONS.md](SOLUTIONS.md). Define trusted order, exact output, interval convention, invariant, progress/termination, normal/edge traces and costs including predicates/validation.

1. Implement linear first, iterative/recursive binary first, lower/upper bounds, first/last and insertion. Compare direct scans, including empty/single/duplicate/MIN/MAX values; explain why lower(target+1) is not a safe generic upper bound.
2. Implement distinct/duplicate rotated target searches and optional minimum. Compare every rotation of generated sorted arrays, including all-equal absent targets; explain the linear worst case.
3. Find any weak local peak on arbitrary arrays and explain its strict/global distinctions. Implement ternary any maximum under strict-unimodality and test global plateaus; give a flat-low-shoulder counterexample outside its premise.
4. Implement first/last feasible over nonnegative long intervals with none/all/singleton/Long.MAX_VALUE boundaries; prove the different midpoint policies progress.
5. Minimize ordered shipping capacity with a greedy checker and compare exhaustive contiguous partitions. Explain why sorting weights would change the task.
6. Maximize minimum selected-position gap with copied sorting/greedy and compare every small subset; include duplicate and extreme coordinates, count validation and no input mutation.
7. Calculate exact floor sqrt of nonnegative long using division; validate BigInteger r²≤n<(r+1)². Implement finite sorted-array exponential first search with capped doubling and missing/duplicate cases.
8. Reproduce the shared global-row-major and row/column staircase methods. Include shape validation cost, empty/ragged cases and a row/column-sorted matrix that cannot be flattened.

Complete sources/oracle suites are linked from [the chapter route](README.md). Practice candidates have unverified official metadata/access status; learner progress is not precompleted.
