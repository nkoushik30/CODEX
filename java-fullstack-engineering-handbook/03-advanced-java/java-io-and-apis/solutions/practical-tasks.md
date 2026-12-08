# Java I/O practical answers

1. Use `StandardCharsets.UTF_8`, stream incrementally and reject once a byte cap is crossed.
2. Loop until EOF; a read may return less than requested without ending the stream.
3. Declare resources in try-with-resources; if body and close fail, inspect suppressed close failures.
4. Document borrowed ownership and leave closing to caller; alternatively transfer ownership explicitly.
5. UTF-8 characters may span multiple bytes, so decode with a Reader/decoder across buffer boundaries.
6. Normalize root and candidate, ensure containment, then account for symlinks and TOCTOU with secure directory operations where available.
7. Create temp in destination filesystem, flush/close, validate and atomic-move if supported; define fallback and durability needs.
8. It reports bytes readable without blocking in some stream implementations, not total remaining size.
9. Bound size before allocation and reject malformed/overflow values.
10. Select by blocking/multiplexing needs, lifetime, cancellation and measurable workload; no universal winner.
11. Include operation/path category and cause, redact content/secrets, and preserve exception chain.
12. Deserialization can instantiate arbitrary graph types and trigger gadget behavior; prefer validated explicit formats, with strict filters only for constrained legacy cases.
