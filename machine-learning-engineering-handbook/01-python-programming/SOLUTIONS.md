# Phase 1 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Construct new dictionaries or immutable records at the boundary. Validate `type(x) is int` where bool must be rejected. Convert with `/1000`, keep unit in the output field name and record empty inputs separately. Feed the same rows twice and verify identical outputs with the original untouched. Test nested ownership if your transform changes children.
