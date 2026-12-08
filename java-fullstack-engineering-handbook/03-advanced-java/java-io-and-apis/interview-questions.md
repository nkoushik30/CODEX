# Java I/O interview bank

| # | Question | Answer | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | What do InputStream and Reader handle? | Bytes versus decoded characters. | Treating bytes as text. | Charset? |
| 2 | Why specify UTF-8? | Stable text encoding across environments. | Platform default. | Malformed input? |
| 3 | Does one read fill a buffer? | No; short reads are allowed. | Assuming full buffer. | Loop condition? |
| 4 | Why bound input size? | Prevent untrusted memory/resource exhaustion. | Trust Content-Length. | Streaming? |
| 5 | What does try-with-resources guarantee? | Closes AutoCloseables at scope exit in reverse order. | Forgetting suppression. | Close exception? |
| 6 | What is a suppressed exception? | Secondary failure attached when another exception is primary. | Dropping cleanup failure. | Inspect how? |
| 7 | Who closes a borrowed stream? | The owner defined by API contract, commonly caller. | Closing implicitly. | Transfer? |
| 8 | What is Path? | Structured path representation for filesystem operations. | Raw safe path automatically. | Normalize? |
| 9 | Why is normalize insufficient for security? | Symlinks/races can change actual target. | Trusting string containment only. | Secure directory? |
| 10 | What does atomic move provide? | Atomic namespace replacement if supported by provider. | Assuming durability too. | Same filesystem? |
| 11 | What does available() mean? | Bytes readable without blocking estimate for some streams. | Total stream length. | EOF detection? |
| 12 | What can NIO channels support? | Buffer-oriented and nonblocking/multiplexed I/O patterns. | Always faster. | Use case? |
| 13 | What is a ByteBuffer? | Buffer with position/limit/capacity state. | Forgetting flip/compact. | Lifecycle? |
| 14 | What is native serialization risk? | Unsafe object graph construction and compatibility attack surface. | Trusting trusted origin. | Alternative? |
| 15 | What can ObjectInputFilter do? | Constrain classes/resources in legacy deserialization. | Treating it as universal safety. | Still validate? |
| 16 | Why avoid giant allocations from input length? | Length can be malicious or overflow. | Allocating before validation. | Hard cap? |
| 17 | How decode a multibyte split sequence? | Carry decoder state across buffers or use Reader. | Decode chunks independently. | Test? |
| 18 | What does flush guarantee? | Pushes buffered data down a layer, not necessarily durable media. | Equating flush and fsync. | Crash semantics? |
| 19 | What does fsync relate to? | Requesting persistence of file data/metadata per filesystem/device contract. | Assuming universal storage behavior. | Directory entry? |
| 20 | How handle IOException? | Preserve cause and operation context, recover or propagate. | Swallowing errors. | Sensitive data? |
| 21 | What does atomic file replacement require? | Temp and target same supported filesystem/provider often. | Assuming cross-device atomicity. | Fallback? |
| 22 | Why not log raw input on failure? | May contain credentials or personal data. | Dumping payload. | Safe observability? |
| 23 | What is a TOCTOU risk? | Target changes between check and operation. | Validate then trust path. | Avoid? |
| 24 | What does bounded read lab check? | UTF-8 content, empty stream and over-limit failure. | Claiming filesystem safety. | Next test? |
| 25 | What is a resource leak? | Resource remains open beyond intended lifetime. | Only memory leak. | OS signal? |
