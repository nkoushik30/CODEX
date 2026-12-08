# Transport protocols

This topic builds on [networking foundations](../networking-foundations/theory.md). It covers TCP and UDP, connection-oriented and connectionless communication, setup and termination, flow control, congestion control, retransmission, packet loss and congestion, and QUIC fundamentals. The local Java example is a bounded arithmetic illustration and does not implement a transport stack.

TCP provides a reliable, ordered byte stream between endpoints while a connection remains usable. Applications define their own message boundaries. Data may be retransmitted after evidence of loss, and the sender is constrained by both the receiver's advertised window and its congestion-control window. A successful write call or transport acknowledgement does not prove that an application transaction committed. UDP exposes datagrams without TCP's built-in ordered reliable stream. Datagrams can be lost, duplicated or reordered. Applications that use UDP must define any needed sequencing, retry, deduplication and congestion policy. Connectionless transport does not mean the application has no session state.

A simplified TCP open exchange is SYN, SYN-ACK, ACK. Peers establish connection state and negotiate options. Close behavior includes sequence state, acknowledgements and time-wait. Production implementations also account for simultaneous close, reset, half-close and timer behavior. Do not treat the three-message sketch as a complete TCP implementation.

Flow control prevents a sender from overrunning the receiver's advertised capacity. Congestion control responds to path capacity and congestion signals. A simplified bound on in-flight data is the minimum of the congestion and receiver windows. Retransmission timeout should account for round-trip time and variation. Exponential backoff is common, but the lab's bounded shift does not reproduce TCP loss recovery. Applications should set deadlines and retry budgets to avoid amplifying an outage.

QUIC runs over UDP and integrates transport behavior with TLS 1.3. It supports independent streams, reducing head-of-line blocking across streams when one stream loses data. Loss recovery and congestion control still operate. Connection IDs support path changes subject to protocol and security rules. QUIC 0-RTT can reduce setup latency for eligible resumed sessions, but early data can be replayed; applications must restrict non-idempotent operations or reject early data. QUIC is more than reliable UDP.

## TCP behavior and operational choices

TCP sequence numbers identify bytes, not application messages. The receiver acknowledges cumulative sequence progress and advertises a receive window; the sender's usable flight is bounded by the receiver and congestion windows. MSS follows path MTU constraints. Window scaling permits larger receive windows. Retransmission timeouts use smoothed RTT and variance with backoff; duplicate acknowledgements and selective acknowledgement can help recover loss sooner. Delayed acknowledgements, Nagle's algorithm and application write patterns can affect latency for small messages. Disable/tune such behavior only after measuring the workload.

Congestion control protects the network path rather than just one receiver. Slow start probes available capacity, congestion avoidance increases more cautiously, and loss/ECN signals trigger a response. Reno-style AIMD and CUBIC have different growth behavior; Linux defaults and path characteristics matter. Flow control and congestion control solve distinct problems. A server may be below CPU capacity while its connections stall behind a small receive window or congested path. Application retries can multiply transport retries and worsen congestion; use a single deadline budget and jittered retry policy.

TCP keepalive probes are transport liveness hints with platform-dependent defaults; they do not establish that an application request is making progress. HTTP keep-alive instead reuses an application connection. A reset, half-close, idle timeout and graceful FIN have different consequences for buffered work. Track connect, TLS, first-byte and total deadlines separately where the protocol stack exposes them.

The loopback socket fixture frames messages over the TCP byte stream and exchanges separate UDP datagrams. It verifies actual local socket behavior, but not segmentation, packet loss, reorder, congestion, WAN latency, TLS or QUIC. Primary references include [RFC 9293 TCP](https://www.rfc-editor.org/rfc/rfc9293), [RFC 5681 congestion control](https://www.rfc-editor.org/rfc/rfc5681), [RFC 6298 retransmission timer](https://www.rfc-editor.org/rfc/rfc6298), [RFC 9001 QUIC-TLS](https://www.rfc-editor.org/rfc/rfc9001) and [RFC 9002 QUIC recovery](https://www.rfc-editor.org/rfc/rfc9002).

Five Java model checks pass for symbolic handshake, timer bounds and a synthetic window. Two Python loopback checks pass for TCP framing and UDP datagram exchange. No acknowledgement processing, packet impairment or real congestion control is implemented.

## Sources

[RFC 9293 TCP](https://www.rfc-editor.org/rfc/rfc9293) · [RFC 768 UDP](https://www.rfc-editor.org/rfc/rfc768) · [RFC 9000 QUIC](https://www.rfc-editor.org/rfc/rfc9000) · [RFC 9002 QUIC recovery](https://www.rfc-editor.org/rfc/rfc9002)
