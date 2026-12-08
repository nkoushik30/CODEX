# Transport protocols interview bank

| # | Question | Answer | Common error | Follow-up |
|---:|---|---|---|---|
| 1 | What service does TCP provide? | Reliable ordered byte stream while connection operates. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 2 | Does TCP preserve app message boundaries? | No, application framing is needed. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 3 | What does UDP provide? | Datagrams without built-in ordered reliable stream. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 4 | What is TCP open sequence? | SYN, SYN-ACK, ACK. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 5 | What is receiver flow control? | Prevent sender overrunning receive capacity. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 6 | What is congestion control? | Adapt sending to estimated path capacity and congestion. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 7 | What limits in-flight modeled bytes? | Minimum of congestion and receive windows. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 8 | What is retransmission? | Resending data after evidence of loss. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 9 | Why not retry forever? | It can amplify overload and exceed useful deadlines. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 10 | What is UDP duplication risk? | Application may receive duplicated datagrams and need dedupe. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 11 | Does connectionless mean no state? | No, applications may hold session state. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 12 | What does QUIC run over? | UDP. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 13 | What does QUIC integrate? | Transport behavior and TLS 1.3 security. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 14 | Does QUIC eliminate congestion control? | No. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 15 | What are QUIC streams? | Independent ordered byte streams within a connection. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 16 | What is head-of-line blocking? | One delayed item prevents later items from progressing at that level. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 17 | Why use connection IDs? | Support connection continuity/path changes under protocol rules. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 18 | What is RTT? | Round-trip time between endpoints. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 19 | What informs real timeout? | RTT estimate and variation. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 20 | Is toy exponential timer TCP? | No, it illustrates bounded backoff only. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 21 | What does ACK establish? | Acknowledged transport data/state, not app transaction commit. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 22 | Why define idempotency? | Safe semantics for repeated requests after uncertainty. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 23 | What occurs in TCP close? | Stateful FIN/ACK exchanges with additional cases. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 24 | Can packet loss indicate congestion only? | No, it has other causes. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 25 | What compare for QUIC experiment? | Equivalent secure workload, RTT, loss and outcomes. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
