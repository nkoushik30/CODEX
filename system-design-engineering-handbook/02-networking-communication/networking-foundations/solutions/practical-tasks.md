# Networking foundations worked practice

Compare with [the tasks](../practical-tasks.md).

1. Prefix network is 198.51.100.0/24. Eight host bits yield 256 total bit patterns.
2. Five host bits give 32 total. Traditional network and broadcast exclusions leave 30 assignable addresses, subject to platform rules.
3. Both are private-use addresses inside 10/8 and 172.16/12.
4. Choose the /24 as the longest matching prefix.
5. Resolve a link-layer neighbor and send to it directly, using ARP for IPv4 Ethernet or IPv6 Neighbor Discovery where applicable.
6. Send a frame to the configured gateway's link address while the IP destination remains remote absent proxy or translation.
7. Address selects network endpoint, port selects transport endpoint. Protocol is also part of the transport tuple.
8. Apply an explicit policy at the known boundary and explain egress/default/state behavior that still needs config inspection.
9. It changes packet address/port information and may maintain translation state. Authentication validates a caller identity and authorization policy.
10. Describe application semantics, presentation/security, transport endpoint, IP routing, link framing and medium separately.
11. 64 host bits remain, so 2^64 mathematical addresses in the prefix.
12. State whether that component routes, translates, filters or terminates an application protocol, and inspect its specific path.
13. 500 packets/s at that boundary.
14. Switches commonly forward frames within a link domain; routers choose a network-layer next hop between prefixes.
15. Document an actual translator or proxy and address mapping. Reject cross-family traffic when no such route exists.
16. Verify interface state, neighbor resolution, ACL/security-group rules, MTU, transport listener and application response through controlled evidence.
