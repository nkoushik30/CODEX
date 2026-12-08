# Phase 15 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Record the order transition and original payment reference. Treat uncertain payment separately and query the provider before any retry that could charge again. Require same payment identity, bounded reconciliation and stable cancellation compensation for stock. Keep a customer-visible status and monitor aged pending orders. If payment confirms after abandonment, follow the product's refund or fulfillment contract.
