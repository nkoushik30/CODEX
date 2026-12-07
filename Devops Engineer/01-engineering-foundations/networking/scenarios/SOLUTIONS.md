# Scenario solutions

## 1. DNS answer differs inside and outside VPC

Compare resolver addresses, record types, TTLs and private/public hosted zone association from both clients. Confirm the private answer is intentional, then verify route and security policy from the corresponding subnet.

## 2. Health check times out but app works locally

Inspect the listening address (`ss -lntp`), host firewall and route; a loopback-only bind is not reachable remotely. Then evaluate network ACL/security group and load balancer path. Keep the app bound only to intended interfaces.

## 3. TLS error after certificate rotation

Capture the requested hostname, SNI-selected certificate, SANs, chain, validity dates and client clock. Check each proxy/edge termination point. Restore a valid certificate/chain; do not bypass certificate verification.

## 4. Intermittent connection reset

Correlate timestamps at client, proxy and application; inspect connection limits, idle/read timeouts, health events, retransmits and upstream resets. Use a narrowly scoped packet capture only if needed and authorized.

## 5. Two networks cannot be peered

Compare CIDR ranges and route tables. Overlapping ranges prevent unambiguous routing; renumbering, translation, or an application proxy may be needed. Evaluate downstream VPN/on-prem ranges before choosing a fix.
