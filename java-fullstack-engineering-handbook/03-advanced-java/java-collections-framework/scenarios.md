# Collections Framework scenarios

Attempt these with Java 21 synthetic data before reading [reference solutions](solutions/scenarios.md).

## COL-01 · Stable daily report
A warehouse report groups repeated item codes and must preserve first-seen order. Implement count aggregation and output ordering. Deliver tests for duplicate codes, empty input and deterministic output. Check the expected count for a synthetic sequence and avoid relying on HashMap order.

## COL-02 · Mutable key incident
An inventory cache stores a mutable SKU key and later cannot retrieve a present entry. Reproduce with a key whose equals/hashCode uses a mutable field. Show a fix with immutable key state or remove and reinsert under a controlled boundary. Verify distinct equal keys behave consistently.

## COL-03 · Priority queue misunderstanding
A dispatch team assumes iterating a PriorityQueue emits sorted jobs. Create jobs with ties and prove the observed iterator contract. Implement deterministic repeated removal using a comparator that breaks priority ties by job ID. Validate resulting order.

## COL-04 · Shared frequency updates
Two worker threads lose increments in a shared HashMap. Replace the compound update with an appropriate concurrent map operation. Add a bounded concurrent test and explain the exact atomicity scope. Compare final count to submitted updates.

## COL-05 · Collection memory tradeoff
A request path uses LinkedList for random indexed reads over a large immutable page. Compare suitable alternatives using realistic access patterns and explain asymptotic behavior and allocation costs. Deliver a benchmark plan, not a fabricated performance claim.
