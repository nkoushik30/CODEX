# DNS practice

Use the synthetic TTL model and do not query live domains. Compare with [solutions](solutions/practical-tasks.md).

1. Compute cache expiry for TTL 60 at time 100.
2. Check whether that answer is fresh at times 159 and 160.
3. Cap a 60-second TTL using a synthetic upstream deadline at time 140.
4. Distinguish A from AAAA.
5. Explain how CNAME differs from an address record.
6. Describe the resolver sequence from stub through recursive and authoritative servers.
7. Explain why changing an authoritative record doesn't immediately change every client.
8. Explain negative caching and one failure mode it can cause.
9. Design a DNS failover observation including TTL and client connections.
10. State the limits of DNS-based load balancing.
