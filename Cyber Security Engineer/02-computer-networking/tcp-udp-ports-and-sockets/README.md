# TCP, UDP, ports and sockets

## Packet delivery and transport

IP routes datagrams between network interfaces. TCP adds a reliable, ordered byte stream between endpoints; UDP sends independent datagrams without TCP’s delivery, order or congestion semantics. A port identifies a transport endpoint on a host, and a socket is an operating-system abstraction for communicating endpoints. A port number does not prove which application is listening or whether it is safe.

TCP setup uses a three-way handshake: client SYN, server SYN-ACK, client ACK. Sequence numbers establish state and support ordered delivery. TCP termination commonly uses FIN/ACK exchanges; resets can abort a connection. Firewalls may track this state, but spoofing protection and application authentication remain separate concerns. UDP is useful for latency-sensitive or request-response protocols; the application must handle needed reliability.

```text
Client                         Server
  | -------- SYN -------------> |
  | <----- SYN, ACK ------------|
  | -------- ACK -------------> |
  | <---- application data ---->|
```

## Security implications

Exposed listeners increase attack surface. Restrict inbound paths, remove unused services, authenticate at the application layer, encrypt sensitive traffic, and log connection decisions. Do not assume an internal address or familiar port is trustworthy. SYN floods target connection-state resources; rate limits and upstream protections help but capacity and configuration matter.

## Safe inspection

In an owned lab, `ss -lntup` lists listening sockets on Linux; access to process detail may require privilege. On Windows, `Get-NetTCPConnection -State Listen` can inspect listening TCP endpoints. Compare results with an approved baseline and service owner. Avoid scanning unrelated networks.

## Exercise

Draw a client, firewall and local test server. Label source/destination IPs and ports for one connection, identify which component authenticates the user, and specify what logs you would correlate during unexpected access.
