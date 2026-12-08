# JavaScript for Full Stack Applications

JavaScript runs in browsers and server runtimes, but this module focuses on the browser-facing language and its boundaries. It explains values and coercion, lexical scope, closures, objects, modules, asynchronous work, DOM safety and web platform APIs. The included fixture is a dependency-free query-state parser: it demonstrates explicit input validation, stable URL serialization and allowlisted state. It does not simulate a browser or replace framework guidance.

## Values, types and control flow

JavaScript has primitive values (including `undefined`, `null`, `bigint` and `symbol`) and objects. Variables declared with `const` cannot be rebound, but referenced objects may still be mutated; use immutable update patterns when change ownership should be visible. `let` is block-scoped. Avoid `var` in new code because function scope and hoisting obscure initialization order. Prefer strict equality (`===`) and explicit conversion at boundaries. `NaN` is not equal to itself; use `Number.isNaN`. Truthiness is not validation: `0`, empty string and `false` may all be legitimate input.

## Functions, closures and modules

Functions are values. A closure retains references to its lexical environment, which is useful for encapsulation and event handlers but can also retain large objects longer than intended. ES modules provide explicit imports/exports and module scope. Keep side effects at clear entry points, and avoid cyclic dependencies that make initialization order difficult to reason about. In browsers, use `type="module"`; in Node, choose and document the module format rather than mixing CommonJS and ESM assumptions.

## Asynchronous execution

Promises represent eventual completion or failure. `async` functions return promises; `await` pauses that function, not the whole JavaScript thread. Handle rejection deliberately and use `Promise.all` only when the operations are independent and failing the group is acceptable. The event loop processes synchronous work before queued promise reactions; long CPU work still blocks a browser main thread. Add cancellation/timeouts where requests can outlive the view, and guard against stale responses overwriting newer state.

## Browser integration and security

Use semantic HTML as the interface contract; JavaScript should enhance it. Query and update DOM nodes through APIs, preserve keyboard semantics and clean up listeners. Treat URL, form, storage, network and postMessage values as untrusted. Prefer `textContent` for text; inserting untrusted strings through `innerHTML` creates an injection boundary. Validate server-side regardless of client validation. Do not store secrets in browser storage. Avoid logging tokens or personal data. For network calls, check `response.ok`, handle aborts and surface actionable error states.

## Maintainability and verification

Separate parsing/validation from DOM effects so behavior can be tested without a browser. Test empty, malformed, repeated and boundary inputs; include keyboard and screen-reader checks in browser-level verification. Measure performance on representative devices before optimizing. References: [ECMAScript specification](https://tc39.es/ecma262/), [MDN JavaScript Guide](https://developer.mozilla.org/en-US/docs/Web/JavaScript/Guide), [MDN event loop](https://developer.mozilla.org/en-US/docs/Web/JavaScript/Event_loop), [OWASP DOM based XSS prevention](https://cheatsheetseries.owasp.org/cheatsheets/DOM_based_XSS_Prevention_Cheat_Sheet.html).
