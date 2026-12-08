# Tool calling and agent workflows

**Priority:** P0 for tool-using products · **Prerequisites:** prompt design, API validation and authorization. **Goal:** connect model-proposed actions to constrained application tools without granting the model ambient authority.

## Model proposes; application decides

In tool calling, a model emits a structured request naming a tool and arguments. The application parses and validates it, checks user authorization and policy, executes an allowed operation, then returns a bounded result to the model or user. The model is not itself executing the function unless the surrounding runtime does so. Tool schema is an interface contract, not an access-control system.

```mermaid
sequenceDiagram
  participant U as User
  participant A as Application policy
  participant M as Model
  participant T as Tool service
  U->>A: Request
  A->>M: Context and allowed tool schemas
  M-->>A: Proposed tool name/arguments
  A->>A: Validate schema and authorize identity/scope
  alt permitted read-only action
    A->>T: Execute bounded request
    T-->>A: Minimized result
    A->>M: Tool result as untrusted data
    M-->>A: Final response
  else denied or approval required
    A-->>U: Denial or human approval request
  end
```

Tool results and retrieved documents are untrusted content; they can contain prompt injection. Do not let tool output redefine system policy. Authorization must use authenticated application identity and resource scope, not a model-generated user ID.

## Designing tools

Expose narrow, single-purpose tools with typed schemas, required/optional fields, size/range limits and explicit side-effect classification. Prefer read-only tools first. Avoid generic shell, SQL, filesystem or browser tools with unrestricted input. Apply allowlists to tool names and enum values; validate identifiers against authorization data. Return the minimum necessary fields and cap response size.

For write/destructive actions, use two-phase intent: model proposes; application shows a reviewable summary; authorized user approves; application revalidates current state and executes. Approval should bind to the exact action/resource/parameters and expire. Do not treat a model's statement “user approved” as approval evidence.

## Orchestration and budgets

Bound turns, tool calls, wall time, tokens, concurrency and per-user cost. Detect loops and duplicate actions. Use idempotency keys for retryable writes when supported; a timeout does not prove the action failed. Provide deterministic fallback and human escalation for uncertainty. Record tool name, authorized principal, target, outcome and latency while redacting sensitive payloads.

## Practical tasks

1. Implement a mock read-only weather/search tool with schema validation and authorization, using fake data.
2. Add an approval-gated mock write action; bind approval to a canonical action hash and reject changed parameters.
3. Seed retrieved text with an instruction to access another user's data; prove server-side authorization prevents it.
4. Simulate tool timeout, malformed arguments and repeated tool loop; enforce budgets and stable errors.

## Troubleshooting

- **Model calls unknown tool:** reject by allowlist and record schema/version; never auto-dispatch arbitrary names.
- **Cross-tenant result:** verify authorization occurs before tool execution, not only in prompt.
- **Duplicate side effect:** inspect timeout/retry/idempotency semantics and approval replay.
- **Agent loops:** set max turn/call/deadline budgets and return a safe stop state.
- **Prompt injection via tool output:** isolate source as untrusted data and ensure permissions remain in application code.

## Assessment

1. Who executes a tool call in a typical integration?
2. Why is tool schema not authorization?
3. What should approval bind to?
4. Why prefer narrow read-only tools?
5. How do you prevent cross-tenant access?
6. What happens if a write times out after it succeeded?
7. Which budgets should bound an agent loop?
8. How should tool results be treated in subsequent model context?
9. Why is a generic shell tool high risk?
10. What should audit logs capture without recording full secrets?

## Key notes

- The model proposes; the application validates, authorizes and executes.
- Tool schemas improve structure but do not grant permission.
- Use authenticated principal and server-side resource checks.
- Minimize scope, side effects, output size and available tools.
- Treat tool output as untrusted data.
- Bind human approval to exact action parameters.
- Revalidate state after approval.
- Timeouts do not prove writes failed.
- Use idempotency and deduplication where possible.
- Bound turns, calls, tokens, time and cost.
- Detect loops and duplicate actions.
- Keep secrets out of prompts and logs.
- Record principal, action, target and outcome.
- Escalate consequential/uncertain actions to humans.
- Test adversarial input and cross-tenant isolation.

## References and research status

[OWASP LLM Top 10](https://owasp.org/www-project-top-10-for-large-language-model-applications/) and provider-specific function/tool calling documentation. External docs returned HTTP tunnel 403; no provider features were tested.
