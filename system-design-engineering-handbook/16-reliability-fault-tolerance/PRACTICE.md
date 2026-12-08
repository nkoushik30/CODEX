# Phase 16 practice

Read the [phase chapter](README.md).

## Guided exercise

Make a scratch snapshot of a local store and write a record after snapshot time. Restore the old snapshot into a separate folder. Check which committed data is lost and how long restoration takes in your local environment. Compare to an assumed RPO, and document when these numbers would fail to predict production.

## Independent exercise

Budget 20 minutes RTO and 3 minutes RPO. Detection takes 4 minutes, failover 7, data verification 5 and traffic restoration 6. Replica lag peaks at 90 seconds. Diagnose failures and propose evidence-backed changes.

Check the result against the [worked solution](SOLUTIONS.md) after trying it.
