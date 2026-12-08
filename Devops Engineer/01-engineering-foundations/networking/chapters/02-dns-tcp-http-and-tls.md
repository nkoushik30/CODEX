# DNS, TCP, HTTP and TLS request troubleshooting

**Priority:** P0 · **Prerequisites:** IP addressing and routing. **Goal:** follow a request from a name lookup through transport and encryption to an application response.

## DNS resolution

The Domain Name System maps names to typed records. A stub resolver on a host asks a recursive resolver; the recursive resolver may use cached data or query authoritative servers. A cache honors TTLs, so record changes may appear at different times. Common records include A/AAAA for addresses, CNAME aliases, MX mail routing, TXT text and NS delegation. A private/split-horizon zone may intentionally return different answers inside a network than on the public internet.

DNS success proves only that a resolver returned data. It does not prove the selected address is reachable or hosts the expected application. Check resolver, query type, search suffix, TTL, local cache and whether the record points to a load balancer/CDN. DNSSEC validation concerns record authenticity/integrity, not application authorization.

```bash
getent hosts example.com
dig A example.com
dig AAAA example.com
nslookup example.com
```

`getent` follows the host's configured name-service path; `dig` queries DNS directly through its resolver configuration. Results can differ. Command availability/flags vary.

## TCP connection lifecycle

TCP establishes a reliable ordered byte stream. A typical handshake is SYN, SYN-ACK, ACK. The client and server track sequence/acknowledgment numbers, retransmit lost segments and use congestion/flow control. A socket endpoint is identified by transport protocol and local/remote addresses/ports. A successful handshake says a TCP peer accepted the connection; it does not prove the application will return a valid response.

A timeout means no completion was observed before the deadline; causes include dropped packets, route/policy problems, overloaded server or an unresponsive peer. Connection refused often means a host/network explicitly rejected or no listener accepted, but proxies and firewalls can shape responses. Reset means a connection was abruptly closed. Interpret symptoms with both client and server-side evidence.

## HTTP and reverse proxies

HTTP defines request methods, status codes, headers and representation semantics. HTTP/1.1 commonly uses persistent connections; HTTP/2 multiplexes streams; HTTP/3 uses QUIC over UDP. Proxies/load balancers may terminate and re-originate connections, change headers and enforce routing/timeout policy. A 502 usually indicates a gateway/upstream failure; 503 indicates service unavailable; 504 indicates gateway timeout, but exact behavior is product-specific.

Forwarded headers such as `Forwarded` or `X-Forwarded-For` are trustworthy only when inserted/sanitized by a trusted proxy. A direct client can spoof them. Applications should use an allowlist of trusted proxy hops and avoid exposing internal headers.

## TLS and HTTPS

TLS protects data in transit and authenticates a server through certificate validation. Clients verify the certificate chain, hostname/SAN, validity period and trust root; system clock errors can break validation. SNI lets a client indicate the requested hostname during TLS negotiation. TLS termination may occur at CDN, load balancer, reverse proxy or application, creating multiple independent trust/configuration boundaries.

Do not disable certificate verification as a production fix. Diagnose the exact certificate presented at the failing hop, chain/intermediate configuration, hostname, expiry, client clock and trust store. A valid TLS connection does not mean the application user is authorized.

## End-to-end flow

```mermaid
sequenceDiagram
  participant C as Client
  participant D as DNS resolver
  participant L as Load balancer/proxy
  participant A as Application
  C->>D: Resolve service.example
  D-->>C: Address and TTL
  C->>L: TCP or QUIC connection
  C->>L: TLS handshake with SNI/hostname
  L->>A: Forward request over configured upstream
  A-->>L: HTTP response
  L-->>C: HTTP response
```

Each arrow can fail independently. DNS may be cached; TLS may terminate at the proxy; upstream may use a different protocol or certificate; health checks may not represent user requests.

## Diagnostic sequence

1. Confirm exact URL, host, port, client location and timestamp.
2. Resolve A/AAAA and inspect TTL/resolver path.
3. Check local route/source/interface (`ip route get`) and port listener (`ss`).
4. Test TCP/TLS with bounded curl verbose output; redact headers/secrets.
5. Inspect proxy access/error logs and upstream health.
6. Check application request logs/trace by correlation ID.
7. Compare a working client/instance and test one layer at a time.

```bash
curl -v --connect-timeout 5 --max-time 15 https://service.example/health
ss -lntp
```

`curl -v` shows connection/TLS/HTTP details; verbose output may contain sensitive headers, so sanitize before sharing. `--connect-timeout` bounds connection establishment; `--max-time` bounds the whole transfer.

## Practical tasks

1. Resolve a test hostname with `getent` and `dig`; compare returned record/TTL and explain differences.
2. Start a local HTTP listener bound to loopback; test from same and another host, then explain bind address vs firewall.
3. Inspect a TLS certificate for a domain you are authorized to test; identify host name, chain and expiration without bypassing validation.

## Failure cases

- **DNS points to old IP:** check TTL, resolver cache, authoritative record and split-horizon zones.
- **TCP timeout:** inspect route, security policy, NAT, listener and server capacity.
- **TLS hostname mismatch:** compare URL/SNI with SAN and certificate selected by proxy.
- **HTTP 502/504:** inspect proxy upstream address/protocol, health, timeout and application logs.
- **Only large responses fail:** inspect MTU, proxy buffering, response size and idle/read timeout.

## References and research status

[RFC 1034](https://www.rfc-editor.org/rfc/rfc1034), [RFC 9293 TCP](https://www.rfc-editor.org/rfc/rfc9293), [RFC 9110 HTTP semantics](https://www.rfc-editor.org/rfc/rfc9110), [RFC 8446 TLS 1.3](https://www.rfc-editor.org/rfc/rfc8446), and [curl manual](https://curl.se/docs/manpage.html). Network access returned HTTP tunnel 403; exact implementation behavior and current versions remain unverified.
