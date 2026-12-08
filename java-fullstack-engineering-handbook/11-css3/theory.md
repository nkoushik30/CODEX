# CSS3 for Full Stack Applications

CSS controls presentation while HTML provides structure and JavaScript behavior. Maintain readable cascade, responsive layouts and accessibility across real device sizes. This chapter covers selectors, specificity, cascade/layers, box model, flexbox, grid, responsive media queries, custom properties, typography, motion, focus states and performance.

## Layout and responsive design

Use Grid for two-dimensional layout and Flexbox for one-dimensional alignment. Prefer intrinsic sizing and responsive constraints over fixed pixel layouts. Mobile-first breakpoints should follow content needs, not device brand names. Avoid layout that depends on visual order differing from DOM order. Test zoom, narrow widths and long text. Use logical properties for writing modes/direction where appropriate.

## Cascade and maintainability

The cascade considers origin, importance, layer, specificity and source order. Keep selectors low-specificity and scoped; avoid escalating `!important`. Custom properties centralize design tokens but still need contrast/accessibility checks. Component styles should not leak globally. Remove unused CSS and avoid expensive selector/layout patterns measured to matter.

## Accessibility and performance

Visible focus, sufficient contrast, reduced-motion preferences and text reflow are core behavior. Do not convey state by color alone. Use `prefers-reduced-motion` for animations and respect user preference. Avoid unnecessary layout thrashing and large render-blocking stylesheets; measure before optimization. The fixture is a static CSS excerpt checked for a few declared accessibility patterns, not browser rendering. References: [MDN CSS](https://developer.mozilla.org/en-US/docs/Web/CSS), [W3C CSS](https://www.w3.org/Style/CSS/), [WCAG 2.2](https://www.w3.org/TR/WCAG22/).
