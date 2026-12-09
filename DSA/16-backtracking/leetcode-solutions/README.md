# Backtracking judge adapters

14 standalone primary Solution classes each have local JudgeChecks:78/90 subsets,46/47 permutations,77 combinations,39/40/216 sum variants,22 parentheses,131 palindrome partitions,51 board queens,52 count-only queens,37 Sudoku and79 word search. Every helper overload needed by each source is embedded; no cross-folder classpath is required. The full validator compiles each adapter in isolation.

Judge adapters use Long.MAX_VALUE visited and Integer.MAX_VALUE depth/results limits instead of the interactive defaults. This avoids truncating valid outputs such as77 combine(20,10)=184756. Actual JVM resources still apply.52 uses checked long counting followed by checked int conversion.37 commits a solution but throws for an unsatisfiable board; the core restores false/limit exits.79 never mutates its board. Prior Chapter09 variants remain preserved.

No online submission or acceptance is claimed. Titles/difficulties come from pinned secondary metadata; official/access/premium verification remains unknown. [Lessons](../README.md) · [Validation](../../VALIDATION_REPORT.md)
