# Load Balancing

Load balancers distribute requests across healthy backends to improve utilization, latency, availability and rollout control. Layer 4 balances transport connections; Layer 7 can route on HTTP host/path/headers but adds parsing and policy complexity. This chapter covers round robin, least connections, weighted routing, consistent hashing, health checks, draining, session affinity, retries, overload and observability.

## Algorithms and health

Round robin suits similar stateless backends; weighted variants reflect capacity. Least connections can help variable request duration but may be misleading for multiplexed protocols. Consistent hashing preserves affinity but can create skew. Health checks need realistic but bounded signals: overly aggressive checks cause flapping, and checks should not all probe expensive dependencies. Remove unhealthy nodes from new traffic and define recovery ramp.

## Connection and request behavior

Connection draining lets in-flight work finish during scale-in/deploy. Session affinity reduces flexibility and should not substitute for shared session design. Retries can amplify overload and duplicate non-idempotent operations; apply one bounded retry budget and use idempotency. Set queue, connection and request timeouts. Preserve client identity only through trusted proxy headers and avoid trusting user-supplied forwarding headers.

## Operations

Measure per-backend requests, active connections, queue depth, errors, latency percentiles, health transitions and imbalance. Test zone failure, draining, slow backend, overload, stale health and retry storms. The local round-robin helper models deterministic selection from a supplied healthy set only; it is not a network proxy. References: [AWS ELB overview](https://docs.aws.amazon.com/elasticloadbalancing/latest/userguide/what-is-load-balancing.html), [Google SRE overload](https://sre.google/sre-book/handling-overload/).
