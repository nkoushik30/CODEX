# Requirements engineering worked practice

## SRE-02 · clinic appointment

Possible business outcomes are fewer missed scheduling opportunities and fewer status calls. Patients need to distinguish a temporary hold from confirmation. Staff need to see eligible requests without exposing patient notes. Rules: hold one slot until the committed lease window, release it once on expiry or cancellation, confirm only if the original owner still holds it. When availability is zero, show a documented absent state and accessible staff contact. An SMS vendor, DB engine or webhook are implementation choices unless an external constraint mandates a contract. Test an expired hold and two competing patients, with observable states and one count of claimed slots.

## SRE-04 · trace platform constraints

Inventory request routing, app compute, primary/replica, backups, exports, logs, metrics ingestion and integrations. Write one constraint record with an accountable privacy reviewer, and a region evidence gate on each record location. The reminder interface can be in scope without copying personal data that aren't needed to send it. Identify and verify source authorization, minimum fields and deletion policy. Out of scope can be new marketing email automation, provided it does not become an unreviewed alternate data path. Add a failure test for a misconfigured log export that attempts to route outside the approved region.

## SRE-06 · rates and storage

Daily attempts are `18,000×4 = 72,000`. Average `72,000/86,400 = 0.8333/s`. Estimated peak 12.5/s, about 750 attempts per peak minute under an even minute assumption. At 8× and 30× the estimates are about 6.67/s and 25/s. New outcomes/day are 24,000. Payload `24,000×250×45×2 = 540,000,000 B`, 0.54 decimal GB. Account for indexes, duplicates, replay outcomes, backups and protocol overhead. Instrument actual arrival shape and revisit after the first representative peak event. An estimate does not independently prove rate or latency.

## SRE-08 · booking acceptance

Last slot plus two valid requests leads to one confirmation and one conflict or unavailable, with one count update. Unsupported duration fails before mutation with a distinct input error. Only the authenticated owner or delegated actor can cancel. A cancelled booking cannot be cancelled into a second effect. Define the expiry policy as explicitly reject an expired retry key or treat it under a distinct, reviewed product contract. Avoid returning private booking metadata for an unauthorized lookup. Test the choice of 404 or 403 so clients receive predictable and appropriately scoped outcomes.

## SRE-10 · consumption of a combined budget

At 99.75% good, 0.25% of 20,000 or 50 events may be bad. Slow plus timeouts are 54. Good is 19,946, `19,946 / 20,000 = 99.73%`. The budget is exhausted by 4 events. Track `UNAVAILABLE` business outcomes as separate sourced counts. A prompt correct rejection can still meet the service's success and duration contract. Define exception and timeout labels so they cannot masquerade as correct business behavior. Report both success at the defined boundary and available options to users.

## SRE-12 · delegated support boundary

Make the staff status action depend on validated identity, assigned scope and a short expiry. Verify authorization at use rather than trusting a UI. Reject cross-account, stale and removed delegation; consider issuer or introspection outage as a reason to fail closed for access to private data. Audit actor category, scoped operation, resource reference and outcome without sensitive results. Release gate: all supported staff paths verify current assignment. Observe denied attempts and token verification failures with bounded labels, and test the revoked assignment through both direct API and UI path.

## SRE-14 · necessity and dependencies

No oversell is typically a must. Reminders and predicted pickup windows can often be should/could and treated separately from confirmation. Accessibility preference that is necessary to retrieve an actual booking may become must for equitable completion. Ask affected users and the accessibility owner which outcome the setting enables. If needed, prioritize that path and move prediction out of release. The decision belongs in the backlog and acceptance cases. Priority is grounded in the user promise and mandatory constraints rather than popularity alone.
