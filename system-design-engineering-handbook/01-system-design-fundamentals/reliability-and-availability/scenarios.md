# Reliability and availability scenarios

Compare your designs with the [reference decisions](solutions/scenarios.md).

1. **Customers cannot reach checkout.** DNS errors appear in client diagnostics. Ingress reports 100% successful arrivals. Define the missing measurement and decisions it informs.
2. **Two replicas fail together.** Both are scheduled on different nodes in the same zone and use shared credentials and rollouts. Identify design changes and validate them.
3. **Fast recovery, old state.** Checkout is usable within ten minutes, but recovered orders stop 20 minutes before failure. Check RTO ten minutes and RPO five minutes.
4. **One outage, many alerts.** Health checks report six overlapping intervals. Finance totals all intervals while on-call reports an apparently smaller SLA impact. Reconcile method and scope.
5. **Budget consumed before launch.** An objective shows a spent rolling budget while the contractual dashboard still passes. Decide whether to continue a risky rollout and specify a transparent decision process.

## Fixture and acceptance details

### SD-REL-01 · Architecture implementation

A small repair marketplace wants a reliable checkout journey. Browser traffic reaches DNS, edge and an order service. In a 10-minute exercise, 950 arrived requests succeeded and 50 eligible attempts failed to reach the edge with DNS errors. Customers retry orders while the origin reports perfect success. Define an end-to-end indicator and correlate attempts from the edge and a client or synthetic source. Use the lab, a text diagram and synthetic attempts. Deliver the denominator policy, tracing boundary, failure classification and sample measurement. Verify origin 100% and journey 95%, with transparent missing-data and test-traffic policy. Store no actual customer identifiers and remove derived scratch CSVs.

### SD-REL-02 · Scalability and optimization

A ticketing partner wants continued reservation during a zone failure and up to 120 requests/s during a burst. Two app replicas each sustain 80 requests/s at the target latency in a synthetic lab estimate, both on one zone and reliant on a single database writer. A zone loss causes complete interruption. Compare independent placement, survivor headroom, staged rollout and write path variants. Deliver a dependency diagram, capacity calculation and one scoped failover drill. Acceptance requires identifying that one 80 requests/s survivor cannot carry 120, and showing headroom or explicit admission for a feasible change. Use the lab model and no live deployment. Reset the temporary model inputs and logs after verification.

### SD-REL-03 · Production troubleshooting

A school supplies vendor sees a gap in orders after its storefront recovers. Logs indicate impact at tick 120, service usable at 129 and recovered state at 100. Reads pass at 128, before writes are verified. Operations wants checkout opened within 10 ticks and restored data at most five ticks old. Trace the distinct recovery milestones and inspect synthetic restore and order records before declaring both objectives satisfied. Deliver a timeline, RTO and RPO result, diagnostic evidence and a follow-up replay plan. Verify the results with the lab, define what can be reconciled, keep order identifiers synthetic and remove test snapshots.

### SD-REL-04 · Reliability and audit

A hosting cooperative calculates service credit for a regional incident. Its probe and edge raise partially overlapping alerts. In a window [0,60) they report [4,14), [10,20) and [58,65). A finance sheet currently sums 27 ticks and would overstate exposure. Define an auditable contractual measurement including client scope and window, then compute duration, percent and independent request outcomes if data is available. Submit the calculation and separate incident event table. Verify downtime 18 ticks and 70% time availability under the stated scope, including clipping and union. Use a fresh scratch spreadsheet or Python lab and remove synthetic exports when finished.

### SD-REL-05 · Advanced architecture review

A commerce company is preparing a staged payment rollout. Its eligible request SLO is 99.9% on a rolling window. The window contains 250,000 eligible attempts with 300 bad outcomes. Contractual monthly time availability still passes. It uses two availability zones, one identity dependency and an asynchronous standby. Owners need an explicit launch decision, failure isolation and write recovery evidence. Deliver budget and burn calculations, a staged rollout and recovery policy, and a decision record with approval scope and rollback triggers. Verify budget −50 and burn 1.2×, document how the monthly metric can also pass, and define gates for synthetic tests only. Use the model and test account figures, then discard temporary dashboards or scratch calculations.
