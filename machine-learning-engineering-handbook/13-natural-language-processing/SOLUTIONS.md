# Phase 13 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Subtract the maximum before exponentiation. Normalize `[e^-2,e^-1,1]` by its sum, approximately `[0.0900,0.2447,0.6652]`. Under a standard causal mask the token at index 1 may attend to positions 0 and 1. It cannot use position 2. Verify padded or all-masked rows have a defined policy instead of blindly dividing by zero.
