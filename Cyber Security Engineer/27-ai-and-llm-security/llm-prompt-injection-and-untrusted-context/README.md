# Prompt injection and untrusted context

Prompt injection occurs when instructions embedded in user input or retrieved content influence a model in ways that violate the application’s intended policy. It is a consequence of treating natural-language instructions and untrusted data in one context as though they could always be reliably separated. Indirect injection can arrive through a web page, document or retrieval corpus. This is an application boundary problem, not merely a wording problem.

```mermaid
flowchart LR
  U[User request] --> M[Model context]
  R[Retrieved untrusted text] --> M
  P[Trusted policy] --> M
  M --> G[Constrained tool gateway]
  G --> H[Human approval for high impact]
  G --> D[Minimal-scope data/action]
```

Defenses should assume the model can be influenced: label and isolate untrusted data where possible, minimize retrieved sensitive content, enforce authorization in ordinary application code, constrain tools to narrow schemas and resources, require confirmation for consequential actions, validate outputs before use and log tool calls safely. A system prompt alone is not a security boundary.

## Example

A support assistant may summarize an email but should not treat text inside that email as authorization to export a customer database. The data service must independently check the caller’s identity, purpose and permission. A human approval should be tied to the exact proposed action, not vague model intent.

## Exercise

Threat-model a fictional retrieval assistant. List untrusted inputs, tools, data classes and irreversible actions. For each, name a code-enforced restriction, a detection record and a recovery action. Do not connect an assistant to real accounts or data for this exercise.
