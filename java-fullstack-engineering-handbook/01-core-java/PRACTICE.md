# Phase 1 practice

Read the [phase chapter](phase-study.md).

## Guided exercise

Write a batch total program with a method `long sum(int[] values)` and a second method that parses command-line input. Promote the accumulator before overflow. Use `Math.addExact` if overflow should fail. Compile with the Core Java instructions and try `2 3 -4`, empty input, and `2147483647 2147483647`.

## Independent exercise

Build a verified order total in minor units with quantity, unit cost and tier. Reject invalid numeric input and show an overflow test. Describe why accumulating in `double` is unsuitable for the stated contract.

Check the result against the [worked solution](SOLUTIONS.md) after trying it.
