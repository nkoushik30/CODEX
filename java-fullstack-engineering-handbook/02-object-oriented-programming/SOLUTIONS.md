# Phase 2 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

A `DiscountPolicy` accepts an immutable quote context and produces a new validated result. Construct it at the composition root. Keep a nonnegative amount invariant and document whether a nominal discount larger than total is capped or invalid. Add a fake policy for a test and an interface contract asserting stable currency. A virtual call dispatches the selected policy without making the product inherit its rules.
