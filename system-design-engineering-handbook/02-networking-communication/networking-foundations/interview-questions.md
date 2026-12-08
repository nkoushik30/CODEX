# Networking foundations interview bank

| # | Question | Short answer | Common error | Follow-up |
|---:|---|---|---|---|
| 1 | IPv4 width? | 32 bits. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 2 | IPv6 width? | 128 bits. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 3 | What does /24 mean? | 24 prefix bits and 8 host bits for IPv4. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 4 | How many addresses in /27? | 32 total bit patterns. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 5 | Private IPv4 ranges? | 10/8, 172.16/12, 192.168/16. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 6 | What forwards local frames? | A link-layer switch commonly. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 7 | What chooses inter-prefix next hop? | A router. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 8 | Define longest prefix match. | Choose most specific matching route. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 9 | What is default route? | Fallback when no more-specific applicable route matches. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 10 | What does a port identify? | Transport endpoint number in protocol context. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 11 | What is a socket? | OS communication endpoint. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 12 | What does NAT do? | Translates selected addresses/ports and tracks mapping as needed. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 13 | Does NAT authenticate? | No. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 14 | What does a firewall enforce? | Configured flow policy. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 15 | Do private IPs guarantee isolation? | No. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 16 | What is encapsulation? | Adding protocol metadata as data traverses layers. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 17 | IPv4 /27 total? | 32. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 18 | IPv6 /64 remaining bits? | 64. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 19 | What route wins /24 vs /16? | /24 if both match. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 20 | How can source reach off-subnet host? | Frame to selected gateway while IP destination stays remote absent translation. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 21 | What happens at a routed hop? | Link-layer frame changes, IP destination typically remains. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 22 | Why TCP and UDP port are distinct? | Transport protocols have separate endpoint spaces. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 23 | ARP and IPv6 neighbor discovery? | ARP for common IPv4 Ethernet. IPv6 uses Neighbor Discovery. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 24 | Map a network-layer failure? | Check prefix and route selection, next hop, interface and filtering. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 25 | Route exists but service fails? | Check firewall, MTU, socket listener and application behavior. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
