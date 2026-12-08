# Transport protocols

This topic builds on [networking foundations](../networking-foundations/theory.md). It covers TCP and UDP, connection-oriented and connectionless communication, setup and termination, flow control, congestion control, retransmission, packet loss and congestion, and QUIC fundamentals. The local Java example is a bounded arithmetic illustration and does not implement a transport stack.

TCP provides a reliable, ordered byte stream between endpoints while a connection remains usable. Applications define their own message boundaries. Data may be retransmitted after evidence of loss, and the sender is constrained by both the receiver's advertised window and its congestion-control window. A successful write call or transport acknowledgement does not prove that an application transaction committed. UDP exposes datagrams without TCP's built-in ordered reliable stream. Datagrams can be lost, duplicated or reordered. Applications that use UDP must define any needed sequencing, retry, deduplication and congestion policy. Connectionless transport does not mean the application has no session state.

A simplified TCP open exchange is SYN, SYN-ACK, ACK. Peers establish connection state and negotiate options. Close behavior includes sequence state, acknowledgements and time-wait. Production implementations also account for simultaneous close, reset, half-close and timer behavior. Do not treat the three-message sketch as a complete TCP implementation.

Flow control prevents a sender from overrunning the receiver's advertised capacity. Congestion control responds to path capacity and congestion signals. A simplified bound on in-flight data is the minimum of the congestion and receiver windows. Retransmission timeout should account for round-trip time and variation. Exponential backoff is common, but the lab's bounded shift does not reproduce TCP loss recovery. Applications should set deadlines and retry budgets to avoid amplifying an outage.

QUIC runs over UDP and integrates transport behavior with TLS 1.3. It supports independent streams, reducing head-of-line blocking across streams when one stream loses data. Loss recovery and congestion control still operate. Connection IDs support path changes subject to protocol and security rules. QUIC is more than reliable UDP.

Five Java model checks pass for symbolic handshake, timer bounds and a synthetic window. No sockets, packets, acknowledgement processing or real congestion control are implemented.

## Sources

[RFC 9293 TCP](https://www.rfc-editor.org/rfc/rfc9293) · [RFC 768 UDP](https://www.rfc-editor.org/rfc/rfc768) · [RFC 9000 QUIC](https://www.rfc-editor.org/rfc/rfc9000) · [RFC 9002 QUIC recovery](https://www.rfc-editor.org/rfc/rfc9002)
