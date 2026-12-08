# Worked solutions for the five scenarios

## SDS-01 · protect booking and decouple reminders

```mermaid
flowchart LR
    Client[Booking client] --> API[Authenticated reservation API]
    API --> Store[(Slots and replay outcomes)]
    Store -.-> Worker[Outbox delivery worker]
    Worker --> Mail[Reminder provider]
```

Model a slot as a single unit of inventory. Return a confirmed outcome only after the write and replay result commit. If email is required, use an outbox entry tied to the transaction and a retrying worker. Capture a stable downstream notification identity and tolerate retries. Replay the same client and key after a lost response. A different slot under the same key reports conflict. In the Java [verifier](../../../scripts/verify-foundations.sh), race two or more independent requests against one unit and check there is only one stock mutation. For the durable implementation, add a test that commits during mail outage and confirms operator-visible notification lag. Holding the confirmation open for an email response gives the email provider control of booking latency and can lead to client retries while the booking is already committed.

## SDS-02 · isolate the hot key first

At 90% of 200 attempts/s, the hot SKU receives about 180/s. Assuming 80/s sustainable completions for that SKU, the unconstrained queue grows by 100/s, producing about 3,000 pending requests in 30 seconds. That is a modeled bound under assumed stable rates. It excludes retries and queue wait feedback. The measured distinction between hot and other p95, row lock wait and relatively low CPU supports a datastore contention hypothesis. Confirm by measuring transaction lock time and holding period at a representative offered load, with a control of balanced SKU distribution.

Prefer a bounded per-key admission limit under the given synchronous contract. Retry guidance must preserve the original request identity and jitter across clients. If the admission limit rejects before a command is accepted, clearly report temporary overload. Limit global storage dependency concurrency too. Measure admitted traffic, overload responses, end to end p95, lock time, tail latency on other SKUs and no-oversell assertions. Roll out per item or traffic slice and pause if the tail spreads to other items or genuine outcomes change. Waiting in a large queue can keep acknowledgments synchronous in name while missing the user's deadline. Adding API replicas can worsen the number of database contenders. An asynchronous product contract is a separate alternative with pending status and its own deadlines.

## SDS-03 · resolve unknown outcome against authority

Correlate the original caller and replay key with the terminal operation record at the primary. A committed record followed by a lost response explains why the client timed out even though stock decreased. A missing lookup on a lagging replica does not disprove the commit. Check trace IDs, server response, transaction origin and replica lag. If the authoritative row exists and matches the caller, return the recorded result. If the primary is unavailable, report temporarily unknown and avoid applying without the same durable key. A read-after-write contract can use primary lookup or a replica with a verified position covering that commit. Test by discarding the returned value of `reserve` in the local case and retrying. Then in an integration environment force a real response loss after commit and delay replica replay. Confirm duplicate mutations do not appear. Reconcile any customer notification against source-of-truth state.

## SDS-04 · derive scope at the trust boundary

The API obtains verified tenant and caller identity from authentication. Incoming headers cannot change that authorization decision. Query only within authorized `(tenant_id, caller_id, request_key)` scope, with a matching unique storage constraint. Record a canonical command representation and prior outcome. Treat changed input at the original identity as conflict. Give authorized users a documented replay window. After it expires, the original key must either be explicitly rejected by a key generation policy, marked by a tombstone for the needed time, or handled under a clearly disclosed semantics change with product sign-off. Eviction of keys without a policy can turn an old retry into a new reservation. For 10,000 distinct new keys/day and one day of steady retention, budget roughly 10,000 active records per tenant before overhead, tombstones and spikes. Rate-limit per scope and include an alert on growth, without logging raw keys. Test two distinct identities using the same request key, changing payload under one identity and rejection of cross-scope reads. Verify the expired window behavior in a controlled clock fixture for the actual storage adapter.

## SDS-05 · recovery choice follows the business promise

At steady rate, one minute corresponds to `72,000 / 1,440 = 50` confirmations. At ten times that rate the same minute represents roughly 500. These are expected counts under the assumptions rather than bounds on lost bookings. First detect an outage, then establish an application and storage fence so stale writer epochs cannot commit. Verify the replica's replay position and promote under a documented policy. Probe route, replay state and invariant before admitting writes. Open traffic in stages. Reconcile accepted confirmations that might be absent from the promoted state and surface unresolved outcomes to service operators. An old writer that reconnects must rejoin as a follower under the current epoch and cannot accept commits under its old epoch.

```mermaid
flowchart LR
    Client[Clients] --> Router[Route to current writer]
    Fence[Enforced owner and epoch] --> Active[Current write region]
    Fence --> Backup[Standby only until promoted]
    Router --> Active
    Active -->|Asynchronous log| Backup
```

Partitioning inventory by regional allocation may let each region write during inter-region outages if stock cannot escape allocated quotas. That changes availability for a sold-out quota and adds rebalancing and ownership complexity. It also needs defined cross-region replay behavior. Choose it only if local availability during partitions outweighs the business effect of local stock exhaustion. Verify a table-top sequence covering normal write, primary isolation, promotion, ambiguous replay and stale writer recovery. Test durability and timings on the actual topology before claiming the RPO and RTO.
