# DNS interview bank

| # | Question | Answer | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | What does DNS map? | Names to typed records such as address records. | Forget the assumptions or boundary. | Give an example. |
| 2 | What is a stub resolver? | A local client that queries a recursive resolver. | Forget the assumptions or boundary. | Give an example. |
| 3 | What does recursive resolver do? | Obtains or returns answers, following DNS referrals as needed. | Forget the assumptions or boundary. | Give an example. |
| 4 | What role does root server have? | Refers a resolver toward top-level domain authority. | Forget the assumptions or boundary. | Give an example. |
| 5 | What is authoritative server? | Serves records for a zone under its authority. | Forget the assumptions or boundary. | Give an example. |
| 6 | A record? | Maps a name to IPv4 address. | Forget the assumptions or boundary. | Give an example. |
| 7 | AAAA record? | Maps name to IPv6 address. | Forget the assumptions or boundary. | Give an example. |
| 8 | CNAME record? | Aliases one DNS name to another. | Forget the assumptions or boundary. | Give an example. |
| 9 | MX record? | Identifies mail exchangers with preference. | Forget the assumptions or boundary. | Give an example. |
| 10 | TXT record? | Carries text data used by protocols and validation. | Forget the assumptions or boundary. | Give an example. |
| 11 | What does TTL constrain? | The DNS record cache lifetime under applicable rules. | Forget the assumptions or boundary. | Give an example. |
| 12 | Does changing authority flush caches? | No. | Forget the assumptions or boundary. | Give an example. |
| 13 | What is negative caching? | Caching a negative DNS response for a defined interval. | Forget the assumptions or boundary. | Give an example. |
| 14 | Why can DNS failover be slow? | Detection, record updates, caches and client connections take time. | Forget the assumptions or boundary. | Give an example. |
| 15 | Does DNS load balancing drain connections? | No. | Forget the assumptions or boundary. | Give an example. |
| 16 | What can recursive cache return? | A cached answer while it is fresh. | Forget the assumptions or boundary. | Give an example. |
| 17 | Does one resolver represent global DNS state? | No. | Forget the assumptions or boundary. | Give an example. |
| 18 | What is zone delegation? | Assign authority for a child zone. | Forget the assumptions or boundary. | Give an example. |
| 19 | What does a DNS-based failover need? | Health signal, update process, TTL plan and capacity at standby. | Forget the assumptions or boundary. | Give an example. |
| 20 | What is CNAME chain risk? | Additional resolution steps and dependency on target records. | Forget the assumptions or boundary. | Give an example. |
| 21 | Can clients cache beyond DNS resolver? | Yes, depending on client/runtime behavior. | Forget the assumptions or boundary. | Give an example. |
| 22 | How diagnose stale address? | Compare authoritative and recursive responses with timestamps and TTL. | Forget the assumptions or boundary. | Give an example. |
| 23 | What information record in a DNS incident? | Name, type, resolver, response, TTL and timestamp. | Forget the assumptions or boundary. | Give an example. |
| 24 | What does DNSSEC address? | Authenticity and integrity of DNS data under its validation model. | Forget the assumptions or boundary. | Give an example. |
| 25 | Does DNS guarantee service health? | No. | Forget the assumptions or boundary. | Give an example. |
| 26 | Why avoid publishing private internal names? | Unintended information exposure and operational coupling. | Forget the assumptions or boundary. | Give an example. |
| 27 | What is negative answer? | A response indicating the requested name or record does not exist. | Forget the assumptions or boundary. | Give an example. |
| 28 | Why record A and AAAA separately? | Different address families may be available or routed differently. | Forget the assumptions or boundary. | Give an example. |
| 29 | What is recursive vs authoritative lookup? | Recursive resolver obtains answers, authoritative server provides zone data. | Forget the assumptions or boundary. | Give an example. |
| 30 | What can established connection do after DNS change? | Continue using its existing endpoint until connection ends. | Forget the assumptions or boundary. | Give an example. |
