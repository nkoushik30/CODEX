# OAuth 2.0 and OpenID Connect scenario solutions

## Scenario 1

Register exact URI patterns and reject open redirects; test malicious redirect variants.
## Scenario 2

Require access token with matching resource audience and validate token type/claims.
## Scenario 3

Bind unpredictable one-time state to user-agent session and reject mismatch/replay.
## Scenario 4

Revoke token family/session and require reauthentication; investigate possible theft.
## Scenario 5

Use issuer-configured trusted discovery/JWKS, not token-selected key URL.
