# Containerization scenario solutions

## Scenario 1

Move mutable cache to explicit volume, set permissions narrowly and keep image root read-only.

## Scenario 2

Revoke and investigate secret, rebuild without it, use workload identity and scan build context/layers.

## Scenario 3

Pin and attest immutable digest; compare provenance and redeploy traceably.

## Scenario 4

Use startup probe/grace period and accurate readiness; bound load memory/concurrency.

## Scenario 5

Fix ownership/read-only mount permissions, retain nonroot execution and verify least privilege.
