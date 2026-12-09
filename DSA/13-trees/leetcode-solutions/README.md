# Isolated judge wrappers

Each numbered directory contains an independent `Solution.java` and expects the judge's `TreeNode { int val; TreeNode left, right; }`. Compile each directory separately using the validation script's temporary fixture. Do not compile every Solution in one javac invocation. The wrappers use recursive accumulation; a deep tree may exceed the Java call stack. The standalone examples also teach iterative versions. No online judge submission is claimed; current metadata and constraints are unverified.

## Additional metric/view interfaces

Standalone104/111/110/543/124use original iterative validated bottom-up metrics withO(n)workspace;124uses checked int conversion.103/199use directO(n)level grouping;987sorts vertical row/value ties;662uses exact normalized BigInteger positions with checked int result. View adapters trust proper judge-tree ownership rather than duplicating the core's ownership validation. Local JudgeChecks and full independent chapter suites accompany them;no online acceptance is claimed.

## Path, relation, transformation and ancestor interfaces

Eleven new standalone interfaces100/101/112/113/437/572/226/114/236/863/2385 compile with independent local checks. Core validation is omitted only where the judge guarantees proper trees.112has a direct early-return path-existence stack;113returns immutable path snapshots;437checks int count conversion.100/101compare ordinary/mirrored shape-value pairs;572is explicitly worst-caseO(nm).226/114mutate original identities.236/863/2385build a snapshot engine withO(nlog n)preprocessing;K/burning queries areO(n),notlogarithmic.2385uses its unique-value judge contract to locate start;the core accepts identity.1483is practice only under its different parent-array general-tree interface. No online acceptance is claimed.
