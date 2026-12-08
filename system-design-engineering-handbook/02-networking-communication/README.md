# Networking, transport, DNS and HTTP

A client first needs an address and a route, then negotiates a transport and possibly TLS. DNS resolution involves cache, recursive resolver and authoritative responses. TTL permits answers to remain cached and does not guarantee immediate propagation or instant withdrawal. Route and interface determine where packets go. TCP exposes an ordered byte stream with flow and congestion control. A single `read` does not correspond to a message. Framing must come from the application. UDP exposes datagrams and leaves recovery and ordering to the application or protocol built on it. QUIC includes reliable streams over UDP and an integrated security handshake. Choose based on interaction and failure model.

TLS verifies an endpoint identity through certificates, establishes keys and protects in-flight bytes. This does not authorize an application operation. HTTP methods and status codes describe semantics independent of the transport. An idempotent method can be retried when appropriate with the same intended effect. Applications can make a POST operation replay-safe with a stable scoped key and atomic outcome, while a connection timeout only says the caller stopped waiting. HTTP/2 multiplexes streams over a connection and TCP loss can still delay multiple streams. HTTP/3 uses QUIC streams to reduce transport head-of-line interference across streams, while shared congestion control still affects throughput.

Use synchronous RPC when the caller needs the result in its time budget. Use a queue when asynchronous admission is acceptable and duplicates, delayed completion and status lookup are defined. WebSockets support bidirectional sessions. Plan idle timeouts, reconnect and replay. SSE supports server to client events with simpler HTTP semantics.

## Interview and revision

Distinguish DNS lookup success, TCP establishment, TLS verification, and HTTP app authorization. Identify the first failing layer before changing timeouts.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [HTTP Semantics specification source](https://raw.githubusercontent.com/httpwg/http-core/main/rfc9110.xml)

Begin with [networking foundations](networking-foundations/README.md) for subnet, address and packet-path concepts.

After the address and route layer, study [transport protocols](transport-protocols/README.md). Its TCP/UDP/QUIC comparison includes a bounded symbolic lab.
