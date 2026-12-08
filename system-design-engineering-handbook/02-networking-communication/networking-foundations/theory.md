# Networking foundations for system design

This module lays out how a request moves from one endpoint to another through an addressed and routed network. It covers the original syllabus topics of OSI and TCP/IP layers, IPv4 and IPv6, private and public address ranges, CIDR, subnetting, route selection, ports and sockets, NAT, gateways, interfaces, firewalls and packet transmission. Follow it with transport protocols, DNS and HTTP in their separate modules. The [local network model](lab/network_model.py) uses Python's standard-library address parser and synthetic routes. It does not send packets.

## Follow one request across layers

Suppose an application opens HTTPS to a service name. The application encodes an HTTP request. TLS protects application data between security endpoints. TCP or another transport provides a delivery contract, ports identify transport endpoints, and IP forwards packets between addresses. Ethernet or another link carries a frame over one local link. A router takes an IP packet from a frame, selects a route and emits a new link-layer frame. Repeat across the path until the destination network delivers it to a socket. Encapsulation adds and removes protocol metadata at relevant peers. A link-layer switch forwards frames within its learning domain. It does not route between IP prefixes simply because the frame carries an address.

| OSI layer | Useful design question | Example |
|---|---|---|
| 7 Application | Which operation and response contract is used? | HTTP route and body. |
| 6 Presentation | How is data encoded or protected? | Serialization and encryption. |
| 5 Session | How are exchanges coordinated? | Session management in a chosen protocol implementation. |
| 4 Transport | Which endpoint and delivery behavior apply? | TCP port 443 or UDP with a selected application protocol. |
| 3 Network | Which addressed network and next hop are used? | IPv4/IPv6 destination and IP route. |
| 2 Link | Which local next-hop frame destination applies? | Ethernet frame and switch forwarding. |
| 1 Physical | Which medium transmits bits? | Copper, fiber or radio. |

The Internet stack is often presented with fewer grouped layers. Maps are useful explanatory tools, not perfect one-to-one wire diagrams. Encapsulation, MTU and middleboxes depend on the actual technologies and path. Start troubleshooting from the observed boundary rather than assuming all seven layers correspond to a distinct deployed device.

## Address families and subnets

IPv4 uses 32-bit addresses. IPv6 uses 128 bits. CIDR suffixes name the number of prefix bits shared by the network. For example, `10.24.8.0/24` has 24 network bits and 8 remaining host bits, hence 256 total bit patterns. Traditional IPv4 broadcast-subnet accounting often removes network and broadcast addresses, leaving 254 host assignments for an ordinary /24. Special ranges and platform semantics matter. Avoid applying a blanket host subtraction rule to all prefix lengths or cloud network offerings.

An IPv6 `/64` contains `2^(128−64)` addresses in the mathematical prefix. IPv6 uses neighbor discovery rather than IPv4 broadcast, and real allocation and interface ID rules follow the chosen environment. IPv4 private space and IPv6 unique-local space are distinct concepts from global reachability. The standard private IPv4 ranges are 10.0.0.0/8, 172.16.0.0/12 and 192.168.0.0/16. Address assignment alone does not create a secure boundary. Routing, filtering, identity and workload policy determine reachability. A documentation IP is used in examples and should not be treated as a production endpoint.

For a subnet mask, a device determines whether a destination is on-link. For a direct neighbor it uses link resolution, such as ARP for IPv4 Ethernet or Neighbor Discovery for IPv6. For an off-link destination it sends the frame to its selected gateway, retaining the original IP destination unless a translation or proxy changes the path. NAT rewrites selected packet address or port fields and keeps translation state as needed. NAT is not itself authentication or a firewall. Gateways can route, translate, filter or terminate other protocols. Identify which behavior a design expects instead of treating the word gateway as a single standard device.

## Select a route and filter a flow

A forwarding table can contain overlapping prefixes. Longest-prefix matching picks the most specific matching network after routing policy has produced applicable entries. In the example, a destination in 10.24.8.0/24 uses that route over 10.24.0.0/16 or 0.0.0.0/0. An address without a more specific route falls back to the default route if one exists. Route metrics and policy can distinguish routes with equal prefixes. The lab intentionally demonstrates only prefix choice, not a router's entire control or data plane.

A port identifies a transport endpoint, not the remote application process across all machines. TCP and UDP have separate port spaces, and an IP address plus protocol and port usually contributes to an endpoint tuple. A socket API creates local communication endpoints. The operating system and transport implementation handle details such as connection state, queues and retransmissions. Security groups, host firewalls and network firewalls can filter traffic at different boundaries. Statefulness, policy ordering, egress behavior and default rules vary. The lab only checks an explicitly listed allowed set and does not infer real firewall semantics.

A packet may be dropped because there is no route, an interface is down, a firewall disallows a flow, NAT state is missing, MTU handling fails or a receiver rejects it. A successful route lookup by itself proves none of the downstream behavior. Add request IDs and time boundaries to application observations, and correlate them with permitted packet, route and flow evidence. Capture only the minimum necessary traffic and protect payload contents.

## Runnable packet-path exercise

From `lab`, run `python network_model.py` and `python -m unittest discover -s tests -v`. The fixture checks IPv4 private-range classification, IPv6 prefix matching, longest-prefix selection, one explicit port filter, on-link membership and a requirement for a defined v4-to-v6 translation path. Synthetic route 10.24.8.0/24 chooses eth1 for the same-subnet example. Seven tests pass. These tests verify our model code only. They do not capture real route tables, prove socket reachability or validate firewall configuration. Use operating-system route and interface inspection and controlled connectivity tests for a real network, with appropriate access.

## Sources

The chapter records primary standards and platform references for later study. [IPv4 special purpose addresses registry](https://www.iana.org/assignments/iana-ipv4-special-registry/iana-ipv4-special-registry.xhtml) · [IPv6 addressing architecture RFC 4291](https://www.rfc-editor.org/rfc/rfc4291) · [CIDR RFC 4632](https://www.rfc-editor.org/rfc/rfc4632) · [IPv4 routing RFC 1812](https://www.rfc-editor.org/rfc/rfc1812) · [Ethernet RFC 894](https://www.rfc-editor.org/rfc/rfc894)
