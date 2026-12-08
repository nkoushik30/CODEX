# Java I/O scenario responses

## IO-01
Stream in fixed-size chunks with byte and time limits, validate content incrementally, write to isolated temporary storage and clean up on failure. Avoid trusting declared length as allocation size.

## IO-02
Specify UTF-8 at every boundary and avoid default charset overloads. Test multibyte characters split across read boundaries and malformed input policy.

## IO-03
Resolve against canonical/authorized root, reject escape after normalization and defend against symlink/TOCTOU by operating relative to a trusted directory handle where supported. Never concatenate raw path strings.

## IO-04
Write to temp on same filesystem, fully write and validate, flush/close, atomically replace where supported and apply required fsync/directory durability. Crash-test the actual filesystem and document guarantees.

## IO-05
Stop accepting native serialized input, quarantine sources and assess exposure. Prefer a versioned data-only format with strict schema and size validation. Filters are a defense-in-depth boundary, not proof of universal safety.
