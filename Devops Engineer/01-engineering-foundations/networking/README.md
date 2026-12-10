# Networking fundamentals

**Priority:** P0 · **Prerequisites:** none · **Target:** explain and isolate failures along a request path.

## Layered model

TCP/IP is commonly described as link, internet, transport and application layers. The OSI model is a teaching model with seven layers; real protocols do not always map neatly one-to-one. Encapsulation adds headers as data moves down the stack. Troubleshoot from the specific evidence at each layer rather than assuming an application symptom is an application bug.

An IPv4 address identifies an interface in a network. CIDR `/n` fixes the first `n` bits as the network prefix; the remaining bits identify addresses in that block. A subnet mask partitions host and network bits. IPv6 uses 128-bit addresses. Routing chooses a next hop based on the most specific matching route. NAT translates addresses/ports; it does not replace firewall policy.

## TCP, UDP and DNS

TCP provides an ordered byte stream and connection setup/retransmission; the three-way handshake is SYN, SYN-ACK, ACK. UDP sends datagrams without TCP's connection/retransmission guarantees; applications may add their own reliability. A port identifies an application endpoint on a host.

DNS resolves names through recursive resolvers and authoritative records; caches honor TTLs. A stale cache, split-horizon zone, wrong search suffix, or incorrect record can make name resolution differ by environment.

## HTTP and TLS

HTTP defines request/response semantics. HTTPS is HTTP protected by TLS. TLS authenticates a peer using certificates and negotiates encryption; certificate validity depends on trust chain, hostname, validity period and client clock. A reverse proxy terminates or forwards traffic; a load balancer distributes it according to configured health and routing rules.

## Diagnostic sequence

```bash
ip addr
ip route
getent hosts example.com
dig example.com
curl -v --connect-timeout 5 https://example.com/
ss -lntup
traceroute example.com   # may be blocked or use another protocol
```

`ping` tests ICMP reachability, not whether a TCP application works. `traceroute` may be filtered. Use `tcpdump` only with authorization and minimize captured data; packet captures may contain sensitive content.

For a failed request, check: name resolution; selected IP; route; local listener; TCP connection; TLS handshake/hostname; HTTP status and headers; upstream dependency; and policy controls. Repeat from the client and server sides when possible.

## CIDR practice

For `10.20.0.0/24`, the prefix has 24 network bits and 8 host bits, so the block contains 256 addresses. AWS reserves addresses in each IPv4 subnet, so usable counts differ from the raw block size. For AWS VPC design, choose non-overlapping CIDRs with future growth and connectivity in mind; verify current service constraints before allocation.

## Practical tasks

1. Resolve a public hostname with `getent` and `dig`; compare answers and explain caching/record differences.
2. Start a local HTTP server bound to loopback, then to a LAN interface; test each from another host and explain bind/firewall effects.
3. Inspect one HTTPS request with `curl -v`; identify resolved address, TLS identity and HTTP response. Do not disable certificate validation to “fix” a trust failure.
4. Given `10.0.4.0/22`, calculate the address range and explain why overlapping network ranges complicate peering/VPN connectivity.

## Common failure cases

- DNS resolves to an unexpected address: verify resolver, search domain, record type, cache TTL and private/public zone.
- TCP timeout: check routes, security policy, ACLs, NAT and whether the server listens on the expected interface.
- Immediate refusal: often no listener or an explicit reject, but confirm firewall and proxy behavior.
- TLS name mismatch: compare requested host with certificate SANs and proxy/SNI routing.
- HTTP 502/503: inspect proxy upstream health, port, protocol, timeout and application logs.

## References

RFC 9293 (TCP): <https://www.rfc-editor.org/rfc/rfc9293> · RFC 9110 (HTTP semantics): <https://www.rfc-editor.org/rfc/rfc9110> · RFC 1034/1035 (DNS): <https://www.rfc-editor.org/rfc/rfc1034> · AWS VPC docs: <https://docs.aws.amazon.com/vpc/latest/userguide/what-is-amazon-vpc.html>

Examples are conceptual; verify provider-specific reserved addresses, limits and pricing before implementation.


## Scenario practice

Complete the five cases in [scenario practice](scenarios/README.md); compare your evidence and repair plan with the independent [solutions](scenarios/SOLUTIONS.md).


See [IP addressing, subnetting and routing](chapters/01-ip-addressing-and-routing.md) for CIDR calculations and packet next-hop behavior.


For name resolution and request-layer debugging, read [DNS, TCP, HTTP and TLS](chapters/02-dns-tcp-http-and-tls.md).


Use the [network diagnostic tools chapter](chapters/03-network-diagnostic-tools.md) for a question-driven command workflow.


Practice address allocation with the [CIDR challenge](practical-tasks/task-04-cidr-subnetting.md) and separate [solution notes](solutions/task-04-cidr-subnetting.md).


Distinguish packet filtering, address translation and proxying in [chapter 04](chapters/04-firewalls-nat-and-proxies.md).

## Complete networking reading index

1. [IP addressing, subnetting and routing](chapters/01-ip-addressing-and-routing.md)
2. [DNS, TCP, HTTP and TLS](chapters/02-dns-tcp-http-and-tls.md)
3. [Network diagnostic tools](chapters/03-network-diagnostic-tools.md)
4. [Firewalls, NAT and proxies](chapters/04-firewalls-nat-and-proxies.md)
5. [Computer network ports: ranges, common services and troubleshooting](chapters/05-computer-network-ports.md)
6. [Computer networking foundations: LAN, IPv6, ICMP, MTU and transport](chapters/06-computer-network-fundamentals.md)
7. [Docker, Kubernetes and AWS traffic paths](chapters/07-cloud-container-network-paths.md)

[Coverage review and remaining depth boundaries](NETWORKING-COVERAGE.md) · [Local ports/five-tuples lab](labs/lab-02/README.md) · [Separate lab answers](labs/lab-02/SOLUTION.md). Added2026-12-10; new lab unexecuted and live references blocked by proxy403.
