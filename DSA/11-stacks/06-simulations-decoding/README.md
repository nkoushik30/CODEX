# Stack simulations: surviving asteroids and budgeted nested decoding

## A — Purpose and contract

asteroids accepts nonzero int values: sign is direction, magnitude is size, speed is equal; it returns surviving values in encounter order without changing input. Only a positive survivor immediately before a negative newcomer can collide. decode grammar is a sequence of ASCII letters or positive-int-count[sequence]; nested/empty bodies are allowed, stray digits/brackets/characters reject. A nonnegative budget bounds every materialized decoded intermediate, not merely final output. Decode is iterative.

## B — Invariant and correctness

The survivor prefix has no unresolved approaching adjacent pair. A positive newcomer cannot hit earlier survivors. For a negative newcomer, only the last positive survivor can meet it first; compare sizes, remove the smaller, and continue only while the newcomer survives. Equal magnitudes remove both. This restores the prefix invariant and yields the unique encounter result. Decode frames store(prefix before open,repeat count); current is exactly the decoded content inside the innermost open. Closing combines prefix+repeat(current), restoring the enclosing frame's meaning. End succeeds only with no frames.

## C — Model

```text
survivors [10,2], incoming -5: 2 dies -> [10]; 10 survives -> discard -5
[-2,-1,1,2] has no approaching pair; signs alone do not imply collision

decode 3[a2[c]]:
frame(prefix="",repeat3), current="a"
frame(prefix="a",repeat2), current="c"
close -> "acc"; close -> "accaccacc"
```

## D — Steps

Asteroids use a temporary int array and live size; each newcomer pops defeated positive survivors then appends if alive. Cast before negating a negative int so MIN_VALUE magnitude2147483648 is representable. Decoder reads a whole checked int count and requires the next `[`. It pushes a frame and starts an empty builder. On `]`, require a frame, compute prefixLength+(long)repeat*bodyLength and reject over budget before repetition. Empty bodies skip repeat loops entirely. At letters check budget before append; at end reject unclosed brackets.

## E — Complete Java

[StackSimulations.java](../examples/StackSimulations.java), [StackChecks.java](../tests/StackChecks.java) adjacent-pair reduction oracle, and [StackExpressionChecks.java](../tests/StackExpressionChecks.java) independently generated encodings/expected decoded strings. Adapters[735](../leetcode-solutions/735/Solution.java),[394](../leetcode-solutions/394/Solution.java).394 explicitly caps decoded intermediates at100000 code units; this is a resource contract, not a claim that arbitrary expansions fit memory.

## F — Normal and boundary dry runs

Asteroids normal[10,2,−5]:append10,append2;−5 beats2,then loses to10→[10]. Boundary[8,−8] removes both→[];[−2,−1,1,2] remains unchanged. Extreme[MAX,MIN] leaves[MIN] because magnitudeMIN is2147483648,larger thanMAX.

Decode normal3[a2[c]]:read3,[ saves("",3);a→"a";read2,[ saves("a",2);c→"c";]→"acc";]→"accaccacc",length9. Budget8 rejects at outer close before expansion. Boundary2147483647[] with budget0 returns empty without billions of no-op iterations. Empty input returns empty;2[a and a] reject unmatched nesting. A depth20000 chain of1[...] is handled by explicit frames rather than recursive JVM calls.

## G — Approaches

Asteroid repeated scans/removals implement the physical rule directly but can be quadratic; this independent oracle is appropriate for small tests. A stack makes only survivors eligible for future encounters. Decoder recursion follows the grammar naturally but can overflow at deep nesting; explicit frames preserve that continuation. Repeated whole-string substitution obscures nesting and can copy large values many times; builder frames expose and bound materialization.

## H — Complexity

Asteroids O(n) time and O(n) temporary/output storage; each input appends once/pops at most once. Decoder cost is O(encoded length + sum of materialized combined lengths across closes), not universally O(encoded+final output): nested repeat1 can copy the same long body at many levels. With depth d and per-builder budget B, a loose bound is O(encoded length+dB) time and O(encoded length+dB) live storage including deferred prefixes/temporary pieces. Budget bounds individual materializations, not aggregate heap usage or a universal runtime limit. Output uses ASCII, so char count equals symbol count here.

## I — Recognition

“Resolve only the nearest surviving opponent” suggests a stack after proving directional locality. Nested repetition suggests saved enclosing state. Always separate a grammar's nesting depth from expansion size; a short encoded string may describe enormous output, so output bounds are part of a usable decoder API.

## J — Common mistakes

Do not collide negative-left/positive-right asteroids moving apart, negate MIN_VALUE in int, keep the newcomer after an equal-size collision, or compare signed values as magnitudes. Decoder must not treat a single digit as the entire count, accept raw `[`, skip unmatched opens, multiply lengths in int, or loop repeat times for an empty body. Avoid claiming linear decoding time solely from stack push/pop counts while ignoring string copies.

## K — Practice

Must Do735 (reported Medium,35min),394 (Medium,40min); derive traces before coding. [Problem table](../PROBLEMS.md). Metadata/access unverified; learner status Not Started.

## L — Worked task

For3942[abc]3[cd]ef, first close createsabcabc,second appendscdcdcd,then e/f produceabcabccdcdcdef. Prefixes saved in frames preserve left-to-right concatenation across multiple top-level groups. For735[5,10,−5],−5 only meets the nearer10 and dies,so5 remains untouched: skipping10 to compare5 first would violate encounter order.

## M — Exercises

1. Compare asteroid stack with repeated adjacent-collision reduction, including equal/extreme magnitudes.
2. Specify decode grammar/budget and explain why2147483647[] must finish quickly. [Answers](../SOLUTIONS.md#6-simulations-and-decoding).

## N — Interview checks

Why only top survivor? It physically blocks earlier survivors. Is the stack necessarily monotonic in asteroid magnitude? No; it preserves survivors, not a sorted magnitude invariant. Does decoded final length alone bound runtime? No, nested materializations may repeatedly copy it. Does an explicit frame eliminate output explosion? No, budget checks address that separately.

## O — Revision and references

Recall survivor-prefix and enclosing-frame meanings, then derive transitions. Code, bounded generators and adjacent-reduction oracles are original. Shared Java ArrayDeque/checked-arithmetic sources: [receipts](../../research/source-checks.json), [references](../../REFERENCES.md). No live official LeetCode verification is claimed.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [394. Decode String](https://leetcode.com/problems/decode-string/) | Medium | Stack, Recursion, String | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#394) | Not Started |
| [735. Asteroid Collision](https://leetcode.com/problems/asteroid-collision/) | Medium | Stack, Array, Simulation | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#735) | Not Started |
| [20. Valid Parentheses](https://leetcode.com/problems/valid-parentheses/) | Easy | Stack, String, Parentheses | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#20) | Not Started |

[Previous lesson](../05-rectangles/README.md) · [Next lesson](../../12-queues-deques/01-fifo-representations/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
