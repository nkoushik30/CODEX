# Phase 17 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Enroll the new feature and monitor completeness and parity before making it required. Keep the old inference path and compatible schema during canary. Log artifact and feature versions, stable IDs and status without including sensitive raw input. Define where fallback goes and how it is measured. Revert routing to A independently of data backfill, and verify delays and version skew.
