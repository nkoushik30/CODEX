# Isolated array judge wrappers

Each numbered directory contains an independent `Solution.java` with the conventional problem method signature. Computational helper methods are copied from the original shared source to keep a submission self-contained; do not submit repository class dependencies. Compile/run directories separately because `Solution` and `JudgeChecks` names repeat.

The root verification script compiles each independently under Java17 and runs its local `JudgeChecks` interface example. This is not an online submission or accepted-judge claim. Current official constraints/metadata remain unverified. Wrappers returning int/int[] use checked narrowing from long; an output outside int range is rejected rather than silently truncated. The broader standalone methods have their own documented long-range contracts.

Available candidate wrappers:42,53,56,57,152,169,229,238,986. Worked explanations and corresponding tables are in the linked chapter lessons and SOLUTIONS.md.
