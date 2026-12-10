# Computer network ports: reference and troubleshooting

**Priority:** P0 · **Prerequisites:** IP addressing, TCP/UDP and Linux processes. **Outcome:** explain a connection’s ports, select a service’s actual transport, and diagnose each hop without opening unrelated services.

## 1. What a port identifies

An IP address gets a packet to an interface; a transport port helps the receiving host deliver it to a socket. TCP and UDP each have a separate 16-bit port-number space, 0–65535. TCP 53 and UDP 53 are different endpoints. A number by itself is insufficient: record **transport, source IP/port and destination IP/port** (the five-tuple). A process can own many sockets and the same numeric port can exist in different hosts or network namespaces.

A service usually listens at a configured destination port. A client normally receives a temporary source port from its OS. Multiple clients can connect to the same listener because their connection tuples differ. TCP connection identity includes both endpoints; a listening socket and an established connection are different objects.

```text
Before NAT:
client 10.0.1.10:53024 -- TCP --> server 10.0.2.20:443
Reply:
server 10.0.2.20:443 -- TCP --> client 10.0.1.10:53024

With source NAT, the server may instead see:
NAT public-address:61000 -- TCP --> server-address:443
The NAT device remembers how to translate the reply back to the client.
```

ICMP/ICMPv6 have types and codes, **not TCP/UDP ports**. ESP (IP protocol 50), AH (51) and GRE (47) are IP protocol numbers, not port numbers. Allowing TCP port 50 does not allow ESP. “Ping port 443” is therefore misleading: ping normally tests ICMP, while curl or a TCP connection probes a different path.

## 2. Ranges, port zero and operating-system behavior

| Range | IANA category | Meaning / limitation |
|---|---|---|
| 0–1023 | System ports | Familiar standardized services; port 0 is reserved |
| 1024–49151 | User ports | Often called registered ports; not every number is assigned |
| 49152–65535 | Dynamic/private ports | Not assigned by IANA for named services |

These allocation categories are not firewall rules and do not guarantee which program actually uses a port. Binding port **0** in a socket API commonly asks the OS to select an available local port; it does not create a service clients should contact at destination port 0. Read back the chosen port.

An OS’s ephemeral allocation range need not equal IANA’s dynamic range. Linux commonly uses a configurable range such as 32768–60999; inspect the actual host rather than copying that assumption into a network ACL:

```bash
sysctl net.ipv4.ip_local_port_range
sysctl net.ipv4.ip_local_reserved_ports
sysctl net.ipv4.ip_unprivileged_port_start
```

Binding low ports on Linux depends on privileges/capabilities (for example `CAP_NET_BIND_SERVICE`), namespace and `ip_unprivileged_port_start`; it is not universally “root only.” Reserved-port configuration can exclude numbers from automatic allocation without forbidding every explicit bind.

## 3. Standard service ports

Defaults below are learning references, not instructions to expose them. Confirm the deployed service’s configuration, transport and TLS mode. Registry assignments and product defaults are different kinds of information. Live reference fetches were blocked during this update; see [research receipts](../research/network-reference-checks.json).

| Service | Port(s) | Transport | Important operational detail |
|---|---:|---|---|
| FTP control | 21 | TCP | Separate data connection; plaintext FTP exposes credentials |
| FTP active data | 20, conventionally server source | TCP | Data destination is negotiated on client; not a universal passive-data destination |
| FTP passive data | Configured negotiated range | TCP | Open only the configured range between intended peers; port 21 alone is insufficient |
| SSH / SFTP / SCP | 22 | TCP | SFTP is over SSH; unrelated to FTP data channels |
| Telnet | 23 | TCP | Plaintext legacy protocol; prefer SSH |
| SMTP relay | 25 | TCP | Server-to-server mail; not ordinary authenticated client submission |
| DNS | 53 | UDP **and** TCP | TCP is needed for more than zone transfers, including large/truncated-response fallback |
| DHCPv4 | Server 67, client 68 | UDP | Client/server broadcast/relay behavior differs from normal unicast services |
| DHCPv6 | Server 547, client 546 | UDP | Router advertisements/default-router learning remain a separate mechanism |
| TFTP | Initial request 69 | UDP | Transfer uses selected transfer IDs/ports; initial port alone is not the whole flow |
| HTTP | 80 | TCP | Often redirects to HTTPS; not encrypted by itself |
| Kerberos | 88 | UDP/TCP | Large messages may require TCP; domain environment determines flows |
| POP3 | 110 | TCP | Plaintext or explicit upgrade when supported; implicit TLS is 995 |
| NTP | 123 | UDP | Time synchronization affects certificates, logs and distributed systems |
| RPC portmapper/rpcbind | 111 | UDP/TCP | Other RPC endpoints may be dynamically assigned |
| NetBIOS name/datagram/session | 137 / 138 / 139 | UDP / UDP / TCP, typically | Legacy Windows networking; direct SMB normally uses TCP445 |
| IMAP | 143 | TCP | Plaintext or STARTTLS when supported; implicit TLS is 993 |
| SNMP queries | 161 | Usually UDP | Version/security matter; prefer authenticated/encrypted SNMPv3 where supported |
| SNMP notifications | 162 | Usually UDP | Traps/informs target a manager; do not assume all directions use 161 |
| BGP | 179 | TCP | Routing-peer sessions; not an application ingress port |
| LDAP | 389 | TCP | Directory queries; STARTTLS support/configuration matters |
| HTTPS, HTTP/1.1 and HTTP/2 | 443 | TCP | TLS identity and application response still need checking |
| HTTP/3 (HTTPS over QUIC) | Commonly 443 | UDP | Allowing TCP 443 alone does not enable HTTP/3 |
| SMB | 445 | TCP | File sharing; restrict to intended private peers |
| SMTP submission, implicit TLS | 465 | TCP | Submission service, distinct from SMTP relay 25 |
| IKE / IPsec NAT traversal | 500 / 4500 | UDP | IPsec may also need ESP; an IP protocol, not port 50 |
| Syslog | 514 | UDP, traditional | Delivery/loss/encoding depend on deployment; TCP collectors are separately configured |
| SMTP submission | 587 | TCP | Normally authenticated submission with configured STARTTLS |
| LDAPS | 636 | TCP | LDAP over implicit TLS; differs from STARTTLS on 389 |
| DNS over TLS | 853 | TCP | DNS over HTTPS commonly uses HTTPS 443 instead |
| DNS over QUIC | 853 | UDP | Distinct encrypted transport; does not replace every ordinary DNS resolver endpoint |
| rsync daemon | 873 | TCP | rsync over SSH instead uses the configured SSH endpoint |
| FTPS implicit control | 990 | TCP | FTP over TLS, not SFTP; negotiated data connections still require their own policy |
| IMAP / POP3 implicit TLS | 993 / 995 | TCP | Implicit TLS starts immediately |
| Microsoft SQL Server | Commonly 1433 | TCP | Named instances can use different/dynamic ports; browser discovery can use UDP 1434 |
| Oracle database listener | Commonly 1521 | TCP | Actual listener and secure transport are configured |
| RADIUS authentication/accounting | Commonly 1812 / 1813 | UDP | Classic UDP deployments; secure variants and older configurations differ |
| MQTT / MQTT over TLS | Commonly 1883 / 8883 | TCP | Broker listeners and authentication must be configured; WebSocket transport can use other ports |
| NFS | Commonly 2049 | TCP, especially NFSv4 | NFSv3/RPC may need extra services and UDP/TCP; EFS uses NFSv4.1 over TCP |
| MySQL / MariaDB | Commonly 3306 | TCP | Bind privately and configure TLS/authentication |
| RDP | 3389 | TCP/UDP | Modern transports can use both; restrict remote administration |
| PostgreSQL | Commonly 5432 | TCP | TLS may be negotiated on the same port |
| AMQP / AMQP over TLS | Commonly 5672 / 5671 | TCP | Message broker protocol; management UI is another endpoint |
| Redis | Commonly 6379 | TCP | TLS listener can be configured; no universal separate Redis TLS port |
| Secure syslog | Commonly 6514 | TCP | TLS transport; distinguish from plaintext UDP 514 |
| OpenVPN | Commonly 1194 | UDP or configured TCP | Transport and port are deployment choices; not a universal VPN rule |
| WireGuard | Often 51820 | UDP | Configurable ListenPort; verify peer and routing configuration |
| Alternate HTTP/app servers | Commonly 8080 | TCP | Convention only; it might be plaintext, TLS or a different application |
| Alternate HTTPS/app servers | Commonly 8443 | TCP | Convention only; does not guarantee TLS |

A TLS-secured port does not establish authorization by itself. STARTTLS is an explicit protocol upgrade on an existing connection; implicit TLS begins at connection setup. Check the client and server’s agreed mode before changing certificates or ports.

## 4. DevOps product defaults and cluster endpoints

These are **deployment defaults/conventions**, not universal IANA identities or recommended public openings.

| Component | Common endpoint | Transport | Who should need it? |
|---|---:|---|---|
| Docker daemon API | 2375 plaintext / 2376 TLS convention | TCP | Avoid public unauthenticated daemon access; prefer local socket or authenticated secure configuration |
| etcd client / peer | 2379 / 2380 | TCP | Control-plane/cluster peers with authentication/TLS |
| Grafana | 3000 | TCP | UI through authenticated ingress/proxy where appropriate |
| Kubernetes API server | 6443 | TCP | Authorized clients/control-plane components; managed endpoints may present 443 |
| kubelet API | 10250 | TCP | Authorized control-plane/management flows, never anonymous public access |
| Kubernetes NodePort default range | 30000–32767 | TCP/UDP, or supported SCTP | Configurable; service protocol and actual allocation govern rules |
| Prometheus server | 9090 | TCP | Restricted monitoring clients/collectors as appropriate |
| Alertmanager | 9093 | TCP | Monitoring components and authorized users |
| Prometheus node exporter | 9100 | TCP | Prometheus scraping path; not public user traffic |
| OpenTelemetry OTLP | 4317 gRPC / 4318 HTTP | TCP | Producers to a configured collector; TLS/authentication are separate |
| Elasticsearch | 9200 HTTP API / 9300 transport convention | TCP | Authorized clients / cluster peers; TLS configuration determines actual behavior |
| RabbitMQ management UI | 15672 convention | TCP | Restricted administrators; TLS/alternate port must be configured |
| Kafka | 9092 common broker listener | TCP | Actual listeners, advertised addresses and security protocols are configurable |
| MongoDB | 27017 common database listener | TCP | Intended private application/admin peers |
| Jenkins | 8080 common HTTP listener | TCP | Usually behind authenticated HTTPS; 50000 agent listener is optional/configurable |

Kubernetes controller-manager/scheduler secure endpoints commonly use TCP 10257/10259; kube-proxy health commonly uses TCP 10256. Exact exposure and provider implementation vary. There is no single port that covers every CNI overlay, service mesh, metrics endpoint or DNS configuration. Refer to the deployed version and network design, rather than opening every row.

## 5. Reading bind addresses and port states

- `127.0.0.1:8080`: IPv4 loopback only in that network namespace.
- `0.0.0.0:8080`: all local IPv4 interfaces, subject to routing and policy; not an instruction to use `0.0.0.0` as a remote service address.
- `[::1]:8080`: IPv6 loopback.
- `[::]:8080`: IPv6 wildcard; IPv4 acceptance depends on socket/OS dual-stack settings. Inspect it instead of assuming.
- A Unix-domain socket has a filesystem/abstract endpoint rather than an IP port.

```bash
ss -lntp                      # TCP listeners
ss -lnup                      # UDP sockets; UDP has no TCP LISTEN handshake
ss -ntp                       # TCP connection states
ss -lntp 'sport = :8080'       # Filter local TCP listener port
curl --connect-timeout 3 --max-time 5 http://127.0.0.1:8080/
```

Flags/output depend on distribution and permissions. `LISTEN` is server readiness to accept TCP connections. `SYN-SENT` suggests setup is outstanding. `ESTAB` proves a TCP connection exists, not a healthy HTTP response. `CLOSE-WAIT` often means the peer closed and the local application has not closed its side. `TIME-WAIT` protects connection teardown against delayed duplicates; it is not automatically a leak.

A timeout can indicate loss/drop, bad routes or overload; refusal can be an absent listener or explicit rejection. A UDP “probe succeeded” with no response is weak evidence: UDP lacks the TCP handshake and many services ignore malformed datagrams. Use a valid protocol request such as `dig`, plus server-side evidence.

## 6. Firewall and return-port example

A client at `10.0.1.10:53024` connects to `10.0.2.20:443/TCP`. A stateless filter must allow the request toward destination 443 **and** the reply toward destination 53024. Do not add an inbound rule for destination 443 on the client merely because HTTPS was used. NAT may change the external source port, so examine the tuple at the relevant boundary.

AWS security groups track permitted connection state and ordinarily allow corresponding response traffic. Network ACLs are stateless; subnet request/reply directions need matching rules. The exact required ephemeral range depends on OS, load balancer/NAT behavior and traffic direction. Neither a rule nor a route creates a listener. [Cloud/container examples](07-cloud-container-network-paths.md).

## 7. Port exhaustion, conflicts and DNS failure

**Address already in use:** check the exact IP/port/transport, process, namespace and socket reuse settings. TCP and UDP using the same number are not automatically a conflict. Wildcard binds can conflict with more-specific binds; IPv4/IPv6 interaction is OS/configuration dependent.

**NAT/source-port exhaustion:** many short-lived connections, large concurrency or one hot destination can exhaust available tuple/mapping resources. Inspect NAT connection/error metrics, destination concentration and connection-pool behavior. Reuse connections appropriately, apply bounded concurrency/backoff and size/partition egress from evidence. Do not immediately expand kernel ranges or disable teardown safeguards.

**DNS works intermittently:** ensure both UDP and TCP 53 are permitted along the intended resolver path. A short UDP answer may work while a larger truncated answer requiring TCP fails. Also inspect resolver limits/cache and selected A/AAAA records.

## Exercises and interview questions

1. Identify both request/reply destination ports for the 53024→443 flow.
2. Why can `ping` work while HTTPS fails? Why can TCP 443 work while HTTP/3 fails?
3. Why is a reachable port not proof of application health or authorization?
4. Contrast `EXPOSE`, a host published port, a Kubernetes Service port and targetPort.
5. Why does passive FTP require more than a TCP 21 allow rule?
6. Show the difference between UDP 53 and TCP 53 without making a public scan.
7. Explain why 8080 alone does not identify a product or prove plaintext HTTP.

Use the [local lab](../labs/lab-02/README.md) and [separate worked answers](../labs/lab-02/SOLUTION.md). No lab commands were executed for this documentation update.

## References and status

[IANA service-name/port registry](https://www.iana.org/assignments/service-names-port-numbers/service-names-port-numbers.xhtml), [RFC 6335](https://www.rfc-editor.org/rfc/rfc6335), [Linux ip sysctl](https://docs.kernel.org/networking/ip-sysctl.html), [`ss(8)`](https://man7.org/linux/man-pages/man8/ss.8.html), [Kubernetes ports/protocols](https://kubernetes.io/docs/reference/networking/ports-and-protocols/). Relevant live fetch attempts on **2026-12-10** returned proxy tunnel 403; these links are not claimed freshly verified. Product defaults must be checked against deployed versions.

[Networking index](../README.md) · [Traffic-path chapter](07-cloud-container-network-paths.md)
