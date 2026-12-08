# IP addressing, subnetting and routing

**Priority:** P0 · **Prerequisites:** binary place value and host/network interfaces. **Goal:** calculate address ranges and explain how a packet chooses its next hop.

## Interfaces and addresses

An IP address is assigned to a network interface, not an abstract whole machine. IPv4 uses 32 bits; IPv6 uses 128 bits. A prefix length such as `/24` identifies how many leading bits describe the network. CIDR (Classless Inter-Domain Routing) allows variable-size prefixes. A network may have multiple addresses, interfaces or routes; loopback addresses refer to the local host.

For `192.0.2.64/26`, the prefix has 26 network bits and 6 host bits, so the block contains `2^6 = 64` addresses, from `.64` through `.127`. Traditional IPv4 subnetting reserves network/broadcast addresses, but specific platforms (including AWS subnets) reserve additional addresses. Always distinguish raw block size from usable host count. IPv6 has different allocation and no broadcast address; Neighbor Discovery replaces ARP functions.

To derive a network, compare address bits with the prefix mask. A `/24` mask is `255.255.255.0`; a `/26` mask is `255.255.255.192`. The subnet boundaries in the last octet occur every 64 addresses: 0, 64, 128, 192. For a given CIDR, calculate network start, last address, and usable range according to the relevant platform's rules.

## Routing and next hops

A routing table maps destination prefixes to next-hop targets. When sending a packet, the host selects the most specific matching prefix (longest-prefix match); if no more specific route exists, a default route may apply. A connected subnet route sends traffic to a local link, where link-layer resolution obtains a destination MAC address (ARP for IPv4, Neighbor Discovery for IPv6). Routers decrement/update hop-related fields and select another route.

```mermaid
flowchart LR
  A[Application socket] --> B[Host route lookup]
  B --> C{Destination local subnet?}
  C -- yes --> D[ARP or IPv6 Neighbor Discovery]
  C -- no --> E[Gateway next hop]
  D --> F[Link frame]
  E --> F
  F --> G[Next router or destination host]
```

A route does not guarantee delivery. Firewalls, return path, NAT, MTU, neighbor resolution and remote service state also matter. Asymmetric routes can make stateful firewalls drop replies.

## Private/public addressing and NAT

Private IPv4 ranges are defined for internal use and are not globally routed on the public internet. Public addresses are globally unique/routable by allocation policy, but a host still needs a route and permissive security policy. NAT translates address/port tuples between network domains. NAT is not an authorization policy and does not make a private workload reachable for unsolicited inbound flows. IPv6 commonly uses globally scoped addresses with firewall controls rather than IPv4-style NAT; design depends on provider/network policy.

Choose non-overlapping CIDRs when networks may be connected through peering, VPN or transit routing. Overlap creates ambiguous destinations and can block direct routing; renumbering or translation/proxy patterns may be required.

## Diagnostic commands

```bash
ip -br addr
ip route
ip route get 203.0.113.10
ip neigh
ss -ntup
```

`ip addr` shows interface addresses; `ip route` prints kernel routes; `ip route get` asks the local kernel which path/source/interface it would select; `ip neigh` shows neighbor-cache state; `ss` inspects sockets. Output is host-specific. A route lookup is not proof that remote policy permits traffic.

## AWS connection

Within a VPC, subnet route tables select local, internet gateway, NAT gateway, VPC endpoint or other targets. Each subnet is associated with a route table; more specific routes can override broad routes. VPC CIDR planning must consider peered VPCs, on-prem networks, container ranges and future growth. AWS reserves addresses within each IPv4 subnet, so AWS usable-host counts differ from raw CIDR size. Check current AWS documentation before sizing or connecting networks. Security groups and network ACLs filter traffic but do not create routes.

## Practical tasks

1. Calculate address count, network range and prefix mask for `/24`, `/26` and `/28`; explain usable-address caveats.
2. On a local Linux machine, compare `ip route get` for a local and remote destination. Explain chosen interface/source and what remains unknown.
3. Design non-overlapping private ranges for three environments and a future office VPN; document growth and routing trade-offs.

## Troubleshooting cases

- **Wrong interface/source selected:** inspect `ip addr`, route metrics and policy-routing rules.
- **Neighbor entry incomplete:** check link/VLAN, target presence, address duplication and ARP/ND filtering.
- **Outbound works, reply fails:** inspect return routes, stateful controls and NAT mapping.
- **Network connection reaches wrong peer:** inspect overlapping CIDRs and longest-prefix selection.
- **Large transfers stall:** investigate MTU/path-MTU, fragmentation policy and tunnel overhead; do not arbitrarily lower MTU without measurement.

## Assessment

1. How many IPv4 addresses are in a `/26` block?
2. What does longest-prefix match mean?
3. Why does a route not guarantee application connectivity?
4. How does IPv6 neighbor discovery differ from IPv4 ARP?
5. Why can overlapping CIDRs break peering?
6. What does `ip route get` prove?
7. Is NAT a firewall?
8. Why are AWS usable IPv4 addresses fewer than the block size?
9. What causes asymmetric routing problems?
10. Why can MTU mismatch appear only for large transfers?

## References and research status

[RFC 4632 CIDR](https://www.rfc-editor.org/rfc/rfc4632), [RFC 791 IPv4](https://www.rfc-editor.org/rfc/rfc791), [RFC 8200 IPv6](https://www.rfc-editor.org/rfc/rfc8200), [`ip-route(8)`](https://man7.org/linux/man-pages/man8/ip-route.8.html), and [AWS VPC CIDR documentation](https://docs.aws.amazon.com/vpc/latest/userguide/vpc-cidr-blocks.html). External pages could not be fetched due to HTTP tunnel 403; AWS reserved ranges and version-specific commands are unverified.
