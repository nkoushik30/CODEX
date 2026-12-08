# Frontend Testing

Frontend tests should verify user-visible behavior at the right boundary: pure logic, rendered components, browser integration and end-to-end workflows. The browser has native semantics and asynchronous scheduling that a unit test cannot fully reproduce.

## Test layers

Unit-test formatters, reducers and validation logic without DOM. Component tests render a component, query by role/label/text and exercise user events; avoid coupling to implementation state. Browser/E2E tests cover navigation, focus, layout and critical user paths in real engines. Contract tests verify API shape independently. A good suite balances feedback speed and confidence rather than maximizing one test type.

## Accessibility and async behavior

Prefer queries by accessible role/name and test keyboard-only interaction, focus order, visible focus, form labels/errors, dialog focus restoration and live announcements. Test narrow viewports, zoom/reflow and browser-specific behavior for critical flows. Await observable conditions such as a result appearing; do not use arbitrary sleeps. Stub external APIs at a boundary and test status/error/timeout outcomes. Avoid making every test depend on a production service.

## Reliability and tooling

Use isolated test data, deterministic clocks/randomness and cleanup. Playwright can test multiple browser engines, navigation, network interception and screenshots; screenshots need stable layout/fonts and should complement semantic assertions. Avoid brittle selectors based on CSS classes or DOM nesting. CI should preserve traces/screenshots on failure and distinguish application failures from browser/environment failures. References: [Testing Library principles](https://testing-library.com/docs/guiding-principles/), [Playwright docs](https://playwright.dev/docs/intro), [WAI-ARIA Authoring Practices](https://www.w3.org/WAI/ARIA/apg/), [WCAG 2.2](https://www.w3.org/TR/WCAG22/).

The lab tests a browser-independent form validation contract. Playwright is present but Chromium is absent, so no browser/render/accessibility run is claimed.
