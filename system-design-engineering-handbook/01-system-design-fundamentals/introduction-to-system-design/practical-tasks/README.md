# Guided labs and independent challenges

Use a terminal, Bash, a full JDK 21, a text editor and the local chapter sources. Start from the repo root and run `./scripts/verify-foundations.sh`. Keep modified Java copies and scratch files out of the tracked implementation. Save only the commands, results and decision records you want to review. Delete your scratch build directory when done. Related introductory concepts are grouped around six decisions so each challenge produces a different engineering artifact. Read the [separate solutions](../solutions/practical-tasks.md) after attempting them.

## 1 · Scope and the reason to design

### SD-01 Guided · turn ambiguous availability into a checkable promise

A campus branch sells the last available book concurrently to readers. The existing stack is `reader → reservation command → inventory`. In a scratch note identify users, business outcome, in-scope reserve and retry behavior, exclusions and the minimum invariant. Run the Java demonstration and capture the `remaining=1` line. Write two acceptance checks with inputs and result statuses, then match them to the [test class](../tests/java/handbook/design/reservation/ReservationChecks.java). Your chosen contract must distinguish viewing an estimated stock count from committing a reservation. Measure success by demonstrating one allowed command and one rejected incident without negative stock.

### SD-02 Independent · bound a bike pickup design

A bike cooperative's website shows each station's estimated availability. The rental desk accepts a pickup promise for the final bike. Draw the system boundary, identify source of truth and specify an invariant and initial failure policy. Acceptance conditions must cover one bike, two simultaneous clients, and a lost response. Document whether updated maps and SMS are part of synchronous confirmation. Provide a context diagram, two input/output cases and one deferred requirement with an owner. The design may use a local model and requires no network service.

## 2 · High-level design, data and infrastructure

### SD-03 Guided · locate the crash evidence boundary

Use the [architecture views](../architecture.md). Draw `client → two API replicas → shared transaction store` and mark the notification dependency outside the confirmation path. Describe separately failure before commit, failure after commit and a read from a lagging replica. Walk the same operation key through each arrow and write the expected visible result. Acceptance is a diagram with the authority, authentication and durability boundaries plus a table with an explicit uncertain result when the store cannot be reached. A missing read from an asynchronously updating replica cannot prove the operation failed.

### SD-04 Independent · add a second failure domain

The library already runs two API copies on one host and the database on another host in the same facility. Sketch two candidate deployments for loss of that facility. Given an illustrative RTO target of 20 minutes and an RPO target of up to 5 minutes, specify failover gates, how to fence the old writer and three observable failure cases. Explain the impact on a reservation confirmed during the most recent five minutes. Compare a synchronous standby and an asynchronous copy by actual recovery semantics. Submit a deployment diagram and a simulation table with normal, failed and recovery checks. Do not assume replicas in separate processes occupy separate failure domains.

## 3 · Low-level and component design

### SD-05 Guided · trace immutable command and atomic mutation

Read the `Request` record, `ReservationStore` port and the `reserve` implementation. Build the provided source with the repo verifier. In a scratch test insert a case where one client uses the same key on two different SKUs. The second request must be a `KEY_CONFLICT`, leave the second SKU unchanged and preserve replay of the original success. Draw `Request → ReservationStore → two protected maps`, annotate the monitor and explain why a separate atomic mutation on each map would not protect the whole invariant. Verify exact result and stock before and after. The [solutions](../solutions/practical-tasks.md) include the complete scratch test body.

### SD-06 Independent · build a contract test for exact stock

Write a Java check against the `ReservationStore` boundary with one adapter for an item stocked at exactly two. Confirm `quantity=2`, then try a new key for one more and confirm rejection. Retry the first key and recover the original success. An invalid negative quantity must fail when creating the command. Your test must prove stock reached exactly zero using the local adapter's package-visible probe. Supply source and a reason why checking only HTTP status would miss a decrement on replay. Use the same package as the fixture for package visibility.

## 4 · Software architecture and change

### SD-07 Guided · record a decision when product semantics change

Copy the sample ADR format from [theory](../theory.md). Product now accepts a `PENDING` result immediately and needs final confirmation within five minutes. Draw `API → durable queue → keyed worker → status store → caller lookup`. Write decision drivers, alternatives, accepted option and consequences. Add cases for duplicate delivery and a queue older than five minutes. Verify that the contract gives the user a terminal status and that an accepted message never promises inventory prematurely. Include how clients look up status and how a worker can apply an operation once.

### SD-08 Independent · preserve callers while changing adapters

One team wants to replace the local store with a storage backed implementation. Design a versioned `ReservationStore` conformance plan using named cases: fresh reservation, repeated rejection, payload conflict, scope isolation and lost response. Create a comparison matrix separating checks that can run locally from checks requiring integrated storage and restart behavior. Demonstrate the local proof with the verifier and provide a migration sequence including rollout, rollback and post-rollback replay implications. Opening two independent empty in-memory copies gives no migration proof.

## 5 · Constraints and measurable estimates

### SD-09 Guided · trace capacity units and sizing changes

Use the [worked examples](../mathematical-analysis.md). Compute alternate storage with seven days of retention, 36,000 new confirmations per day, 500 bytes and two copies. Confirm `252,000,000 B`. Next use `TrafficEnvelope.estimate` with 120,000 attempts/day and peak multiplier 12. Compute and confirm peak about `16.67 attempts/s`. Mark logical bytes, failure assumptions and excluded storage costs. Because the example calculates rather than benchmarks, list the input observations needed to decide a real provisioning budget.

### SD-10 Independent · compare launch assumptions quantitatively

A promotion expects 100,000 users and an average of 3 attempts/day per user. Use a multiplier of 18, a mean response time of 60 ms and 150,000 new confirmations/day. Store confirmations for 14 days at 600 bytes each with three copies. Provide average and peak attempts/s, mean work in flight at peak and confirmation bytes. Repeat storage at 30 days and explain which number is most sensitive to a doubled multiplier versus doubled retention. Acceptance requires explicit units and rounded peak for planning. Add a small reproducible calculation using the provided Java helper or a spreadsheet. Record why this does not bound connection pool size.

## 6 · Trade-offs, operability and evidence

### SD-11 Guided · diagnose a hot SKU

Use a hypothetical report showing normal ingress and CPU, increasing p95 confirmation time, and rising inventory row lock wait on one popular item. Draw the critical path and write a first response: bound concurrent work at that key, preserve genuine result semantics and compare error rate plus queue depth. Run the local eight caller stress check to understand the invariant without inferring production performance. Submit a troubleshooting note with the evidence that would support or reject the lock hypothesis. Treat independent SKU throughput, one hot SKU and duplicate traffic as separate workloads.

### SD-12 Independent · trade immediate confirmation for predictability

Flash demand raises 28 attempts/s to 200/s for 30 seconds. A consumer initially processes 80/s. Estimate the backlog, drain time after traffic drops back to 28/s, and effect of doubling consumer count when one hot partition owns 90% of calls. Design a pending response, bounded queue policy and user-visible timeout behavior that do not invent success. Explain one alternative if pending is unacceptable. Verify with a small discrete flow model and include at least one overload test or table. Distinguish fluid estimates from measured latency and define what you'd observe during rollout.
