# Worked reliability practice

Attempt the [tasks](../practical-tasks.md) first.

1. E.g. count each eligible payment-confirmation attempt once at customer-facing ingress. A good attempt receives a correct and durable confirmation within two seconds. Exclude documented load-test traffic. Measure client-side timeouts separately to capture failures before ingress and define retry identity.
2. Good requests 39,948 / 40,000 = 99.87%. Allow 40 bad requests, remaining −12, and burn `52 / 40 = 1.3×`.
3. With zero eligible, availability and compliance are undefined. With 200 and one failure, availability is 99.5%, there is zero whole-request allowance and burn equals 5.
4. Twenty-eight days is 40,320 minutes. Multiplying by 0.001 and 0.0001 gives 40.32 and 4.032 minutes.
5. Clipped union [20,30) plus [59,80) is 10 + 21 = 31 ticks. Availability is 29/60, about 48.33%.
6. Time availability = 59/60 ≈ 98.33%. Request availability = 1,200/2,000 = 60%. The failed minute carried 40% of attempts.
7. Conditional any replica available is `1−0.01³ = 0.999999`. Multiply by 0.97 for 0.96999903 or 96.999903%. The shared path bounds the result.
8. One rollout with an invalid shared configuration can break every replica. Compare version and placement status at failure time, capture overlapping failures and estimate failure behavior conditional on the rollout and dependency state. Use joint observations if independence lacks support.
9. Before, use `720/722 ≈ 99.7230%`. After, `720/720.5 ≈ 99.9306%`. The calculation assumes stable alternating uptime and repair cycles.
10. Elapsed recovery is 27−15 = 12, so RTO fails. State gap is 15−13 = 2, so RPO passes. Detection after four ticks describes a different interval.
11. Verify surviving capacity, synthetic routing and health checks, write-authority fencing, restore rehearsals and rollback control. Isolate a test tenant and measure client success and latency, failover interval, durable state and lag. Stop when predefined customer or data tolerances are approached and confirm stable restoration.
12. Example internal objective 99.9% good checkout attempts over rolling 30 days. Contract measures customer-visible unavailability in calendar months under defined windows and credit rules. A burst of failed requests during high volume can exhaust the internal budget while total contractual downtime stays within allowance.
13. A single bad against a 100% objective makes compliance false with undefined relative burn. Zero eligible returns no measured SLI. A disjoint outage outside the window contributes zero downtime. Use exact `Fraction` to assert ratios.
14. At the modeled 98% shared path, app replicas have diminishing gains. Reducing shared path loss most directly raises the modeled availability ceiling. Validate with observed failure ownership. Independently improve restore evidence when the data-loss objective is missed.
