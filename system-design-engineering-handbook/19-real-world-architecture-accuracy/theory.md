# Real-World Architecture Accuracy

A system design answer should distinguish documented service behavior, assumptions, estimates, experiments and production observations. Incorrect service semantics or unsupported capacity/pricing claims can make an otherwise coherent diagram unsafe or uneconomic.

## Evidence hierarchy

For cloud/API/consistency/quota claims, consult current primary vendor documentation and standards. Record document title, URL, version/access date and exact claim supported. For performance/capacity, show workload assumptions and calculations, then benchmark representative environment. Independent credible sources help resolve ambiguous claims. Do not treat reference architecture as proof of a workload SLO.

## Review protocol

Verify service/feature/region availability, API semantics, security boundaries, failure and recovery behavior, quotas, pricing, data residency and operational prerequisites. Check arithmetic units, peak/average, cache hit, replication, overhead and N-1. Ensure diagrams distinguish public/private, sync/async, source of truth and trust boundaries. Remove unsupported precision or mark it explicitly as an assumption requiring measurement.

## Lifecycle

Cloud behavior, models, prices and quotas change. Assign content owner and review date for volatile claims. In ADRs preserve source/evidence used at decision time. Validate implementation/configuration and recovery with controlled tests; disclose gaps rather than infer production behavior from local fixtures.

## References

- [AWS Well-Architected Framework](https://docs.aws.amazon.com/wellarchitected/latest/framework/welcome.html)
- [AWS Architecture Center](https://aws.amazon.com/architecture/)
- [Google Cloud Architecture Framework](https://cloud.google.com/architecture/framework)
- [NIST SP 800-160 Systems Security Engineering](https://csrc.nist.gov/pubs/sp/800/160/v1/r1/final)
