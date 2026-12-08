# Phase 4 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Make a value type with validated currency and nonnegative minor-unit amount, and use a policy that receives a quote context and returns a new amount in that currency. Record creation and expiry as `Instant` values. Inject a clock and check `!now.isBefore(expiresAt)` at redemption. Assert equality at the expiry boundary and reject a currency mismatch before a discount is applied. Money conversion belongs in a distinct explicit operation.
