# Phase 2 practice

Read the [phase chapter](README.md).

## Guided exercise

Model a `StockItem` with a validated SKU, nonnegative quantity and `reserve(int amount)` method. Keep state private, reject zero or negative attempts and preserve existing state on insufficient inventory. Test exact depletion and repeated rejection. In the linked catalog service, identify the persistence entity and request and response bodies.

## Independent exercise

Design a discount interface with fixed-amount and percentage policies. Show why subclassing each product for each promotion multiplies types. Test invalid percentages and discounts that exceed total.

Check the result against the [worked solution](SOLUTIONS.md) after trying it.
