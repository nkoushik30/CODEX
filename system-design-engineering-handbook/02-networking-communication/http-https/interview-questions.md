# HTTP and HTTPS interview bank

| # | Question | Answer | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | What does HTTP define? | Semantics and message exchange for resources. | Treating it as one transport version. | Name its layers. |
| 2 | What is a request representation? | Method, target, fields and optional content. | Confusing content type and framing. | What does Content-Type mean? |
| 3 | Define safe method. | Intended semantics do not request state change. | Assuming logging cannot change. | Is GET safe by semantics? |
| 4 | Define idempotent method. | Repetition has same intended effect. | Requiring identical response bytes. | Is DELETE idempotent? |
| 5 | Is POST inherently idempotent? | No; a service may define keyed deduplication. | Retrying it blindly. | What is key scope? |
| 6 | Compare PUT and PATCH. | PUT replaces target state; PATCH applies partial modification. | Claiming all PATCH is idempotent. | What defines PATCH semantics? |
| 7 | What does 202 mean? | Accepted for processing, possibly incomplete. | Telling user operation completed. | How poll status? |
| 8 | Distinguish 401 and 403. | Authentication needed/failed versus request understood but refused. | Treating them identically. | What might client do? |
| 9 | What does 304 mean? | Use a cached representation after conditional validation. | Expecting a full response body. | Which validator? |
| 10 | What is ETag? | Representation validator. | Treating it as globally unique forever. | Conditional request field? |
| 11 | What does Vary do? | Identifies request fields selecting response variants. | Omitting cache-key implications. | Example? |
| 12 | What does no-store do? | Directs caches not to store the response. | Equating with no-cache. | Explain difference. |
| 13 | Why set an overall deadline? | Bounds end-to-end work across phases and retries. | Only setting socket timeout. | Propagate how? |
| 14 | How choose retryable failures? | Transient, bounded, and safe under method/app contract. | Retrying every 5xx indefinitely. | Include 429? |
| 15 | Why jitter retries? | Desynchronizes clients and reduces synchronized load spikes. | Using same fixed schedule. | How cap? |
| 16 | What is Retry-After? | Server guidance for a later retry time/delay. | Ignoring caller deadline. | What if it exceeds budget? |
| 17 | What does a write timeout mean? | Outcome can be ambiguous after delivery. | Assuming server did not commit. | How reconcile? |
| 18 | What does HTTPS add? | HTTP protected by TLS in transit with peer authentication. | Claiming it authenticates the user. | Where authorize? |
| 19 | What must TLS clients verify? | Trust chain and server hostname, plus validity/policy. | Disabling validation in production. | What does encryption fail to prove? |
| 20 | What is TLS termination? | TLS ends at an intermediary such as a load balancer. | Assuming backend hop remains encrypted. | Secure backend how? |
| 21 | What changed in HTTP/2? | Multiplexed streams and binary framing over a connection. | Assuming application semantics changed. | HOL caveat? |
| 22 | What carries HTTP/3? | QUIC transport over UDP. | Calling it HTTP over TCP. | Which RFC? |
| 23 | Why not retry all non-idempotent calls? | Duplicate side effects may occur after ambiguous failure. | Ignoring idempotency contract. | Safe POST pattern? |
| 24 | What protects shared caches from personal data leaks? | Correct directives, keys, Vary and authorization policy. | Assuming HTTPS prevents cache leak. | Give an isolation test. |
| 25 | What does the lab validate? | Selected pure retry/status/cache policy rules only. | Claiming wire/TLS correctness. | What integration test next? |
