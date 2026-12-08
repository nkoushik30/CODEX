# Pull requests and GitHub repository security

**Priority:** P0 · **Prerequisites:** Git branches and review. **Goal:** use hosted collaboration controls to reduce code, credential and deployment risk.

## Pull request quality

A pull request (PR) packages a proposed change for review. Good context includes problem, design, tests, risk, migration/rollout, monitoring and rollback. Keep diffs focused; large unrelated changes hide defects. Review source and generated configuration, secret exposure, dependency changes, permissions, deployment impact and cost. CI results provide evidence for the exact revision tested; required checks should apply to the merge result under repository policy.

Use code owners or explicit reviewers for sensitive paths. Required approvals and branch protection can prevent direct unreviewed changes, but administrators/bypass actors and workflow permissions must be considered. A merged PR is not proof the deployment succeeded; verify the running version and user-facing behavior.

## Repository and branch controls

Protect default/release branches with required checks, reviews, signed commits or linear history where appropriate, and restrict force pushes/deletion. Configure CODEOWNERS for critical files such as workflows, infrastructure and auth. Use least privilege for repository roles and audit app installations. Dependabot/security alerts and secret scanning are useful signals, not proof of safety.

## GitHub Actions security

Workflow tokens should receive only required permissions; set restrictive defaults and elevate per job when needed. Pin third-party actions to immutable commit SHAs when the organization's policy requires supply-chain integrity, and review updates. Avoid exposing secrets to untrusted pull-request code from forks. Use protected environments and approvals for deployment. OIDC federation can issue short-lived cloud credentials; constrain trust to expected repository, workflow, branch/environment and audience claims, and scope the role narrowly.

Treat artifacts, caches and workflow outputs as possible data-exfiltration paths. Do not interpolate untrusted event content directly into shell commands; quote and validate inputs or use environment variables with safe handling. Separate build/test jobs for untrusted contributions from privileged release jobs.

## Credential incident

If a secret is committed, immediately revoke/rotate it; deletion in a later commit does not remove it from history, forks, logs or cached artifacts. Identify exposure scope and access, inspect workflow logs/artifacts, follow incident policy, then clean history only with repository-owner coordination. Prevention includes secret scanning, short-lived credentials and review of changes to workflows.

## Practical tasks

1. Create a local PR checklist covering tests, security, migration, rollback, logs and cost; review a sample infrastructure diff.
2. Inspect a GitHub Actions workflow and reduce its token permissions to least privilege; explain each required permission.
3. Threat-model a workflow triggered by untrusted pull requests and design a safe separation from deployment credentials.

## References

[GitHub protected branches](https://docs.github.com/repositories/configuring-branches-and-merges-in-your-repository/managing-protected-branches), [Actions security hardening](https://docs.github.com/actions/security-for-github-actions/security-guides/security-hardening-for-github-actions), [OIDC in AWS](https://docs.github.com/actions/deployment/security-hardening-your-deployments/configuring-openid-connect-in-amazon-web-services). External pages returned HTTP tunnel 403; current GitHub controls were not verified.
