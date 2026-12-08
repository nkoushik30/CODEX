# Python engineering assessment solutions

1. It binds pip to the chosen interpreter and avoids PATH mismatch.
2. A virtual environment isolates installed Python packages; it is not OS/process/network security isolation.
3. Module execution establishes package context differently and usually supports relative imports; use a declared package entry point.
4. Source revision, Python/dependency versions, data/model/prompt version, configuration, hardware and evaluation protocol.
5. It isolates provider-specific authentication, payloads and errors and enables deterministic fakes.
6. Use finite connect/read and overall deadlines, bounded transient retries, backoff and a strict attempt count.
7. Invalid input, authentication/authorization failures and most malformed responses are permanent until corrected; retry policy depends on provider semantics.
8. JSON validity does not establish business/schema validity; generated content is untrusted and can violate contract.
9. Unit tests isolate deterministic logic; contract tests check an integration boundary; integration tests include real collaborating components.
10. Model wording can vary while satisfying the task; assert schema, constraints, task metrics and curated behavior instead.
