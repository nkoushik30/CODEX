# React rendering, state and server data

A React render receives a snapshot of props and state. Calling a setter schedules a render rather than modifying variables in the current closure. Use functional updates where new state depends on the prior value. Components should render from inputs without side effects. Effects synchronize with outside systems, so provide cleanup for requests and subscriptions. Development Strict Mode can rerun setup and cleanup to expose unsafe assumptions. List keys should identify stable data records across updates.

Keep ephemeral form state close to the form. Lift useful shared state to its common owner, use Context for appropriately scoped shared values and use a server-state library when cache invalidation and concurrency justify it. Redux Toolkit suits complex client transitions. TanStack Query can manage server snapshots, stale time, caching, invalidation and request deduplication. Do not store credentials in globally readable client storage without assessing the application's threat model. Use route state to express shareable navigation and handle loading, errors and not found distinctly.

## Interview and revision

Predict what two `setCount(count + 1)` calls within one render's handler do and why updater functions differ.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [React state as a snapshot](https://raw.githubusercontent.com/reactjs/react.dev/main/src/content/learn/state-as-a-snapshot.md)
- [MDN accessibility principles](https://raw.githubusercontent.com/mdn/content/main/files/en-us/web/accessibility/guides/understanding_wcag/index.md)
