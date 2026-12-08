# Worked transport practice

1. Client SYN, server SYN-ACK, client ACK establishes the simplified state.
2. The minimum window is 32,000 bytes.
3. Delays are 250, 500 and 1,000 ms, before the cap.
4. Real TCP estimates round-trip behavior and uses specified recovery algorithms. This toy doubles a fixed base value.
5. TCP presents ordered bytes, so applications frame messages. UDP preserves datagram boundaries but has no built-in reliable ordering.
6. Put a total deadline across bounded retries and reuse an idempotency key for retry-safe work.
7. Receiver window reflects its receive capacity. Congestion window estimates acceptable path load.
8. Combine retransmission and loss observations with interface, route and queue evidence. Loss can have multiple causes.
9. Measure equivalent secure requests under controlled RTT, loss and server conditions. Record handshake count and success.
10. The fixture omits simultaneous open/close, reset, option negotiation, RTT estimates, packet loss, real timers, path changes and congestion control.
