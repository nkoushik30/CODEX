# Bloom filters and one-sided membership errors

## A — Purpose and contract

An insert-only Bloom filter stores m bits and k deterministic hash-derived positions per byte key. mightContain=false means definitely absent from this unchanged instance; true means possibly present. No deletion, synchronization, cryptographic security or adversarial error bound is provided. Key bytes are read during each call and not retained.

## B — Invariant and correctness

Adding a key sets every bit that a future lookup of identical bytes will inspect. Bits never clear, so an inserted key cannot be rejected. Other keys may happen to inspect only already-set bits, creating false positives. No true result proves presence. Hash arithmetic intentionally wraps long before floorMod maps into the bit array.

## C — Diagram

```text
insert key: positions h1,h2,...,hk become1
query: any0 => absent; all1 => maybe
No operation clears a bit.
```

## D — Algorithm steps

Validate bit count and hash count. Hash all bytes twice with separate fixed seeds. Generate positions from a+i*b, with odd b, using documented wrapping arithmetic and floorMod. Set those positions on insert; return false on the first zero bit during lookup.

## E — Java implementation

[Complete Java source](../examples/OrderedProbabilistic.java). Generated source has not been compiled or executed after the user’s testing waiver. Demonstration mains are examples, not recorded test results.

## F — Two normal and boundary traces

Normal: add bytes[1,2,3], then lookup of equal bytes returns true because all its positions are set. A second added key also remains present: insertion cannot clear the first key’s bits. Boundary: a fresh filter returns false for every key since k≥1. With m=1, adding any key makes every future key return true, demonstrating saturation. Empty byte keys are valid; changed bytes describe another key.

## G — Baseline and optimized approaches

An exact HashSet stores keys and has no false positives but much higher per-key memory. Bloom filters compactly reject most misses before an expensive backing-store lookup. Counting Bloom variants support deletion only with correct counter policies; clearing ordinary shared bits causes false negatives.

## H — Complexity

Hashing is O(key length), then O(k) bit accesses; storage O(m) bits. Under ideal independent uniform hashes, false-positive rate is approximately (1−exp(−kn/m))^k and optimal k≈(m/n)ln2. These approximations guide sizing; they are not proven bounds for this fixed educational double-hash implementation or hostile inputs.

## I — Recognition

Use as a prefilter in front of an authoritative store when false positives merely cause extra work. Do not use as the sole source for permissions, exact deduplication or proof of presence.

## J — Mistakes and failures

Do not delete by clearing bits, treat true as certain, or apply the ideal-rate formula as an adversarial guarantee. More insertions increase saturation. Consistent byte serialization is part of key identity.

## K — Practice

Original saturation and backing-store tasks below. No ordinary exact-set judge solution is mislabeled as a Bloom filter substitute. Learner status Not Started.

## L — Worked reasoning

With one bit and one or more hash probes, every key addresses bit0. After one insertion, every lookup passes, even if the key was never inserted. The no-false-negative property still holds; usefulness and correctness of rejection are separate concerns.

## M — Exercises

13. Reproduce both ordinary cases and boundary cases above; derive the proof without reading it. Then solve the corresponding [exercise](../EXERCISES.md). [Separate answer](../SOLUTIONS.md#13-bloom-filter).

## N — Interview checks

Why do false positives increase with load? More bits become1. Why can a Bloom filter safely skip an expensive lookup on false? A matching inserted key would have set every inspected bit.

## O — Revision and references

Review on days 1, 3, 7, 14 and 30. Original manual reasoning; external metadata/access remain unverified. [Execution policy](../../VALIDATION_REPORT.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [307. Range Sum Query - Mutable](https://leetcode.com/problems/range-sum-query-mutable/) | Medium | Design, Binary Indexed Tree, Segment Tree, Array, Divide and Conquer, Sqrt Decomposition | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#307) | Not Started |
| [327. Count of Range Sum](https://leetcode.com/problems/count-of-range-sum/) | Hard | Binary Indexed Tree, Segment Tree, Array, Binary Search, Divide and Conquer, Ordered Set, Treap, Merge Sort | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#327) | Not Started |
| [406. Queue Reconstruction by Height](https://leetcode.com/problems/queue-reconstruction-by-height/) | Medium | Binary Indexed Tree, Segment Tree, Array, Sorting | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#406) | Not Started |

[Previous lesson](../12-suffix-automaton/README.md) · [Next lesson](../14-heavy-light/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
