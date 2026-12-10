# Phase 5 — Continuous Integration and Continuous Delivery

See the [detailed phase guide](../DETAILED-GUIDES.md#phase-5--cicd) for pipeline stages, OIDC, artifacts, rollout and rollback examples.

A delivery pipeline is a controlled path from reviewed source to a known artifact and deployment. Continuous integration keeps changes small and validates them frequently. Continuous delivery keeps a releasable artifact ready; continuous deployment automatically releases changes that pass policy.

## Pipeline stages

1. Checkout a specific revision with minimal token permissions.
2. Install pinned tooling/dependencies and restore cache safely.
3. Run formatting, static checks, unit tests and security scans.
4. Build one immutable artifact; attach commit/version metadata and, where practical, provenance/SBOM.
5. Publish to a controlled registry and promote that artifact by digest.
6. Deploy with health checks, observability, approval policy and a tested rollback.

A cache speeds up work but is not a trusted artifact source. Protect cache keys and avoid sharing caches across untrusted forks. Store credentials in a secrets manager or use federation; GitHub Actions OIDC can exchange a workflow identity token for short-lived AWS credentials. Restrict trust conditions and grant only required actions.

Jenkins uses a controller/agent model and Pipeline-as-Code through a Jenkinsfile. Protect controller credentials and plugins, isolate agents, and do not execute untrusted PR code on privileged agents. GitHub Actions uses workflows, jobs, steps and runners; reusable workflows and required environments support reuse and deployment controls. AWS CodePipeline/CodeBuild/CodeDeploy are AWS-native options; select based on integration, governance and operational ownership.

## Practical assessment

Create a pipeline for a small application that tests on pull requests, builds once, publishes a versioned artifact, and deploys only from a protected branch. Demonstrate failed tests block release and describe rollback. Do not attach production credentials to a learning workflow.

## References

GitHub Actions: <https://docs.github.com/actions> · Jenkins: <https://www.jenkins.io/doc/book/pipeline/> · AWS CI/CD guidance: <https://docs.aws.amazon.com/prescriptive-guidance/latest/>
