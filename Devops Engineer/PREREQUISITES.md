# Prerequisites and safe lab setup

## Baseline knowledge

Comfort with a terminal, basic programming constructs, HTTP requests, and reading configuration files is enough to begin. Review programming fundamentals as needed; do not delay Linux and Git practice until you know a particular language deeply.

## Recommended workstation

- Supported Ubuntu LTS or another maintained Linux distribution; Windows users can use WSL2.
- Git, OpenSSH client, Python 3 with `venv`, Docker Engine/Desktop and Compose plugin.
- A code editor, browser, and a GitHub account with multifactor authentication.
- Optional later: AWS CLI v2, Terraform, `kubectl`, kind, Helm, `jq`, ShellCheck.

Install tools from their official vendor pages. Check current support, signature/checksum guidance, and version requirements at installation time. Avoid copying one-line installers into privileged shells without inspecting them.

## AWS lab guardrails

Use a dedicated learning account where possible, root MFA, a billing alarm/budget, temporary role credentials, and least-privilege access. Never use root credentials for routine work. Do not commit credentials or state files. AWS budgets and alerts are notifications, not hard spending caps.

AWS labs are intentionally deferred until a module provides a region, permissions, price check date, resource list, and teardown verification. Managed Kubernetes, NAT Gateways, load balancers, databases, and persistent volumes can charge continuously. Verify live pricing before creation, set a short lab window, and delete resources in dependency order.

## Local validation setup

```bash
python3 --version
git --version
docker version
docker compose version
python3 -m venv .venv
. .venv/bin/activate
```

Docker availability depends on the host's daemon configuration. If Docker is unavailable, continue with Linux, Git, Python and networking exercises; do not treat a failed daemon check as a reason to skip the phase.
