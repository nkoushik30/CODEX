# A complete high-level design walkthrough

Use a five-stage narrative for a team link-sharing service. First define capabilities: create a short link, redirect quickly, invalidate links and view basic counts. Ask whether identities are public, what deletion timing means and what happens at expiry. Estimate demand before choosing a store. At 1 million redirects/day and 10× peak, expect about 116 redirects/s. At 100,000 creates/day with 250 bytes per link held for 365 days and 3 copies, logical storage is about 27.375 GB before indexes and overhead.

Define `POST /links` with an optional client request key and validated target URL, `GET /r/{code}` with conditional response cacheability and `DELETE /links/{code}` restricted to its owner. An opaque code is the lookup key, with expiry, target and authorization metadata in the authority. A reverse mapping supports owner listing. A baseline process plus DB is easy to reason about. Hot reads can benefit from a cache, but deletions and revocation need a deliberate freshness contract. Analytics are asynchronous from redirect handling, and sampling may be suitable if the product does not promise exact counts.

Reliability decisions follow the promise. Decide how the read path works during write store failure, how cache misses are bounded and how to recover invalidations. Secure URL creation with allowed schemes, validated bounds and abuse handling. Avoid server-side fetching unless the feature explicitly needs it and has a dedicated policy. Observability should include latency and redirects failures, create failures, key collisions, invalidation lag and heavy traffic concentration. Show a decision record comparing simple database and cache against edge distribution. Add load and correctness experiments that might change that decision.

## Interview and revision

Follow the entire sequence from requirements to operations. Explain what is omitted and why your measurements would justify the next scale step.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [MADR decision record template](https://raw.githubusercontent.com/adr/madr/develop/template/adr-template.md)
- [HTTP Semantics specification source](https://raw.githubusercontent.com/httpwg/http-core/main/rfc9110.xml)
- [OpenTelemetry metric data model](https://raw.githubusercontent.com/open-telemetry/opentelemetry-specification/main/specification/metrics/data-model.md)
