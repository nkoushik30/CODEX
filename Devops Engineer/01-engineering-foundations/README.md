# Phase 1 — Engineering foundations

This phase builds the operating-system, networking, collaboration and automation skills used in every later AWS and platform task. Work locally; do not require an AWS account.

## Modules

- [Linux administration](linux-administration/README.md)
- [Networking](networking/README.md)
- [Git and GitHub](git-and-github/README.md)
- [Scripting and configuration](scripting-and-configuration/README.md)

## Learning outcomes

By the end, explain the path from a process opening a socket to a remote service response; inspect process, filesystem and log state; collaborate through reviewed Git changes; and write repeatable scripts that validate input, report errors and avoid unsafe side effects.

## Suggested order and checkpoints

1. Linux files, permissions, processes, services and logs.
2. IP addressing, routing, DNS, TCP, TLS and HTTP.
3. Git commits, branches, merge/rebase, recovery and review.
4. Bash/Python, JSON/YAML and idempotent automation.

At each checkpoint, keep a short command log with expected and observed output. Practice safely in a disposable directory or local VM. Never test destructive commands against a host you do not own.

## Phase assessment

Given a local web service that fails to start, show how you would inspect its exit status, service logs, listening sockets, DNS/route path and recent source/config changes. Explain what each observation proves and what it does not prove. Then make a reviewed fix and demonstrate a rollback.
