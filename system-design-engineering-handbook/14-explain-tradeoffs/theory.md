# Explain Trade-offs

A design answer is credible when it connects requirements to choices and exposes the costs. A diagram without assumptions or alternatives hides the decision. State what is optimized, what is sacrificed, which failure model applies and how the choice will be checked.

## Decision method

Frame each option against a small set of requirements: throughput, p50/p95/p99 latency, availability, durability, consistency, security, recovery, cost and team operation. Define workload and boundary first; “faster” is incomplete without payload, region, concurrency and error rate. Compare alternatives using the same model and mark estimates versus measured results.

Separate hard constraints from preferences. A weighted score can help reveal priorities, but weights are judgments; sensitivity analysis should show whether a different plausible weighting changes the ranking. Avoid false precision and avoid combining unrelated properties into a single score when a hard safety or correctness requirement applies.

## Explain the decision

Lead with the invariant and requirement, then describe chosen mechanism, alternatives considered, consequences, safeguards and evidence. State failure behavior and operational ownership. Record assumptions and revisit triggers in an ADR. Prefer reversible experiments for uncertain choices; retain rollback and migration plans for choices with high switching cost.

## Common comparisons

Strong versus eventual consistency affects coordination, freshness and failure handling. Synchronous versus asynchronous APIs trades immediate response for decoupling and pending-state complexity. Caching lowers repeated-read latency/load but adds staleness and invalidation. Monoliths simplify local transactions and deployment; services may enable independent ownership while increasing distributed failure and operational work. SQL and key-value stores should be compared against actual access patterns and invariants, not brand reputation.

## References

- [AWS Well-Architected Framework](https://docs.aws.amazon.com/wellarchitected/latest/framework/welcome.html)
- [Google SRE: service level objectives](https://sre.google/sre-book/service-level-objectives/)
- [Architecture Decision Records](https://adr.github.io/)
