# SOLID principles scenarios

## SOLID-01 · Rule change touches every caller
A pricing change requires edits across controllers, adapters and jobs. Find misplaced policy and define an owning abstraction.

## SOLID-02 · Subclass violates retry contract
A storage subclass silently retries non-idempotent writes. Test Liskov expectations and redesign.

## SOLID-03 · Fat interface blocks adapter
A read-only reporting client must implement all write operations. Split the client contract.

## SOLID-04 · Premature plugin framework
A stable single discount rule is wrapped in factories, registries and reflection. Remove unjustified indirection.

## SOLID-05 · Infrastructure controls domain rule
Domain service constructs a concrete SQL repository and embeds query-specific policy. Reverse dependency where useful.
