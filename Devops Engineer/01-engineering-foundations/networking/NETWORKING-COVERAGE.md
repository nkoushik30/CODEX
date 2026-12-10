# Networking coverage review — 2026-12-10

## Finding

The handbook already taught IP/CIDR/routing, DNS, TCP/HTTP/TLS, diagnostic tools, firewall state, NAT and proxy basics. It did **not** contain a dedicated computer-network port reference. Link-layer/IPv6/transport concepts and container/cluster traffic paths were scattered or introductory. The three chapters below fill the identified DevOps learning gaps; this is not a claim that every subject in computer networking or all handbook phases are complete.

## Coverage map

| Area | Previously present | Material now available | Depth / remaining boundary |
|---|---|---|---|
| OSI/TCP-IP, encapsulation | Brief layered overview | [Computer network foundations](chapters/06-computer-network-fundamentals.md) | Layer mapping and packet path; no physical cabling lab |
| Ethernet/MAC, switching, VLAN, ARP/ND | ARP/ND briefly mentioned | [LAN and neighbor foundations](chapters/06-computer-network-fundamentals.md#ethernet-switches-vlans-and-neighbors) | VLAN/trunk/STP concepts; no switch-vendor configuration course |
| IPv4/IPv6, CIDR/subnets, longest prefix | Dedicated chapter | [IP addressing and routing](chapters/01-ip-addressing-and-routing.md), new address-scope/IPv6 sections | Worked CIDR and operational IPv6; no exhaustive RFC implementation |
| DHCP/DHCPv6/SLAAC | No dedicated explanation | [Computer network foundations](chapters/06-computer-network-fundamentals.md) | Lease, relay and router-advertisement roles |
| DNS, TLS, HTTP versions/QUIC | Dedicated request-path chapter | [DNS/TCP/HTTP/TLS](chapters/02-dns-tcp-http-and-tls.md), new transport-aware port guide | Troubleshooting and protocol selection; not a full DNS-authoritative deployment lab |
| TCP/UDP, framing, flow/congestion, states | Handshake/stream/datagram basics | [Foundations](chapters/06-computer-network-fundamentals.md), [ports and states](chapters/05-computer-network-ports.md) | Reliability, framing, state interpretation; no congestion-control implementation |
| ICMP/ICMPv6, MTU/MSS, tunnels | Mentioned as failure causes | [Foundations](chapters/06-computer-network-fundamentals.md#icmp-mtu-and-large-transfer-failures) | Packet-too-big, fragmentation and large-transfer diagnosis |
| Computer network ports | Isolated examples only | [Port reference](chapters/05-computer-network-ports.md) | Ranges, TCP/UDP, system/product defaults, TLS modes and important exceptions |
| Ephemeral ports, bind scope, return flow | NAT/return path concepts | [Port reference](chapters/05-computer-network-ports.md), [local lab](labs/lab-02/README.md) | Five-tuples, namespace/IPv4/IPv6 scope, exhaustion and conflicts |
| Firewalls/NAT/proxies/load balancers | Dedicated foundations + AWS overview | [Existing chapter](chapters/04-firewalls-nat-and-proxies.md), [cloud paths](chapters/07-cloud-container-network-paths.md) | Least-privilege intent, SG state versus stateless ACL replies; no deployed firewall changes |
| Docker networking | Phase overview | [Docker path/mapping](chapters/07-cloud-container-network-paths.md#docker-listener-container-port-and-published-host-port) | Namespace, bridge/service DNS, EXPOSE versus publishing |
| Kubernetes networking | Phase overview | [Kubernetes path/port fields](chapters/07-cloud-container-network-paths.md#kubernetes-each-port-field-has-a-different-job) | Pod/Service/EndpointSlice, CNI, ingress, NetworkPolicy and implementation caveats |
| AWS VPC, egress/endpoints/hybrid | VPC overview | [VPC guide](../../03-aws-cloud-engineering/vpc-networking/README.md), [cloud paths](chapters/07-cloud-container-network-paths.md#aws-requests-replies-and-two-separate-connections) | Request/reply examples, ALB/app/database boundaries, endpoint and hybrid DNS basics |
| Diagnostics and incident reasoning | Dedicated tools/scenarios/lab | [Diagnostics](chapters/03-network-diagnostic-tools.md), [new port lab](labs/lab-02/README.md), [separate answers](labs/lab-02/SOLUTION.md) | Commands are learner examples; newly added lab unexecuted |
| Dynamic routing, VPN, service mesh/eBPF | Scattered overview | New foundations/cloud chapters name roles and constraints | Introductory: BGP policy/OSPF configuration, VPN deployment, CNI internals and mesh operation need further dedicated advanced study |

## Review method and limits

Read the foundation networking README and its four existing chapters, plus VPC, containerization and Kubernetes phase guides. Compared their actual explanations against the DevOps networking areas above, then authored three new chapters and a local lab with separate answers. No network scans, firewall changes, cloud provisioning, container runs, cluster changes or lab execution were performed.

On2026-12-10, attempts to fetch IANA, RFC6335, Docker publishing, Kubernetes ports and AWS NACL primary sources returned proxy tunnel403. [Actual request receipts](research/network-reference-checks.json) retain that evidence. Port defaults and implementation details must be checked against the reader’s deployed versions; they are not marked freshly externally verified. No existing runtime results are attributed to this update.

## Recommended study order

1. Foundations/layers and IP/CIDR routing.
2. DNS, TCP, HTTP and TLS.
3. Port reference and local five-tuple lab.
4. Diagnostic tools, firewall/NAT/proxy chapter.
5. Container, Kubernetes and AWS traffic-path chapter.
6. Existing scenarios, then the environment-specific advanced topics your role requires.

[Networking module](README.md) · [DevOps handbook](../../README.md)
