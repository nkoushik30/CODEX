# Firewalls, NAT and proxies

**Priority:** P0 · **Prerequisites:** IP routing, TCP/UDP, DNS and HTTP. **Goal:** distinguish routing, filtering, translation and application proxying when designing or troubleshooting traffic paths.

## Packet filtering

A firewall applies policy to traffic based on attributes such as source/destination address, protocol, port, connection state or application content. Stateless filters evaluate each packet independently; stateful filters track connection state and allow related return traffic according to policy. Host firewalls, cloud security groups, subnet ACLs, network appliances and application firewalls act at different points and have different semantics.

Default-deny with narrow explicit allows is safer than broad access. Review ingress and egress, source identity, rule ownership and expiry. A rule allowing TCP/443 does not prove TLS/application health; a stateful security group differs from a stateless network ACL that must permit return packets explicitly. Firewalls can reject or silently drop, producing different client symptoms.

## NAT

Network Address Translation rewrites address and sometimes port fields and tracks mappings so replies can return to the originating flow. Source NAT is often used for outbound private IPv4 traffic; destination NAT can forward inbound connections. NAT does not authenticate users or replace firewall policy. Port exhaustion, idle mapping expiry, asymmetric return path and protocol-specific behavior can cause failures.

In AWS, a NAT Gateway enables initiated outbound connectivity from private IPv4 subnets when routes point to it; it is billable and is not an inbound public endpoint. IPv6 egress designs use different mechanisms. Check region/service pricing and current architecture guidance before deployment.

## Forward and reverse proxies

A forward proxy serves clients making outbound requests; it can apply egress policy, caching or identity controls. A reverse proxy sits in front of servers, forwarding client requests, often terminating TLS, balancing load, applying routing and buffering. A load balancer is a traffic distribution function that may be implemented as a reverse proxy or at another layer.

Reverse proxies can rewrite paths/headers and create a trust boundary. Forwarded client IP headers are only trustworthy if the edge proxy strips client-supplied values and inserts verified values. Configure timeouts consistently across client, proxy and upstream. Mismatched idle/read timeouts cause resets or 502/504 errors. Health checks should be scoped and should not overload a failing application.

```mermaid
flowchart LR
  C[Client] --> F[Firewall policy]
  F --> R[Reverse proxy / load balancer]
  R --> A[Application]
  A --> D[Dependency]
  A -. response .-> R
  R -. response .-> C
```

The firewall filters paths; the reverse proxy terminates/forwards application protocol; the application still enforces authentication/authorization.

## Troubleshooting order

1. Draw the exact forward and return paths; identify every filter, translation and proxy.
2. Verify route selection and source address at each hop.
3. Check firewall counters/logs and narrowly scoped rule matches.
4. Inspect NAT mappings/port usage and idle timeout where available.
5. Check proxy listener, TLS certificate, upstream target health and headers.
6. Correlate client/proxy/application timestamps and request IDs.
7. Test with a bounded request; do not open broad rules as a diagnostic shortcut.

## Practical tasks

1. Diagram a private subnet's outbound request through a NAT device and explain state/return path.
2. Configure a local reverse proxy for a test service; prove untrusted clients cannot spoof forwarded identity headers.
3. Diagnose a simulated timeout by distinguishing route failure, firewall drop, proxy upstream timeout and application refusal.

## Common mistakes

- Treating NAT as a security boundary or user authentication.
- Opening 0.0.0.0/0 to test a service without approval/expiry.
- Forgetting return traffic in stateless ACLs.
- Trusting client-supplied `X-Forwarded-For` values.
- Using inconsistent proxy timeouts and retry behavior.
- Assuming a healthy load-balancer target means user requests work.
- Ignoring NAT cost, ports and connection lifecycle.

## Assessment

1. How does stateful filtering differ from stateless filtering?
2. Why is NAT not a firewall?
3. What are forward and reverse proxies used for?
4. When is a forwarded client-IP header trustworthy?
5. Why can an ACL block a reply even when the outbound request is allowed?
6. What causes NAT port exhaustion?
7. How do proxy timeout mismatches appear?
8. What does a health check actually prove?
9. Why should temporary firewall rules have owner/expiry?
10. Which AWS costs may a NAT Gateway introduce?

## References and research status

[AWS security groups](https://docs.aws.amazon.com/vpc/latest/userguide/vpc-security-groups.html), [network ACLs](https://docs.aws.amazon.com/vpc/latest/userguide/vpc-network-acls.html), [NAT gateways](https://docs.aws.amazon.com/vpc/latest/userguide/vpc-nat-gateway.html), and [MDN proxy overview](https://developer.mozilla.org/en-US/docs/Web/HTTP/Proxy_servers_and_tunneling). External sources were not fetchable due to HTTP tunnel 403; AWS pricing/behavior not independently checked.
