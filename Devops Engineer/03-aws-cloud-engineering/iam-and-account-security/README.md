# IAM and account security

**Priority:** P0 · **Goal:** grant a principal only the actions and resources required for a task.

## Policy evaluation

IAM policies are JSON statements with effect, action, resource and optional condition. An explicit deny overrides allows. Identity-based policies attach permissions to identities; resource policies grant access through a resource; trust policies determine who may assume a role. SCPs set maximum permissions in an AWS Organization and do not grant permissions. Permission boundaries also limit identity permissions; they do not grant them.

Roles provide temporary credentials through STS. Use roles for workloads, cross-account access and federated humans. OIDC federation can let a CI system assume a narrowly scoped role without storing long-lived AWS keys. Constrain audience, repository/branch or other verified claims in the trust policy, then scope permissions to specific resources and actions.

## Review process

Start from an explicit task. Identify caller, resource, API actions, region/account and required condition context. Use policy simulation/access analyzer where appropriate, then test in a nonproduction account. Review CloudTrail for observed use and remove unused grants. Wildcards require a written reason and boundaries.

## Practical task

Draft a read-only policy for a single named S3 bucket prefix; explain list-vs-object permissions and the resource ARN forms. Add a condition only when its context key is supported for the action. Do not use an admin policy as a diagnostic shortcut.

## References

IAM User Guide: <https://docs.aws.amazon.com/IAM/latest/UserGuide/> · IAM policy evaluation: <https://docs.aws.amazon.com/IAM/latest/UserGuide/reference_policies_evaluation-logic.html> · IAM Access Analyzer: <https://docs.aws.amazon.com/IAM/latest/UserGuide/what-is-access-analyzer.html>
