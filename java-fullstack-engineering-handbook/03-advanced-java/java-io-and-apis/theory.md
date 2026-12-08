# Java I/O, NIO and resource APIs

Java I/O moves data between application and files, sockets, memory or other streams. Reliable I/O requires explicit encoding, ownership, size limits, error handling and cleanup. This Java 21 chapter covers byte and character streams, buffering, NIO paths and channels, resource management, serialization risks and common API choices. The lab reads bounded UTF-8 input and includes a small filesystem safety fixture; it is not a complete file service or network protocol.

## Byte streams, character streams and encoding

InputStream and OutputStream handle bytes. Reader and Writer handle characters through an encoding. A text format must name its charset; do not rely on the platform default. UTF-8 is a common interchange choice. A byte limit and decoded-character limit are distinct because encodings use variable byte widths. Use buffering where it reduces small calls, but measure end-to-end behavior. Avoid `available()` as a general total-size or end-of-stream measure.

## Paths, files and NIO

`Path` represents a filesystem path; `Files` supplies operations for reading, writing, traversal, attributes and temporary files. Normalize and resolve paths against an authorized root to prevent traversal, while recognizing symlinks and race conditions can invalidate naive checks. Use atomic move where supported for replace workflows, and define permissions and durability requirements. Channels and ByteBuffer support lower-level and potentially non-blocking I/O. Select classic streams for simple blocking flows and NIO when its multiplexing or buffer control is needed.

## Resource ownership and errors

Use try-with-resources for Closeable resources; it closes in reverse declaration order and retains close failures as suppressed exceptions. Decide whether the caller or callee owns a passed-in stream. Do not close borrowed resources unless the contract says to. Handle partial reads/writes: one read call may return fewer bytes than requested. Treat IOException with operation and safe context; do not swallow it or log sensitive content. Bound input size and validate format before allocating based on untrusted lengths.

## Serialization and API boundaries

Java native object serialization creates compatibility and security risks when reading untrusted data. Prefer explicit, versioned formats with validation and size limits. ObjectInputFilter can constrain legacy deserialization but does not make every input safe. Avoid serializing arbitrary executable object graphs. The lab reads bounded UTF-8 input, rejects a final symlink with `NOFOLLOW_LINKS`, writes to a same-directory temporary file, forces file content and atomically replaces the target. Seven Java checks pass. `ATOMIC_MOVE` support is filesystem-dependent; the parent directory is not fsynced, so this is not a complete crash-durability guarantee. Permissions, concurrent path replacement, network behavior and cross-platform filesystems are not validated. [Java I/O tutorial](https://docs.oracle.com/javase/tutorial/essential/io/), [Files API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/nio/file/Files.html), [ObjectInputFilter](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/io/ObjectInputFilter.html).
