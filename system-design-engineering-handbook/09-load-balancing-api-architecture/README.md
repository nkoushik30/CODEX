# Load balancing, API evolution and rate limiting

An L4 load balancer distributes transport flows. An L7 proxy can route by host, path or protocol semantics. Round robin equalizes assignments under homogeneous workloads, while least connections can respond to unequal durations. A single connection can multiplex many requests, making connection count a poor approximation of in-flight work. Health checks need to distinguish process liveness and request readiness. An overly aggressive probe can eject healthy targets while the remaining capacity is already limited.

Design resource paths and request/response contracts with error semantics, pagination and predictable compatibility. Offset pagination drifts under concurrent insertions. Cursor pagination should use a stable ordering with a unique tie breaker. Protect sensitive user-specific responses from shared edge caching, and distinguish origin cache time from a client's validation policy. Token buckets allow bursts of capacity B and refill at r tokens/s. A client without tokens gets a bounded rejection such as HTTP 429, with retry guidance appropriate to the limit. Distributed limiters must choose how they coordinate clocks, counters and fail behavior.

## Interview and revision

Explain why counting requests in a fixed minute can admit two windows' worth near a boundary and why exact fairness across gateways may add storage latency.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [HTTP Semantics specification source](https://raw.githubusercontent.com/httpwg/http-core/main/rfc9110.xml)
- [OpenTelemetry metric data model](https://raw.githubusercontent.com/open-telemetry/opentelemetry-specification/main/specification/metrics/data-model.md)
