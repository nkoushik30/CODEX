# Randomized selection, reservoir sampling and Fisher–Yates

## A — Purpose and contract

Randomized quickselect mutates an int array and returns a zero-based sorted rank. Fisher–Yates shuffles in place. Reservoir sampling chooses up to k stream positions without knowing final length, allowing null values. Uniformity assumes the supplied bounded RandomGenerator draws are uniform; fixed seeds reproduce examples but do not provide cryptographic security.

## B — Invariant and correctness

Quickselect’s three-way partition keeps values below, equal to and above the pivot; the rank determines which unresolved interval remains. Random pivots give expected constant-fraction progress, hence expected linear work. Fisher–Yates picks a uniform item for each final position from all remaining items; multiplying conditional probabilities yields1/n! per permutation. Reservoir induction: after t items every position has inclusion probability k/t. On item t+1, select it with probability k/(t+1), and replace each previous slot with probability1/(t+1), leaving each old item with probability(k/t)(1−1/(t+1))=k/(t+1). The stronger uniform k-subset induction follows the same replacement symmetry.

## C — State diagram

```text
uniform choice -> invariant after next position/item
```

## D — Algorithm steps

Quickselect chooses a random pivot, partitions and keeps only the rank-containing region. Shuffle loops i from n−1 down to1 and swaps with random j in[0,i]. Reservoir fills its first k slots, then for item count seen draws a uniform index[0,seen); replace when index<k.

## E — Java implementation

[Complete Java implementation](../examples/OfflineRandomAlgorithms.java). New sources are generated without compilation/execution; canonical sources retain their historical status. Read declared dependencies and domains before adapting interfaces.

## F — Two normal and boundary traces

Controlled quickselect: [4,1,3,3,2], rank2, pivot3 partitions to lower{1,2}, equal{3,3}, upper{4}; answer3. Controlled shuffle: [1,2,3], choose j=1 at i2 then j=0 at i1, yielding[3,1,2]. Reservoir k2 over a,b,c: keep a,b, then controlled draw j=1 replaces b with c. Boundary: k0 returns empty while consuming the stream; k>stream length returns all seen items; empty/singleton shuffle is unchanged; quickselect rejects empty rank.

## G — Baseline and optimized approaches

Sorting before selecting costs O(n log n). Deterministic median-of-medians supplies worst-case linear selection with larger constants. Sampling by repeated random choice can duplicate positions; reservoir samples positions without replacement. Sorting random floating keys is not a justified uniform shuffle when keys collide.

## H — Complexity

Quickselect expected O(n), worst O(n²), O(1) auxiliary storage; shuffle O(n)/O(1); reservoir O(N) stream traversal and O(min(k,N)) storage. Reservoir count overflow rejects beyond Long.MAX_VALUE positions.

## I — Recognition

Unknown-length streams imply reservoir sampling; uniform permutations imply Fisher–Yates; one rank without full order suggests quickselect. Distinguish Las Vegas always-correct randomized running time from Monte Carlo possible-error answers.

## J — Mistakes and failures

Never use randomInt()%bound, omit the inclusive i endpoint in shuffle, or assume a fixed seed protects against adversarial pivot patterns. Sample duplicate VALUES can still be distinct sampled positions. The traces specify controlled choices, not claimed seeded execution outputs.

## K — Practice

LC215 Kth Largest Element in an Array, LC384 Shuffle an Array, LC398 Random Pick Index and LC382 Linked List Random Node (35–50 minutes). Metadata/access unverified; Not Started.

## L — Worked reasoning

Quickselect’s three-way partition keeps values below, equal to and above the pivot; the rank determines which unresolved interval remains. Random pivots give expected constant-fraction progress, hence expected linear work. Fisher–Yates picks a uniform item for each final position from all remaining items; multiplying conditional probabilities yields1/n! per permutation. Reservoir induction: after t items every position has inclusion probability k/t. On item t+1, select it with probability k/(t+1), and replace each previous slot with probability1/(t+1), leaving each old item with probability(k/t)(1−1/(t+1))=k/(t+1). The stronger uniform k-subset induction follows the same replacement symmetry.

Controlled quickselect: [4,1,3,3,2], rank2, pivot3 partitions to lower{1,2}, equal{3,3}, upper{4}; answer3. Controlled shuffle: [1,2,3], choose j=1 at i2 then j=0 at i1, yielding[3,1,2]. Reservoir k2 over a,b,c: keep a,b, then controlled draw j=1 replaces b with c. 

## M — Exercises

6. Work both ordinary examples, then a boundary variant. State the numeric/domain hypotheses and compare the baseline. Use [separate exercises](../EXERCISES.md) before [answers](../SOLUTIONS.md#6-randomized-sampling).

## N — Interview checks

Why is reservoir sampling unbiased without knowing N? Each arrival updates the invariant for the prefix seen so far. Can expected quickselect time be described as a worst-case bound? No; bad pivot sequences remain possible.

## O — Revision and references

Review on days 1,3,7,14,30. Original derivation/manual traces. Metadata/access remain unverified. No new execution checks were run. [Validation policy](../../VALIDATION_REPORT.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../05-tree-indexing/README.md) · [Next lesson](../07-string-matching/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
