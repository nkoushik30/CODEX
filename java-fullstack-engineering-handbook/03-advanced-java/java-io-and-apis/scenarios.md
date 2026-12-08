# Java I/O scenarios

## IO-01 · Upload exhausts heap
An upload endpoint reads an untrusted length and allocates one large array. Bound and stream the input with cleanup and error recovery.

## IO-02 · Corrupted accented text
Text differs across machines. Find implicit charset use and define encoding tests.

## IO-03 · Path traversal
A user-supplied filename escapes the intended upload directory. Include normalization, symlinks and race considerations.

## IO-04 · Partial file after crash
A replacement file is truncated after a process restart. Design temp-write, validation, atomic replacement and durability expectations.

## IO-05 · Deserialization gadget
A serialized payload from an external source executes an unexpected class hook. Plan containment and format migration.
