# MongoDB scenarios

## MONGO-01 · Growing embedded array
Unbounded activity records grow a document and slow writes. Redesign storage/lifecycle.

## MONGO-02 · Duplicate unique key after race
Application pre-check passes on two servers and both insert. Enforce at database boundary.

## MONGO-03 · Shard hot key
One tenant overwhelms a shard due to chosen shard key. Measure and redesign with routing impact.

## MONGO-04 · Stale read after acknowledged write
Read preference returns old replica data. Define consistency contract.

## MONGO-05 · Retry after ambiguous write
Connection drops after server may commit. Prevent duplicate business action.
