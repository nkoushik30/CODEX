# Isolated prefix/range judge adapters

Each numbered folder contains one standalone primary source and local JudgeChecks; compile folders separately because names repeat. The root [validator](../../scripts/README.md) recognizes NumArray.java as well as Solution.java and other conventional judge classes. Sources include their own helpers; no shared repository dependency is needed.

| Candidate | Source/class | Approach |
|---:|---|---|
|303|[NumArray](303/NumArray.java)|Immutable prefix, inclusive range conversion|
|724|[Solution](724/Solution.java)|First of all equilibrium indices|
|1480|[Solution](1480/Solution.java)|Long running sums, checked int output|
|1310|[Solution](1310/Solution.java)|Prefix XOR, inclusive query conversion|
|1109|[Solution](1109/Solution.java)|Half-open translated flight-booking difference updates|
|2536|[Solution](2536/Solution.java)|Inclusive rectangle→signed half-open corner updates|

Checked outputs reject out-of-int results rather than wrap. Difference helper edits are atomic under boundary overflow, with explicit long internal limits. Shared Array adapter304 supplies static2D NumMatrix; Hashing adapter560 supplies exact-target counts; Sliding Window adapter209 supplies the equivalent faster nonnegative threshold method. They retain their own complete worked lessons without conflicting duplicate submission files.

No online submission/acceptance is claimed. Official current metadata/constraints/access remain unverified; [provenance](../../problems.json). [Worked answers](../SOLUTIONS.md) · [Lessons](../README.md).
