# Network diagnostic tools and method

**Priority:** P0 · **Prerequisites:** IP routing, DNS, TCP and HTTP. **Goal:** choose low-risk commands that answer a specific network question and interpret their limits.

## Work from evidence to hypothesis

A failed connection can involve name resolution, address selection, route, neighbor discovery, transport handshake, TLS, proxy and application. Start with the exact source, destination, protocol, port and time. Check one layer at a time and compare client-side and server-side observations. A successful `ping` does not prove TCP/HTTPS works; ICMP may be blocked or allowed independently.

## Host and socket commands

- `ip addr` or `ip -br addr` shows interfaces and assigned addresses.
- `ip route` shows routes; `ip route get DEST` asks the local kernel for the selected path/source.
- `ip neigh` shows ARP/neighbor cache states.
- `ss -lntup` lists listening TCP/UDP sockets (some process details require privileges); `ss -ntp` shows established sockets.

These are snapshots. A socket may open/close between observation and request. Process names/ports may be hidden by permissions or namespaces.

## DNS and application checks

`getent hosts NAME` uses the system name-service configuration. `dig A NAME` queries DNS record details and TTL; `dig +trace` traces delegation but may be blocked. `curl -v --connect-timeout 5 --max-time 15 URL` reveals connection, TLS and HTTP stages with bounded waits. Verbose output may include sensitive headers/cookies; redact before sharing. `nc -vz HOST PORT` can test a TCP handshake if netcat is installed, but does not validate protocol/TLS/application behavior.

`traceroute`/`tracepath` can reveal some hops/MTU behavior; routers often filter probes, so missing hops do not prove a route is broken. `mtr` combines repeated probes and may be useful if installed, but probe loss can differ from application packet loss.

## Packet capture

`tcpdump` captures packets matching a filter. Use only with authorization, narrow interface/host/port filters and short capture duration. Packet payloads can contain credentials or personal data; headers alone may still reveal sensitive metadata. Store captures securely, redact before sharing and delete under retention policy. A capture shows observed traffic at one point; it cannot reveal every downstream firewall decision.

Representative command (illustrative; requires suitable privileges and installed tcpdump):

```bash
sudo tcpdump -ni eth0 'host 203.0.113.20 and tcp port 443' -c 50
```

`-n` avoids reverse lookups; `-i` selects interface; a capture count bounds packet number; the filter limits host/port. Confirm the correct interface and target before capture. Do not use broad `-A`/payload output on sensitive production traffic.

## Common diagnostic patterns

- DNS returns wrong address: compare `getent`, `dig`, resolver configuration, record type and TTL.
- `ip route get` selects unexpected interface: inspect prefix specificity, route metrics and policy routing.
- TCP timeout: inspect route, ACL/firewall/security group, NAT, listener and server load.
- Immediate refusal: check target listener and explicit reject behavior.
- TLS validation error: inspect hostname/SNI, certificate chain, expiry, trust store and clock.
- HTTP 502/504: inspect proxy upstream, health, protocol, timeout and app logs.

## Practical tasks

1. Diagnose a local service bound to loopback versus all interfaces using `ss` and curl from two hosts.
2. Compare `getent` and `dig` for a public and private hostname and explain resolver differences.
3. Capture a short loopback test exchange in a disposable environment and identify SYN/SYN-ACK/ACK; do not capture unrelated traffic.

## Security and operational limits

Prefer read-only diagnostics first. Commands with `sudo`, firewall changes, route changes or packet capture need authorization. Do not flush neighbor tables, restart networking or change routes to “see if it helps” on a production host. Minimize output and redact identifiers. Tool output can be namespace-specific, so inspect the same network namespace as the failing process/container.

## References

[`ip(8)`](https://man7.org/linux/man-pages/man8/ip.8.html), [`ss(8)`](https://man7.org/linux/man-pages/man8/ss.8.html), [dig manual](https://bind9.readthedocs.io/en/latest/manpages.html), [curl manual](https://curl.se/docs/manpage.html), [`tcpdump(8)`](https://man7.org/linux/man-pages/man8/tcpdump.8.html). Network access returned HTTP tunnel 403; local tool versions and flags were not verified in this pass.
