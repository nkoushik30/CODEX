# Exact counts of indexed longest increasing subsequences

## A — Purpose and contract

countLis returns maximum strict LIS length and exact BigInteger number of indexed choices achieving it. Equal-valued occurrences at different positions remain different choices. Empty input has one empty optimum of length0 in the core; the673 adapter maps empty input to0 for a conventional practice-interface boundary. Quadratic cap5000 applies.

## B — State and correctness

For each endpoint i store length[i]=1,count[i]=1. For compatible j<i, if length[j]+1 improves the length, replace BOTH length and count with the predecessor's values. If it ties the best length, add count[j]. Paths ending at different previous indices are disjoint indexed choices, so addition is exact. Finally sum counts only at endpoints whose length equals the global maximum. A shorter subsequence's counts must not survive after a strictly longer improvement.

## C — State diagram

```text
input [1,3,5,4,7]
length [1,2,3,3,4], counts [1,1,1,1,2]
LIS: indices[0,1,2,4] or[0,1,3,4]
```

## D — Algorithm steps

Initialize endpoint singleton states, scan prior smaller values, distinguish strict improvement from tie, and aggregate only globally longest endpoints. BigInteger addition preserves counts. Return the explicit empty base before allocating endpoint states.

## E — Executable Java

[DpSequences.java](../examples/DpSequences.java), [DpSequenceChecks.java](../tests/DpSequenceChecks.java). Source arrays remain unchanged; returned index/value lists are immutable. Quadratic/count routines explicitly cap n at5000; tails methods are subject to ordinary time/memory limits rather than that cap. The oracle enumerates all index masks, computes strict validity and counts maximum-size masks, retaining repeated-value identities.

## F — Normal and boundary dry runs

Normal displayed input returns length4/ways2. Boundary[2,2,2] has length1/ways3; no equality extension is allowed. Empty core returns0/1, whereas its judge wrapper explicitly returns0 ways for empty input. One hundred increasing value groups with each value duplicated have length100 and exact2^100 indexed LIS choices.

## G — Approaches

Counting all masks is exponential; endpoint DP shares suffix/prefix structure. Ordinary tails records one best endpoint per length and loses how many compatible paths reach it. Counting can also be optimized with compressed Fenwick/segment trees storing(maxLength,exactCount) pairs, but that richer data structure is not implemented by this simple tails method.

## H — Complexity

O(n²) comparisons/additions and O(n) endpoint entries. Counts≤2^n have O(n) bits, so a safe bit-work bound is O(n³) and payload O(n²) bits. Lengths fit int; exact counts do not generally fit long. No recursion. The teaching cap does not eliminate growing-number costs.

## I — Recognition

When an optimization asks “how many optima,” track both objective value and count. Replacement-on-improvement and addition-on-tie is a reusable combine rule; shorter candidates must contribute no counts to the optimum.

## J — Mistakes and failures

Do not count distinct value strings when index identity is requested, add counts after a worse candidate, retain singleton count after a longer predecessor replaces it, count equal values as increasing, or assume the number of optima is polynomial because the length is bounded by n.

## K — Practice

LC673 Number of Longest Increasing Subsequence, reported Medium,50 minutes; Not Started, official verification/access unknown. Wrapper checks BigInteger→int at its boundary; large local exact counts remain supported by the core.

## L — Worked reasoning

For duplicated groups(0,0),(1,1),...,(99,99), every LIS chooses exactly one of each pair. Independent binary choices multiply to2^100. All those paths end in only two final indices, showing why per-endpoint counts can be enormous despite a small state table.

## M — Exercises

21. Reproduce length/count arrays, derive2^100 and explain replacement versus addition. [Answers](../SOLUTIONS.md#21-lis-counts).

## N — Interview checks

Why sum several endpoints? Optimal sequences can end at different positions. Why count index choices separately? They are distinct selections under this contract. Can one tail value retain all counts? No.

## O — Revision and references

Original Java17/proofs and independent mask/action-tree oracles. Pinned CP LIS was retrieved/read on2026-12-10; [receipts](../../research/source-checks.json) and [reference notes](../../REFERENCES.md). Stock state derivations are original and use the already retrieved DP framework. Official practice metadata/access remains unverified; no online acceptance claimed.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)
