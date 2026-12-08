# Phase 10 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Configure resource-server JWT verification against an approved issuer and explicitly validate audience. Verify key renewal using the provider's documented method. Translate scopes and record ownership together, return 401 for missing or invalid authentication and 403 for insufficient authorization according to contract. Verify wrong issuer, expired token, foreign audience and protected tenant access with synthetic fixture tokens.
