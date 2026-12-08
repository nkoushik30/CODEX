# Java control flow assessment

Work without running code first. Check the [answers](solutions/flow-assessment.md) and verify a chosen fixture afterward.

## Concepts

1. Why must guard order be intentional in Java?
2. Explain difference between exclusive branch and two independent `if`s.
3. What does a switch expression produce?
4. Why use a default case for unbounded text commands?
5. Distinguish `yield`, `break` and `return`.
6. Distinguish counted from enhanced `for`.
7. When is `do-while` appropriate?
8. Explain early exit and progress for nested loops.
9. Define a useful loop invariant for searching first available bin.
10. Explain argument passing when the parameter is an array.
11. How does method overloading interact with primitive widening?
12. Distinguish overload from runtime overriding.
13. Contrast an outer array clone and full row copy.
14. Why does an `int[][]` possibly contain irregular or null rows?
15. Distinguish explicit normal absence from invalid input.

## Predict

16. Visiting `{{0,-1,3},{},{2,8}}`, report summary.
17. Report first location with threshold 4 in that room.
18. What does a one-row `nextAvailableIndex({0,0}, 2)` return?
19. Predict effect of `for (int x : a) { x=0; }` on primitive array `a`.
20. Does uncast `null` resolve between `read(int[])` and `read(int[][])`?

## Debug

21. A for condition uses `i <= row.length` before reading `row[i]`.
22. A helper uses only inner break and overwrites the first match.
23. An application mutates a row through the original array and cloned outer arrays also change.
24. An import classifies an invalid suffix as valid because a first match returned.
25. A nullable row is interpreted as an empty row without documented policy.

## Applied design

26. Design a switch expression for inventory status with grouped equivalent commands.
27. Find first match then fully validate without two complete scans.
28. Compare auxiliary memory for deep copy and full summary.
29. Specify tests covering compile-time overload selection, runtime null and numeric overflow.
30. Explain how to safely compute totals for very large bins and expose output status to calling scripts.

## Performance task

Add a scratch method returning first bin with threshold plus full summary only on valid input. Run fixtures with late invalidity, all-empty, all-unavailable and one match. Explain the exact visited regions and method's ownership policy.
