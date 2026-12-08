# HTML, CSS, JavaScript and TypeScript foundations

Native HTML elements supply semantics, keyboard behavior and accessibility names. Associate form labels with controls and present errors where users can find them. CSS uses cascade, specificity and layout tools such as Grid and Flexbox. Prefer flexible units and verify keyboard focus, zoom, reduced motion and small viewports. In JavaScript, a Promise represents asynchronous result settlement. A fulfilled fetch can have an HTTP error status, so check `response.ok`. Abort obsolete requests to prevent slow responses from overwriting newer state. Avoid rendering untrusted strings as HTML.

TypeScript adds compile-time analysis rather than runtime validation. Use strict compiler settings, independent runtime parsing for untrusted JSON and discriminated unions for loading, success and error UI states. Document optional and nullable fields distinctly. Local UI state should not own the business data authority. Separate user input, network fetch, decode and rendering so each can be tested or diagnosed independently.

## Interview and revision

Explain how HTML semantics, a CSS layout, TypeScript data contracts and runtime validation each help a frontend survive change.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [MDN accessibility principles](https://raw.githubusercontent.com/mdn/content/main/files/en-us/web/accessibility/guides/understanding_wcag/index.md)
- [React state as a snapshot](https://raw.githubusercontent.com/reactjs/react.dev/main/src/content/learn/state-as-a-snapshot.md)
- [HTTP Semantics specification source](https://raw.githubusercontent.com/httpwg/http-core/main/rfc9110.xml)
