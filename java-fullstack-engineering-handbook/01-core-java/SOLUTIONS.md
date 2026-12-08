# Phase 1 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Parse and validate inputs at the boundary. Use `Math.multiplyExact(quantity, price)` with `long` operands, then apply a percentage with documented rounding using `BigDecimal` when needed. Keep output construction outside calculation. Test exact zero, invalid negative, boundary quantity and a combination whose product overflows `long`. A `long` can still overflow, so choosing a wider type does not replace validation.
