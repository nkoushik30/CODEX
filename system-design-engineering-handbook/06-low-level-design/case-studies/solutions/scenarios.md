# Low-Level Design Case Studies: Parking Lot scenario solutions

## Scenario 1

Reserve atomically with durable uniqueness/compare-and-set and return one success; verify race behavior.
## Scenario 2

Do not free or charge twice blindly; persist payment intent/idempotency key, reconcile outcome and make exit retry-safe.
## Scenario 3

Commit spot and ticket in one database transaction; reconcile historical orphan states if migrating existing data.
## Scenario 4

Apply eligibility/allocation policy explicitly, monitor reserved capacity and test that general requests cannot violate it.
## Scenario 5

Use an atomic active-to-completed transition and idempotent outcome; one request performs release and duplicates return known completion.
