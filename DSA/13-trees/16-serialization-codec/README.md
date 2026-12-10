# A shape-preserving preorder codec with null markers and iterative parsing

## A — Purpose and contract

Serialize a proper binary tree using preorder tokens separated by commas: tree := # | int,tree,tree. # means null; integer payloads may repeat and span the entire int range. Deserialize requires a nonnegative maxNodes budget limiting accepted nonnull nodes. Numeric tokens use ASCII digits with optional leading minus, no plus/whitespace; leading zeros are accepted and canonicalized by serialization. Empty string is invalid; the empty tree is #. Inputs are unchanged.

## B — Invariant and correctness

Preorder with explicit nulls is uniquely parseable: a nonnull root must be followed by exactly two complete subtree encodings. Serializer stack holds pending ordered subtree slots, including null slots wrapped in a nonnull Slot record. Parser stack holds pending parent child-attachments. Consuming one token fills the next slot; a nonnull token replaces it with right/left pending slots so left is consumed first. A complete encoding exhausts pending slots and tokens together. Extra/missing tokens therefore reject rather than silently changing shape.

## C — Model

```text
root7 with right8: 7,#,8,#,#
root7 with left8:  7,8,#,#,#
null tree:        #
```

Values alone [7,8] cannot distinguish these trees. Wrapping a nullable node in Slot avoids inserting null itself into ArrayDeque, which forbids null elements.

## D — Steps

Validate proper ownership before encoding. Pop a Slot; emit # or the value; push right then left for a nonnull node. Decode splits tokens preserving empty fields, validates the first token, handles # only as the entire null tree, then creates a fresh root. Pop Attach(parent,rightFlag) for every next token, validate/budget-check before nonnull allocation, set that child and push its two slots if present. At end require no remaining attachments.

## E — Complete Java

[TreeCodec.java](../examples/TreeCodec.java):serialize,value,deserialize. [TreeCodecChecks.java](../tests/TreeCodecChecks.java) compares with an independent recursive grammar on small trees, verifies budget/malformed inputs and a20000-node iterative case. Adapter[297](../leetcode-solutions/297/Codec.java) provides conventional instance serialize/deserialize methods and explicitly uses a100000-nonnull-node budget.

## F — Normal and boundary dry runs

Normal root7/right8: emit7,push(right8,leftnull); pop left→#, then8,push its two nulls; finish7,#,8,#,#. Decoder creates7, fills leftnull, creates right8, fills8.left/rightnull and exhausts attachments. The chapter sample encodes1,2,4,#,#,5,#,#,3,#,6,#,# and round-trips exactly.

Boundary # with budget0 returns null; singletonMIN encodes−2147483648,#,# and needs budget1. Duplicate7/right7 round-trips without merging identities. 1,# leaves one missing right slot; 1,#,#,# has an extra token; 1,,# has an empty token; each rejects. Budget0 rejects a nonnull root, budget n−1 rejects an n-node tree. Deep chains use explicit slots rather than recursive JVM frames.

## G — Approaches

Recursive codecs mirror the grammar but may overflow on deep trees. BFS codecs can also be correct with a precisely defined null/trim policy. Positional arrays from the construction lesson use a different format and may waste exponential slots on sparse chains. Never interchange token formats merely because all are called level/preorder representations.

## H — Complexity

Let C be encoded character count. Encoding O(n+C)time, O(n)ownership validation plus O(h)pending slots and O(C)output. Decoding O(C)time/O(C)token storage plus O(h)attachments/O(n)fresh nodes; parsing all int digits is included. maxNodes limits accepted nodes, not total input characters or aggregate process memory. No recursive call frames are used.

## I — Recognition

Persistence, copying across process boundaries and exact round trips require encoding both values and shape. Specify grammar, null token, separators, numeric range, malformed-input behavior and resource budget before implementation.

## J — Common mistakes

Do not omit null markers, drop empty split fields, accept trailing tokens, allow whitespace without documenting it, enqueue null directly in ArrayDeque, merge duplicate values, or claim the node budget caps all parsing memory. A codec round-trip alone can hide two mutually inconsistent algorithms, so use an independent grammar oracle too.

## K — Practice

Must Do[297.Serialize and Deserialize Binary Tree](https://leetcode.com/problems/serialize-and-deserialize-binary-tree/),reportedHard,50minutes. Original malformed/budget/deep-chain tasks. Metadata/access unverified; Not Started. Conventional Codec.java is independently isolated by the validator.

## L — Worked task

297 does not require one universal string format; it requires the two methods agree on a shape-preserving contract. Our strings distinguish7/#/8from7/8/#, and the parser rejects incomplete trees. The wrapper's100000-node limit is explicit; the core caller chooses its own maxNodes.

## M — Exercises

1. Encode/decode right-only, left-only, duplicate-valued and empty trees while tracking pending slots.
2. Test missing/extra/empty tokens, numeric extremes and a too-small budget against an independent grammar. [Answers](../CODEC_DP_SOLUTIONS.md#1-codec).

## N — Interview checks

Why 2n+1 tokens? n real nodes have2n child slots; n−1 are occupied by nonroot nodes, leaving n+1 nulls. Why immutable encoded input? Parsing creates fresh nodes and only edits those. Why preserve empty split fields? Otherwise malformed delimiters can disappear.

## O — Revision and references

Original Java17 codec/reconstruction suite passed30,025 independent checks. It includes3000random trees,extremes,duplicates,immutable input arrays and20000-node cases. Shared Java container references:[receipts](../../research/source-checks.json). No online acceptance or unperformed external grammar verification is claimed.

[Chapter](../README.md) · [Exercises](../CODEC_DP_EXERCISES.md) · [Separate answers](../CODEC_DP_SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [297. Serialize and Deserialize Binary Tree](https://leetcode.com/problems/serialize-and-deserialize-binary-tree/) | Hard | Tree, Depth-First Search, Breadth-First Search, Design, String, Binary Tree | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#297) | Not Started |
| [226. Invert Binary Tree](https://leetcode.com/problems/invert-binary-tree/) | Easy | Tree, Depth-First Search, Breadth-First Search, Binary Tree | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#226) | Not Started |
| [110. Balanced Binary Tree](https://leetcode.com/problems/balanced-binary-tree/) | Easy | Tree, Depth-First Search, Binary Tree | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#110) | Not Started |

[Previous lesson](../15-euler-binary-lifting/README.md) · [Next lesson](../17-traversal-reconstruction/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
