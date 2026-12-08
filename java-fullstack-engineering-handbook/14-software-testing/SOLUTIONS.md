# Phase 14 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Unit test totals and validation with pure inputs. Integration-test transaction and replay against the target database, with injected remote timeouts and a small test-run budget. Test auth policy through the security filter. Use E2E for one happy path and one recoverable unknown result, and contract checks against provider fixtures. Confirm the lost-response test observes one payment effect instead of simply checking a response code.
