# Computer networking foundations: links, packets and transport

**Priority:** P0/P1 · **Outcome:** explain how bytes cross a local link and routed network, and recognize failures that opening a port cannot fix.

## Layers and encapsulation

| OSI layer | Job | Examples / diagnostic evidence |
|---|---|---|
| 7 Application | Application exchange | DNS records, HTTP status, SMTP response |
| 6 Presentation | Representation and transformations | Serialization/encryption concepts; TLS does not map exclusively to one practical OSI layer |
| 5 Session | Dialogue/session organization | Session concepts; implemented across application/protocol stacks |
| 4 Transport | Process-to-process transport | TCP sequence/ACK, UDP datagram, port |
| 3 Network | Addressing and routing | IPv4/IPv6, next hop, ICMP error |
| 2 Data link | Local-link delivery | Ethernet MAC, VLAN, ARP, switch forwarding |
| 1 Physical | Signal/link | Cable, radio, link carrier, transceiver errors |

The practical TCP/IP model combines these into application, transport, internet and link layers. An HTTP request becomes TCP stream bytes, IP packets and Ethernet frames. On each routed Ethernet hop, link-layer source/destination addresses are rewritten for the next link. End-to-end IP addresses generally remain until NAT/proxy boundaries; routers change hop-limit/TTL and related fields. Encryption can prevent payload inspection without hiding all metadata.

```text
Process -> transport socket -> IP route -> neighbor MAC -> link frame
                                                      |
                                      router receives and routes again
                                                      |
                                   server IP -> socket -> application
```

## Ethernet, switches, VLANs and neighbors

A switch learns source MAC addresses on ports and forwards frames based on its forwarding table. Unknown destinations and broadcasts may be flooded within the VLAN. A router forwards between IP networks using a route table. These are roles: multilayer switches and virtual cloud networks can implement both. A MAC address is local-link addressing, not a globally routed application identity.

A VLAN is a logical Layer-2 broadcast domain; an 802.1Q trunk carries tagged VLANs, while an access port normally presents one untagged VLAN. Inter-VLAN communication needs routing and policy. A VLAN is not the same object as an IP subnet, although deployments often map one subnet to a VLAN. Layer-2 loops can cause broadcast storms; spanning-tree protocols block redundant paths where applicable. Cloud virtual networking does not necessarily expose physical switch configuration to tenants.

For IPv4 on Ethernet, ARP resolves the **next-hop** IP to a MAC. For an off-subnet destination the host resolves the gateway’s MAC, not the remote server’s. IPv6 Neighbor Discovery uses ICMPv6 for neighbor/router discovery and duplicate-address detection. Blocking all ICMPv6 can break basic IPv6 operation. Stale/incomplete neighbors can fail before TCP or a firewall port is relevant.

## Address scope and delivery

- IPv4 private ranges: `10.0.0.0/8`, `172.16.0.0/12`, `192.168.0.0/16` (RFC 1918).
- IPv4 loopback: `127.0.0.0/8`, commonly `127.0.0.1`; link-local: `169.254.0.0/16`. Cloud metadata endpoints can use link-local addresses, but access rules are provider-specific.
- `100.64.0.0/10` is shared-address space for carrier-grade NAT, distinct from RFC 1918 private space.
- Documentation examples: `192.0.2.0/24`, `198.51.100.0/24`, `203.0.113.0/24`; use them for diagrams, not public live-service assumptions.
- IPv6: `::1` loopback, `::` unspecified, `fe80::/10` link-local, `fc00::/7` unique-local range, `2001:db8::/32` documentation. Link-local destinations can require an interface scope identifier.
- IPv4 supports broadcast; IPv6 has no broadcast and uses multicast where appropriate. Unicast addresses one endpoint; multicast a group; anycast can route one shared service address to one advertising destination according to routing policy, not necessarily the geographically nearest server.

CIDR count/range calculations and longest-prefix match are taught in [Chapter 01](01-ip-addressing-and-routing.md). “Private subnet” in AWS refers to routing/reachability design, not merely an RFC 1918 address. A public address alone does not make a listener reachable.

## DHCP, DNS and routing are different dependencies

DHCPv4 can provide a lease, prefix, gateway and resolver information using discover/offer/request/ack exchanges (UDP 67/68); relays cross subnet boundaries. IPv6 uses router advertisements/SLAAC and/or DHCPv6 (UDP server 547/client 546) according to design; default-router learning commonly uses router advertisements. A valid lease does not prove DNS, internet or application reachability.

DNS translates names to records; it does not install a route. A route selects the next hop; it does not authorize the packet. Static routes are configured explicitly. Dynamic routing protocols exchange reachability: OSPF is an interior link-state protocol; BGP exchanges policy-governed interdomain/private network routes over TCP 179. OSPF uses IP protocol 89, not TCP/UDP port 89. AWS/VPN routing behavior depends on which service and attachment support a protocol. Full BGP policy design, OSPF configuration and physical switching are advanced follow-on topics rather than fully implemented labs here.

## ICMP, MTU and large-transfer failures

ICMP carries errors/control messages as well as echo. ICMPv6 is also essential to IPv6 neighbor and path behavior. Packet-too-big/fragmentation-needed messages help Path MTU Discovery. A tunnel adds headers and can reduce effective payload size. IPv6 routers do not fragment forwarded packets; IPv4 fragmentation depends on packet flags and network behavior.

A small handshake may work while a larger response stalls when oversized packets are dropped and required ICMP feedback is filtered. TCP MSS limits TCP payload size; MTU limits an interface/network packet size. They are related but not interchangeable. Diagnose from path, tunnel overhead, captures and counters; do not globally disable ICMP or change MTU without understanding the effect. Some stacks also use packetization-layer discovery, so not every path relies on identical probing behavior.

## TCP and UDP beyond port numbers

TCP is an ordered **byte stream**, not a message-boundary protocol. One application write may be split across packets, and multiple writes may arrive together; the application needs framing. Sequence numbers, ACKs and retransmission recover loss. Receive-window flow control protects the receiver; congestion control adapts to the path. Excess retries/connections can amplify overload. FIN is orderly shutdown; RST aborts. Half-open connections, `CLOSE-WAIT` and `TIME-WAIT` are different states.

UDP preserves datagram boundaries but offers no built-in delivery/order guarantee or TCP-style connection handshake. A connected UDP socket can select a peer without creating TCP reliability. QUIC builds secure, multiplexed transport over UDP; therefore UDP is not synonymous with “unreliable application” and HTTPS does not always imply TCP. Both transports can suffer loss, congestion and MTU constraints.

Latency is time to respond, throughput is achieved transfer rate, bandwidth is path capacity, and jitter is variation in delay. Loss and RTT affect throughput even on a high-bandwidth link. For a rough intuition, sustaining 100 Mbit/s over 100 ms requires about 10 Mbit (1.25 MB) in flight, before protocol overhead and competing traffic. This bandwidth-delay product is a sizing insight, not a measured guarantee.

## Worked packet path

Client `192.0.2.10/24` requests HTTPS at `198.51.100.20:443`. It resolves the hostname, chooses a default gateway for the off-subnet address, obtains that gateway’s MAC and sends an Ethernet frame carrying an IP/TCP packet. Each router chooses another next hop; NAT may change the tuple. At the server the listener accepts transport setup, then TLS identity and HTTP handling occur. The reply needs a viable return path and appropriate policy at every boundary.

**Tricky case:** connecting to `127.0.0.1` inside a container refers to that container’s network namespace, not the host or another container. Identical loopback addresses in two namespaces do not identify the same listener.

## Retrieval exercises

1. Which address does a client ARP for when its server is off-subnet?
2. Why can DNS return an address when no route/listener exists?
3. Why can a small HTTP response work while a large download stalls?
4. Compare a VLAN, subnet, route, firewall rule and socket.
5. Why does TCP require application message framing?
6. Which IPv6 functions can fail when ICMPv6 is dropped?

Worked reasoning: the next-hop gateway needs local-link resolution; DNS only returns records; large-packet failures can involve MTU/feedback; each listed object operates at a distinct decision boundary; TCP delivers bytes without message markers; IPv6 neighbor/router discovery and path feedback use ICMPv6.

## References and limits

[RFC 1918](https://www.rfc-editor.org/rfc/rfc1918), [RFC 8200 IPv6](https://www.rfc-editor.org/rfc/rfc8200), [RFC 4861 Neighbor Discovery](https://www.rfc-editor.org/rfc/rfc4861), [RFC 9293 TCP](https://www.rfc-editor.org/rfc/rfc9293), [RFC 9000 QUIC](https://www.rfc-editor.org/rfc/rfc9000). These are reference links, not a claim of fresh live verification. See the [coverage review](../NETWORKING-COVERAGE.md) for advanced subjects outside the current depth.

[Networking index](../README.md) · [Ports](05-computer-network-ports.md)
