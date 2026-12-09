# Isolated array judge wrappers

Each numbered directory contains an independent judge-class source (`Solution.java`, or `NumMatrix.java` for304) with the conventional problem method signature. Computational helper methods are adapted from the original shared source to keep a submission self-contained; do not submit repository class dependencies. Compile/run directories separately because `Solution` and `JudgeChecks` names repeat.

The root verification script compiles each independently under Java17 and runs its local `JudgeChecks` interface example. This is not an online submission or accepted-judge claim. Current official constraints/metadata remain unverified. Wrappers returning int/int[] use checked narrowing from long; an output outside int range is rejected rather than silently truncated. The broader standalone methods have their own documented long-range contracts.

Available candidate wrappers:27,31,41,42,48,53,54,56,57,74,75,152,169,189,215,217,229,238,240,268,283,304,448,986.

Problem304 uses the conventional `NumMatrix` class, with inclusive judge endpoints converted to the shared half-open prefix contract. It is stored in NumMatrix.java so strict Java compilation does not emit an auxiliary-class warning. The isolation script discovers both conventional judge class names. Other directories use Solution. Worked explanations and corresponding tables are in the linked chapter lessons and SOLUTIONS.md.

Candidate268 uses the trusted distinct0..n input contract for constant-space XOR; the standalone checked API documents its extra validation memory. Candidate215 converts1-based largest rank and chooses a pseudorandom seed; it retains quadratic worst-case behavior despite linear expected partition work under the random-pivot model.
