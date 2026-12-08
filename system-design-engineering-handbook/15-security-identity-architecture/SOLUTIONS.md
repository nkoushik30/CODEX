# Phase 15 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Use verified user and staff identities, explicit assignment records and object-level policy checks. Issue a short-lived scoped download token only after authorization. Keep objects private in storage. Log staff ID, action, operation ID and outcome without revealing the token or object body. Revoke implicated credentials, record exposure boundaries and ensure temporary links expire or can be invalidated within the promised horizon. Test a former reviewer, a different tenant and a revoked assignment.
