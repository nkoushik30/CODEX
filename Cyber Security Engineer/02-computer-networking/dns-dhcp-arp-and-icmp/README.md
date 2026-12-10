# DNS, DHCP, ARP and ICMP

## How these protocols fit

DHCP usually supplies a host with an address, prefix, default route and resolver configuration through a lease exchange. DNS maps names to records through a resolver and authoritative hierarchy; caching lowers latency but creates freshness and poisoning considerations. ARP resolves an IPv4 address to a link-layer address on the local link; IPv6 uses Neighbor Discovery. ICMP reports network errors and supports diagnostics. None of these by themselves authenticate the human using a service.

```mermaid
sequenceDiagram
  participant H as Host
  participant R as Recursive resolver
  participant A as Authoritative DNS
  H->>R: Query name (after resolver configuration)
  R->>A: Resolve/cache miss
  A-->>R: Record and TTL
  R-->>H: Answer
```

The host may send an ARP request to learn the gateway’s local MAC before routing an IP packet. Routers decrement IP TTL/hop limit; ICMP can report unreachable destinations. Filtering all ICMP can break useful diagnostics and path MTU behavior, so policy should be deliberate.

## Threats and defenses

A rogue DHCP server can provide misleading network settings; rogue or poisoned name resolution can redirect clients; local ARP manipulation can misdirect traffic. Use managed switches, segmentation, DHCP snooping/appropriate protections, resolver monitoring, protected administrative access and TLS certificate validation. DNSSEC authenticates DNS data where correctly deployed, but does not encrypt queries or prove that a destination application is benign.

## Practice

Review `ipconfig /all` or `resolvectl status` on your own machine. Record the address source, gateway and resolver. Use `dig example.com` to observe a response and TTL. Do not change network settings on a managed device without approval.
