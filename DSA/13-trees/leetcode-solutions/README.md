# Isolated judge wrappers

Each numbered directory contains an independent `Solution.java` and expects the judge's `TreeNode { int val; TreeNode left, right; }`. Compile each directory separately using the validation script's temporary fixture. Do not compile every Solution in one javac invocation. The wrappers use recursive accumulation; a deep tree may exceed the Java call stack. The standalone examples also teach iterative versions. No online judge submission is claimed; current metadata and constraints are unverified.

## Additional metric/view interfaces

Standalone104/111/110/543/124use original iterative validated bottom-up metrics withO(n)workspace;124uses checked int conversion.103/199use directO(n)level grouping;987sorts vertical row/value ties;662uses exact normalized BigInteger positions with checked int result. View adapters trust proper judge-tree ownership rather than duplicating the core's ownership validation. Local JudgeChecks and full independent chapter suites accompany them;no online acceptance is claimed.
