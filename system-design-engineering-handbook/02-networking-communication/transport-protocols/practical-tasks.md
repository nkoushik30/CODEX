# Transport protocol practice

Use only the local bounded model. Do not send packets. Compare with [worked solutions](solutions/practical-tasks.md).

1. Trace the modeled TCP three-message open exchange.
2. Calculate in-flight bytes for congestion window 32,000 and receive window 48,000.
3. Compute retry timer attempts 0, 1, 2 using base 250 ms and cap 2,000 ms.
4. Explain why the lab timer is not an RFC TCP retransmission timer.
5. Compare TCP stream message framing with UDP datagrams.
6. Design a deadline and retry budget for an idempotent request.
7. Explain how receiver flow control differs from path congestion control.
8. Describe what evidence indicates packet loss without assuming one cause.
9. Compare TCP handshake latency with a QUIC connection establishment experiment.
10. List failure cases omitted by the symbolic handshake fixture.
