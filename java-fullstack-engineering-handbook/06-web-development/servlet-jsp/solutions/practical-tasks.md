# Servlets and JSP practical task solutions

1. **Solution outline:** Show init once, concurrent service calls, destroy on shutdown; keep request data local and resources owned/closed explicitly.
2. **Solution outline:** Build a view model in a service/controller boundary; keep JSP for rendering only.
3. **Solution outline:** Authenticate identity at the boundary; authorize every protected operation and test anonymous, allowed and denied paths.
4. **Solution outline:** Use Secure, HttpOnly, SameSite as required; rotate after login, expire appropriately and avoid sensitive session payloads.
5. **Solution outline:** Use context-aware output escaping such as JSTL c:out; validate input, and do not insert untrusted content into script context.
6. **Solution outline:** Use framework-supported CSRF token and validate origin/token server-side; never rely on GET for a state change.
7. **Solution outline:** Return explicit status and UTF-8 type; set cache policy according to sensitivity and avoid ambiguous defaults.
8. **Solution outline:** Move per-request state to local/request scope; shared fields must be immutable or synchronized with a defined concurrency contract.
9. **Solution outline:** Map error categories to safe responses; log correlation ID and details internally without stack trace/path disclosure.
10. **Solution outline:** Use a compatible container to test routing, filters, session cookies, error mapping and concurrent requests.
11. **Solution outline:** Evaluate runtime support, team skills, accessibility, deployment and maintenance cost; avoid treating technology choice as universal.
12. **Solution outline:** It parses web.xml and checks template escaping conventions only; it does not compile or run against a servlet container.
