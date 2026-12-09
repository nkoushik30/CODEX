# Isolated judge wrappers

Each numbered directory contains an independent `Solution.java` and expects the judge's `TreeNode { int val; TreeNode left, right; }`. Compile each directory separately using the validation script's temporary fixture. Do not compile every Solution in one javac invocation. The wrappers use recursive accumulation; a deep tree may exceed the Java call stack. The standalone examples also teach iterative versions. No online judge submission is claimed; current metadata and constraints are unverified.
