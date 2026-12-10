# Huffman prefix coding and optimal merge trees

## A — Purpose and contract

The immutable reusable model uses byte symbols0..255 and nonnegative long training frequencies. Zero-frequency symbols are absent. Codes are explicit text strings of0/1, not a compressed file format. Encode rejects unknown symbols. Decode rejects nonbits/incomplete codes and throws before exceeding a caller-supplied output cap. One-symbol alphabets use code0; empty model accepts only empty data. Costs/frequency sums use BigInteger.

## B — Invariant and proof

In an optimal full binary prefix tree with≥2 leaves, two least-frequent symbols can be placed as sibling leaves at maximum depth: swap them with deepest siblings, which cannot increase weighted length because smaller weights absorb greater depths. Contract those siblings into a parent whose frequency is their sum. The contracted tree must be optimal for the reduced instance, or a better one could be expanded to improve the original. Induction justifies repeatedly merging the two smallest weights.

Decoding follows edges until a leaf, emits its symbol, then restarts at root. No leaf is a prefix of another, so the parse is unambiguous. The single-symbol0 convention carries one bit per symbol rather than relying on an external decoded-length field.

## C — Model

```text
A5 B2 C1: merge C1+B2→3, merge3+A5→8
         root8
       0/     \1
      3       A5
    0/ \1
   C1  B2
A=1, B=01, C=00; weighted bits5+4+2=11
```

## D — Steps

Create leaves for positive frequencies. Pop the two smallest frequency/minimum-symbol nodes, join as left/right, and push the parent until one tree remains. Walk the trie iteratively to build code strings. Encode concatenates codes with a checked textual-length bound. Decode traverses per bit, grows a bounded byte buffer and checks final traversal ended at root.

## E — Java implementation

[HuffmanCodec.java](../examples/HuffmanCodec.java) contains the entire model. [GreedyExactChecks](../tests/GreedyExactChecks.java) computes optimal prefix cost with an independent DP over all root partitions of leaf subsets, checks prefix freedom, and roundtrips random byte arrays. [Pinned Princeton source](https://github.com/kevin-wayne/algs4/blob/7bb62c32f03fec900f0cc796a548ab992feffe4e/src/main/java/edu/princeton/cs/algs4/Huffman.java) was retrieved/read; see receipts.

## F — Normal and edge dry runs

Normal frequencies A5/B2/C1 produce A1/B01/C00, cost11. EncodingABCA gives101001; decoding bits1|01|00|1 returnsABCA. Edge a single symbol42 produces code0 and two symbols encode00; bit1 is invalid for that model. Empty input/model encodes/decodes empty. In the three-symbol model, bits0 end at an internal node and are rejected as incomplete.

## G — Approach comparison

Fixed8-bit byte coding uses8 bits per input symbol without a model. Optimal prefix coding gives shorter average codes for skewed frequencies but requires sharing/serializing a model. Combining two largest weights can make common symbols unnecessarily deep. Huffman is optimal among binary prefix codes for fixed symbol frequencies, not among all compression methods or models.

## H — Complexity

For σ≤256 active symbols, heap building/merging is O(σ log σ) BigInteger comparisons/additions. Materialized code prefixes/table may use O(σ²) characters in a maximally skewed tree; the iterative traversal has no JVM recursive frames. Encoding n symbols producing B textual bits costs O(n+B), storing O(B). Decoding B bits to K bytes costs O(B+K) with geometric buffer growth and O(K) output/workspace; cap checks bound emitted bytes, not input-string storage. BigInteger arithmetic depends on sum-frequency bit length.

## I — Pattern recognition

“Minimize sum(weight·depth) in a binary tree” suggests optimal merging; combining two weights adds exactly their sum to eventual weighted path length. The same cost recurrence appears in minimum rope-connection cost, though a codec also needs symbol/code ownership and decoding rules.

## J — Mistakes

Do not promise an actual8× compression factor for textual bits, omit model transmission costs, use overflowing frequency sums, decode with a mismatched model, or give a single symbol an empty code without a count/framing contract. Deterministic ties are by subtree minimum symbol; equal cost does not imply one unique optimal code table.

## K — Practice

Local task: roundtrip all256 byte values, then skewed and single-symbol distributions. Compare weighted cost with the subset-tree DP on≤6 symbols. Shared LC1167 minimum merge-cost adapter lives in Chapter15; its metadata is secondary/unverified. Learner status Not Started.

## L — Worked problem

The first merge1+2 adds3 to weighted cost; merging3+5 adds8, total11. Leaf depth accounting gives the same result1·2+2·2+5·1. For one symbol, mathematical empty-code cost could be0 if an external count is given, but this API deliberately uses frequency·1 so the bit stream itself identifies the number of repetitions.

## M — Exercises

1. Build codes for four equal frequencies with the tie rule.
2. Explain malformed final-prefix rejection.
3. Account for model and text-bit storage in a compression claim. [Answers](../SOLUTIONS.md#7-huffman).

## N — Interview questions

Why merge least frequencies? Deepest siblings can carry them without worsening cost. Is Huffman necessarily canonical? No, deterministic tree ties do not implement the separate canonical-code construction. Does this class serialize its model? No; encoder and decoder reuse the same constructed model.

## O — Revision and references

Original proof and implementation; [recorded source receipts](../../research/source-checks.json) distinguish retrieved references from unavailable official metadata. Local tests are not online submissions. The textbook exchange is explained above; original code differs from Princeton framing, tie conventions, traversal and arithmetic.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [45. Jump Game II](https://leetcode.com/problems/jump-game-ii/) | Medium | Greedy, Array, Dynamic Programming | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#45) | Not Started |
| [55. Jump Game](https://leetcode.com/problems/jump-game/) | Medium | Greedy, Array, Dynamic Programming | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#55) | Not Started |
| [134. Gas Station](https://leetcode.com/problems/gas-station/) | Medium | Greedy, Array | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#134) | Not Started |

[Previous lesson](../06-gas-candy/README.md) · [Next lesson](../08-greedy-feasibility-search/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
