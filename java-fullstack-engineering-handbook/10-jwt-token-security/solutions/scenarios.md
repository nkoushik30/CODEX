# JWT and Token Security scenario solutions

## Scenario 1

Reject audience mismatch; a valid signature does not mean token is intended for this service.
## Scenario 2

Use overlap/rotation period and known key ID mapping, then retire after maximum token lifetime.
## Scenario 3

Revalidate current authorization or use short expiry/revocation/version state based on required immediacy.
## Scenario 4

Remove it; URLs leak through logs/history/referrers. Use secure header/cookie transport and CSRF controls if needed.
## Scenario 5

Signature does not encrypt; remove sensitive data or use suitable encryption and access design.
