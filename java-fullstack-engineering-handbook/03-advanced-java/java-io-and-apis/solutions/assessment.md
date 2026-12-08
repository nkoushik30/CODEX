# Java I/O assessment key

1. Bytes versus decoded characters.
2. Avoid machine-dependent text interpretation.
3. A read can return fewer bytes than requested.
4. Encoded bytes and decoded chars are different resource measures.
5. Closes resources on all scope exits in reverse declaration order.
6. Secondary exception attached to primary failure.
7. API caller/callee contract determines who closes; borrowed generally stays caller-owned.
8. Only a nonblocking-read estimate for a particular stream.
9. Lexical path normalization, not proof of actual filesystem target.
10. Symlink target can escape after lexical check.
11. Time between validation and use allows target/state change.
12. Filesystem/provider or cross-filesystem move may not support it.
13. No; namespace atomicity and durable media are distinct.
14. Fewer bytes returned than requested while more may remain.
15. Validate lengths and enforce strict limits before allocation.
16. A character sequence can span multiple byte chunks.
17. Pushes buffered bytes to next layer; not necessarily durable storage.
18. Can instantiate object graphs with dangerous behavior and has fragile compatibility.
19. Allowed types/depth/resource constraints in deserialization.
20. Explicit schema/validation and safer compatibility evolution.
21. Switch written buffer to read mode (position to zero, limit to prior position).
22. Nonblocking multiplexed network/file processing where justified.
23. Preserve cause/context and redact payloads/secrets.
24. Temp write/validate, close, atomic replace where supported, define durability fallback.
25. Close streams, delete temp files, release quotas and record safe failure context.
26. `..` traversal or symlink escape to unauthorized location.
27. In-memory UTF-8 decode, empty input and hard byte cap.
28. Permissions, symlink races, disk failure, durability and provider semantics.
29. Whether the method borrows, owns or transfers each resource.
30. Passing unit tests plus target-filesystem security/crash tests; the in-memory fixture does not establish production filesystem behavior.
