# Reference reliability decisions

Use these after working the [scenarios](../scenarios.md).

1. Add a client journey signal covering DNS, TLS, connection and valid checkout deadline. Keep the ingress metric for debugging. Validate using synthetic external measurements and reconcile the denominator with client instrumentation before attaching a contractual interpretation.
2. Place resources and capacity in independent zones, validate the datastore, routing, credential path and rollout as distinct dependencies, and stage changes. Test single-domain loss and dependency faults separately under synthetic load. A PodDisruptionBudget complements placement for qualifying voluntary events.
3. Recovery elapsed time of at most ten minutes passes the defined RTO. A restore point 20 minutes old fails the RPO by 15 minutes. Inspect acknowledged write evidence, backup/log configuration and replay feasibility, and measure both results after rehearsal.
4. Choose the SLA window and the impact definition, clip intervals, merge their union and compare matching eligibility, region and exclusions. Preserve raw alert data for incident analysis and report contractual duration under its own rules. Request-weighted impact can be reported separately.
5. Follow the internal budget policy with the accountable owner. Pause or narrow an increased-risk rollout if the policy requires it, prioritize reliability fixes, and record any approved exception and rollback trigger. Explain the distinct observation window and outcomes for both dashboards.

## Acceptance evidence

- **SD-REL-01** computes 950/950 for the origin and 950/1,000 for complete observed client attempts. Use boundary-scoped attempt IDs and report missing telemetry explicitly so clients that cannot reach the collector are visible through independent probes. Compare the two signals in a synthetic DNS failure.
- **SD-REL-02** needs at least two surviving 80 requests/s replicas to meet 120 under the given modeled per-node rate. Two in each of two zones would leave 160 after one zone loss, if routing, datastore capacity and latency still work. Record the 40 requests/s nominal margin, then verify the user outcomes and headroom under synthetic peak load.
- **SD-REL-03** uses `recovery(incident=120, usable=129, restored_state=100, rto=10, rpo=5)`. Elapsed 9 passes, gap 20 fails. Audit acknowledged writes and log continuity before replay. Ready reads at 128 are an intermediate milestone.
- **SD-REL-04** clips the third interval at 60 and merges the first two, giving [4,20) and [58,60). Eighteen ticks down produce 42/60 observed time availability. Preserve raw alerts separately and add customer weighting only if the contracted population and counts are available.
- **SD-REL-05** subtracts 300 bad from a whole allowance of 250 and records burn 300/250 or 1.2×. Document the two measurement scopes. Defer increased exposure under a policy that pauses launches at exhausted budget, or secure a named bounded exception with a rollback condition. Rehearse the dependency failure and quantify acknowledged-state exposure before drawing a recovery conclusion.
