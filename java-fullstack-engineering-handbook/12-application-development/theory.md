# Frontend Application Development

A frontend application coordinates routes, user input, remote data, local state, accessible interaction and failure handling. Start from user tasks and data ownership; choose abstractions after the flow is clear. The browser is an unreliable client: requests can fail, complete out of order, be retried or return stale data.

## Structure and state ownership

Separate route/view composition, domain interaction, data-access boundaries and reusable presentation. Keep state closest to its owner: transient form state belongs with the form, shareable filters may belong in the URL, and cross-route server data needs a deliberate cache/invalidation policy. Avoid duplicating the same fact in component state, URL and server cache without a synchronization rule. Model loading, empty, success and error states explicitly.

## Forms and API interaction

Use native labels and inputs, preserve keyboard behavior and surface errors adjacent to fields with a summary for longer forms. Client validation improves feedback but server validation owns trust. Prevent duplicate submissions, represent pending/failed/success states, and make retries safe for the operation. Parse status and response shape deliberately; never assume every successful response has JSON. Cancel obsolete reads and guard against stale results. Treat URL, storage and API values as untrusted.

## Navigation, accessibility and security

Use links for navigation and buttons for actions. Preserve focus on route transitions and dialogs, provide loading announcements where needed, and test keyboard-only flows and zoom/reflow. Avoid unsafe HTML insertion; keep secrets out of client bundles and browser storage. Apply authorization on the server and protect state-changing requests against CSRF where cookie authentication is used. Production readiness includes error reporting without sensitive payloads, performance budgets, source-map policy and rollback.

## Architecture and validation

Use a thin view over well-named domain operations rather than a generic framework of wrappers. Add integration tests around user-visible flows and contract tests for API boundaries; unit tests alone cannot prove focus or browser behavior. References: [React: Thinking in React](https://react.dev/learn/thinking-in-react), [MDN form validation](https://developer.mozilla.org/en-US/docs/Learn_web_development/Extensions/Forms/Form_validation), [WAI forms tutorial](https://www.w3.org/WAI/tutorials/forms/), [OWASP HTML5 Security](https://cheatsheetseries.owasp.org/cheatsheets/HTML5_Security_Cheat_Sheet.html).

The lab demonstrates a framework-independent submission state machine with duplicate-submit protection. It does not implement a UI, transport or server contract.
