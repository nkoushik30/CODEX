# Python engineering scenarios

Use synthetic fixtures. For each case, deliver a minimal reproduction, evidence, fix, regression test, operational impact and cleanup note.

1. **Implementation:** turn a notebook text-cleaning function into a packaged CLI and service module with validation and tests.
2. **Automation:** a scheduled dataset job runs under a different environment than a developer laptop; identify interpreter, path, locale and dependency causes.
3. **Production troubleshooting:** the model endpoint times out intermittently and costs spike after retry logic was introduced; trace attempts and bound retries.
4. **Security and reliability:** logs contain raw prompts and a provider token appears in a traceback; rotate the token, reduce data exposure and add regression tests.
5. **Advanced production:** support two model providers behind a typed adapter, per-tenant budgets, circuit breaking, schema validation, canary rollout and rollback without leaking tenant data.

Complete scenario solution notes are in [SOLUTIONS.md](SOLUTIONS.md). These are hypothetical learning cases, not claims about a real company.
