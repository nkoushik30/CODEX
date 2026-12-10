# Injection flaws and parameterized data access

An injection weakness occurs when a program gives untrusted input a role in the syntax of a command, query, template or interpreter. The core error is mixing data and instructions. SQL injection is a database example; command and template injection involve different parsers and require their own safe APIs. Filtering a few suspicious characters is fragile because syntax and encoding vary.

```mermaid
flowchart LR
  U[Untrusted input] --> A[Application] --> Q[Query construction] --> DB[(Database)]
  DB --> R[Result] --> A --> U
  P[Parameter binding] -. separates values from query syntax .-> Q
```

A secure design uses parameterized queries, server-side authorization, constrained database privileges, explicit output fields, safe error handling and useful audit records. Parameterization prevents data from changing SQL grammar; it does not stop an authorized user from requesting another person’s records if object authorization is absent. A WAF can provide temporary defense-in-depth but cannot fix unsafe query construction.

See [secure query examples](../secure-query-examples.md) for Java JDBC, Python DB-API and JavaScript parameter binding.

## Incident handling

If a database issue is suspected, preserve application/database audit logs, identify affected query paths and data, validate scope, contain through approved change control, rotate secrets if exposed, and review exfiltration signals. Do not infer data theft solely from an error log.

## Practice

Inspect a fictional concatenated query, identify data/control mixing, rewrite with the actual driver’s parameter API, then write a separate authorization check and least-privilege database role.
