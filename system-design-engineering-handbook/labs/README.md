# Runnable design mechanisms

Run `./verify.sh` with a full JDK 21 and Bash. These fixtures execute local mechanisms with synthetic data. They do not require a broker, network cache, consensus cluster or cloud account.

| Fixture | Behaviors to inspect |
|---|---|
| Token bucket | Exact capacity, refill and rejection using supplied timestamps. Production needs monotonic time and a chosen atomicity scope. |
| TTL/LRU | Recency and expiry, with a simple linear scan at insertion for expired entries. This structure is single-threaded. |
| Inbox | One local mutation for repeated event identity. The set and total must share a real durable transaction in production. |
| Queue and quorum | Fluid backlog and majority arithmetic. Arithmetic does not implement a broker or consensus protocol. |
| Consistent hash ring | Stable membership reorder, remapping on add/remove and distinct replica choices. [Detailed discussion](../10-distributed-systems/consistent-hashing.md). |
