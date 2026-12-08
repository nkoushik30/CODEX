# Phase 16 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Observed model RTO is 22 minutes, 2 above target. Seek safe reductions such as prevalidated recovery steps and improved detection. The assumed 90 s peak lag appears inside RPO only if measured at failure and replicas can recover to the stated point. Test the full failure chain, verify replay of a lost response and record data reconciliation for any lost writes.
