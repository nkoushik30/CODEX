# Phase 10 practice

Read the [phase chapter](README.md).

## Guided exercise

Run the catalog authentication tests. Verify missing and invalid token writes are rejected. Confirm allowed public reads and an authenticated write to a valid route. Inspect the default deny rule and identify why the local bearer demo does not use browser sessions.

## Independent exercise

Replace the local token validator with a real issuer integration in a scratch configuration. State issuer, expected audience, key rollover, per-tenant authorizations and tests for valid-but-wrong-tenant requests. Keep any credentials external.

Check the result against the [worked solution](SOLUTIONS.md) after trying it.
