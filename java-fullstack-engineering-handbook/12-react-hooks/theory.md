# React Hooks for Full Stack Applications

Hooks let function components use React state, context, refs and lifecycle-like synchronization. They are APIs with rules: call hooks unconditionally at the top level of a component or custom hook, and keep render pure. Hooks are not a substitute for understanding ownership, effects and asynchronous races.

## State and render

`useState` stores local state; updates schedule a render and may be batched. Functional updates (`setCount(n => n + 1)`) are needed when next state depends on prior state. State is a render snapshot: an event handler closes over values from the render that created it. Avoid mutating arrays/objects in place; create new values so React can detect updates. Use a reducer when transitions are coupled or easier to express as explicit actions.

## Effects, refs and cleanup

`useEffect` synchronizes with external systems after render: subscriptions, timers, browser APIs or network work. It should not be used to derive data that can be calculated during render. Dependencies describe values captured by the effect; omitting one can create stale closures. Cleanup runs before an effect is re-established and on unmount. Abort obsolete requests and guard against late responses. `useLayoutEffect` runs before paint and should be reserved for layout synchronization that cannot wait.

`useRef` stores a mutable value that persists across renders without triggering a render, often for DOM nodes or imperative handles. Do not use it to hide state that affects visible output. Context shares values through a subtree; frequent broad context updates can rerender many consumers.

## Custom hooks and performance

A custom hook composes behavior and must follow hook call rules. `useMemo` and `useCallback` cache computations/references as performance tools, not semantic guarantees. Measure before adding them; incorrect dependencies create stale values. Keep state near its owner, split unrelated state, and use stable keys for lists. Prefer accessible native markup and framework-supported escaping; hooks do not make unsafe DOM insertion safe.

## Testing and evidence

Test observable behavior: rendered state, user interaction, cleanup and async completion order. StrictMode may intentionally re-run effects in development to surface unsafe side effects. The small fixture tests a pure request-state reducer used as a hook building block; it does not mount React or validate browser behavior. References: [React: Rules of Hooks](https://react.dev/reference/rules/rules-of-hooks), [React: useState](https://react.dev/reference/react/useState), [React: useEffect](https://react.dev/reference/react/useEffect), [React: You Might Not Need an Effect](https://react.dev/learn/you-might-not-need-an-effect).
