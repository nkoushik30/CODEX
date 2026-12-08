# State Management for Frontend Applications

State management is the ownership and transition policy for values that affect an application. The goal is to make updates predictable and data fresh enough for the user task, not to place every value in a global store.

## Classify state by lifetime and authority

Ephemeral UI state (open menu, draft input) belongs near its component. Navigation state (filters, selected tab) may belong in the URL when it should be shareable, reloadable or participate in browser history. Server state is authoritative remotely and has loading, freshness, invalidation and mutation concerns. Derived state should usually be computed rather than stored twice. Persistent client preferences require explicit schema/versioning and privacy decisions.

## Transitions and ownership

Reducers centralize related transitions as `(state, action) -> nextState`; actions should describe intent and preserve invariants. Normalize relational collections when updates by id are common, and keep stable identity. Immutable updates make changes observable but do not mean deep cloning everything. Avoid stale snapshots in asynchronous handlers: functional updates or request identities can coordinate concurrent changes. A single value should have one authoritative owner or a documented synchronization rule.

## Server cache and optimistic updates

A data cache needs keys that include all response dimensions, freshness rules, invalidation after mutation and protection against cross-user reuse. Optimistic updates improve responsiveness but need rollback or reconciliation and idempotent server semantics. Cancellation prevents wasted work; it does not guarantee the server stopped processing. Persisted browser data is untrusted and may be stale or sensitive.

## Debugging and testing

Inspect transitions and ownership boundaries before adding global state. Test reducers as pure functions, then test integrated user flows for loading/error/freshness and navigation behavior. Measure rerenders and network behavior before optimizing. References: [Redux style guide](https://redux.js.org/style-guide/), [React state management](https://react.dev/learn/managing-state), [TanStack Query guide](https://tanstack.com/query/latest/docs/framework/react/overview), [OWASP HTML5 Security](https://cheatsheetseries.owasp.org/cheatsheets/HTML5_Security_Cheat_Sheet.html).

The lab demonstrates an immutable normalized entity reducer and duplicate update behavior; it does not implement a shared cache or persistence layer.
