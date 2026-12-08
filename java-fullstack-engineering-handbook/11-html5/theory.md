# HTML5 for Full Stack Applications

HTML structures content and communicates meaning to browsers, assistive technology, search engines and automation. Semantic markup improves navigation and accessibility; valid forms and native controls reduce custom behavior. This chapter covers document structure, semantic elements, forms/validation, media, responsive viewport, storage, accessibility, security boundaries and progressive enhancement.

## Semantics and forms

Use landmarks (`header`, `nav`, `main`, `footer`) and headings in a logical hierarchy. Choose buttons for actions and links for navigation. Associate labels with controls, use appropriate input types, set required/autocomplete attributes and provide clear errors. Browser validation improves usability but server validation remains authoritative. Native controls often provide keyboard and assistive behavior that custom widgets must recreate.

## Media, storage and accessibility

Use responsive images and dimensions to limit layout shift; provide text alternatives that reflect image purpose. Captions/transcripts support audio/video access. Test keyboard navigation, focus visibility, color contrast and screen-reader landmarks. Local/session storage is accessible to same-origin script and must not hold bearer secrets. Data attributes are not a security boundary.

## Security and progressive enhancement

Escape untrusted output in context, use CSP and avoid unsafe inline script. Restrict external resource sources and validate links/URLs. Provide core content and form behavior that remains understandable when scripts fail. Test multiple viewport sizes and actual assistive technology when release-critical. The fixture is a static page parsed by Python's standard HTML parser; it is not a browser or accessibility audit. References: [WHATWG HTML Living Standard](https://html.spec.whatwg.org/), [MDN HTML](https://developer.mozilla.org/en-US/docs/Web/HTML), [WAI accessibility basics](https://www.w3.org/WAI/fundamentals/accessibility-intro/).
