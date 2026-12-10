# Phase 6 — Infrastructure as Code and configuration management

See the [detailed phase guide](../DETAILED-GUIDES.md#phase-6--infrastructure-as-code-and-configuration) for Terraform, CloudFormation, Ansible, state, drift and teardown examples.

Infrastructure as Code (IaC) makes desired infrastructure reviewable, repeatable and testable. Declarative tools calculate a change plan from configuration and state; imperative scripts directly issue operations. Both need safe credentials, scope, review and failure recovery.

## Terraform workflow

Initialize providers, validate configuration, format files, create a plan, review actions and apply only an approved plan. State maps configuration addresses to real resources and can contain sensitive values. Store remote state in a secured backend with encryption, access controls, versioning and supported locking. Never commit state or credentials. Protect state migration and resource refactoring with backups and reviewed plans.

Use modules for coherent reusable units, pin provider/module versions within a tested range, separate environments/accounts deliberately, and avoid treating workspaces as a full security boundary. Import existing resources carefully and check for drift. Add linting and policy/security scanning in CI; validate with disposable accounts or mocks where appropriate.

CloudFormation is AWS-native stack provisioning with change sets, drift detection and StackSets. AWS CDK synthesizes CloudFormation from general-purpose languages. Ansible configures hosts with idempotent playbooks and roles; Packer/EC2 Image Builder create machine images. Choose tools based on lifecycle ownership and team skill, not ideology.

## Practical assessment

Provision a small local or low-cost isolated resource only after estimating cost and writing cleanup. Review a plan, simulate drift, apply, and prove deletion. AWS resource labs must be supplemented with region, price verification date, IAM permissions, charge risks and deletion checks before execution.

## References

Terraform: <https://developer.hashicorp.com/terraform/docs> · CloudFormation: <https://docs.aws.amazon.com/AWSCloudFormation/latest/UserGuide/> · Ansible: <https://docs.ansible.com/>
