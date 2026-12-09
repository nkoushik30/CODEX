# Isolated recursion/conversion judge adapters

Each numbered folder has a self-contained Solution.java and local JudgeChecks. Compile separately; root verification uses strict Java17. No online submission/acceptance is claimed, and current official metadata/constraints/access remain unverified.

| Candidate | Method | Approach |
|---:|---|---|
|78|subsets|Exclude-first positional pick/not-pick, immutable leaf copies|
|344|reverseString|Iterative in-place char reversal from the symmetric recursive contract|

78 uses an explicit1,048,576-result guard, admitting length≤20; output order/multiplicity are documented and the current conventional distinct-value premise matters. It does not promise memory for arbitrary enormous outputs.344 uses iteration to avoid a linear Java recursive chain on long char arrays, while the standalone String methods provide both recursive and iterative learning versions with different mutation signatures. Local checks include a20,001-unit char array.

Canonical recursive binary/merge/quick and tree traversals remain in their original chapters with separate adapters and full worked explanations. Reusing them does not create duplicate implementation-count claims.

[Answers](../SOLUTIONS.md) · [Lessons](../README.md) · [Metadata provenance](../../problems.json).
