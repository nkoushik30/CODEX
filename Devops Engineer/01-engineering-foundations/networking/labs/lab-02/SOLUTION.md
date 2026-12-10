# Lab 02 — Worked reasoning (not an execution log)

## Local listener

The expected listener is TCP127.0.0.1:18080. Loopback binding exposes it only within the local network namespace. Its port number does not make it reachable via the host’s LAN address. A wildcard bind would change the interface scope but still would not bypass routes/firewalls. UDP18080would be a different socket endpoint.

Curl sends an actual HTTP request and expects an HTTP response. A successful raw TCP connection only confirms transport setup at that instant. The server may wait for the raw client to send a request; that is not proof of an HTTP failure.

## Five-tuple worksheet

If the OS chooses client port53024, the request is:

```text
TCP 127.0.0.1:53024 -> 127.0.0.1:18080
TCP 127.0.0.1:18080 -> 127.0.0.1:53024  (reply)
```

Substitute the actually observed port;53024is illustrative. The server listener stays at18080while client ports can vary. After the short curl exchange finishes, an established snapshot may be empty or show teardown states. The held Python client makes a simultaneous snapshot easier without relying on the HTTP server to keep a completed request open.

## Failure interpretation

After the server stops, a normal local TCP attempt is refused because no listener accepts it. A remote timeout has multiple possibilities: dropped packets, route/return-path failure, overload or a silent peer. Do not conclude “firewall” from timeout alone. Successful ping would only add evidence about ICMP, not the TCP listener.

DNS UDP and TCP queries must be interpreted separately; large/truncated DNS responses can require TCP fallback. Blocking TCP53may create selective DNS failures. Lack of a valid UDP response does not establish whether a UDP port is closed or a probe was simply ignored.

## Additional port-chapter answers

1. HTTPS flow client53024→server443 replies toward destination53024, not client443. Stateless filters need the corresponding return flow; tracked controls may automatically allow it.
2. Ping and HTTPS use different protocols/policy. HTTP/3 commonly uses UDP443while HTTP/1.1andHTTP/2HTTPS typically use TCP443.
3. A listening or connected socket does not prove TLS hostname validation, HTTP authorization or upstream health.
4. Docker EXPOSE/containerPort declarations are metadata. Host publishing and Service translation select different reachable endpoint tuples; the application must still listen.
5. Passive FTP negotiates a separate data destination in a configured server range. Its TCP21control session alone cannot carry every transfer.
6. Use valid DNS requests over each transport against an authorized resolver; avoid arbitrary public port scans.
7. 8080is a convention. Inspect listener configuration and a valid protocol exchange before identifying the application or its TLS mode.

A strong submission distinguishes observed output from expected reasoning, identifies exact endpoints and cleans up its own temporary directory. No lab execution result is claimed here.
