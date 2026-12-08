# DNS scenarios

Work with test names and documentation addresses only. Use [reference decisions](solutions/scenarios.md) after drafting your evidence plan.

## DNS-01 · Stale address after migration
A synthetic API name now has a new authoritative A record, but clients still reach the old address. Plan evidence that distinguishes resolver cache, local stub, connection reuse and authoritative state.

## DNS-02 · Missing IPv6 service
Some clients fail while IPv4 clients succeed. The name has an A record but no intended AAAA record. Diagnose record families and design a staged dual-stack check.

## DNS-03 · CNAME chain latency
A service name follows several aliases and users report slow cold starts. Trace recursive resolution and propose a measured review of alias depth, TTL and cache hit behavior.

## DNS-04 · Failover expectations
A team expects a record update to move all clients immediately to a standby. Define health detection, TTL, caches, connection draining and capacity assumptions in a failover design.

## DNS-05 · Negative cache incident
A record was queried before creation and clients continue to report name-not-found after it is added. Explain negative caching and create a safe verification plan using controlled resolvers.
