# Amazon Bedrock

Amazon Bedrock provides managed access to foundation models and generative AI building blocks, including inference, guardrails, knowledge bases and agents. Model/feature availability, entitlements, quotas and pricing vary by region and change over time; verify current AWS documentation before architecture decisions.

## Inference and security

Select model by task evaluation, latency, context, cost, supported region and terms. InvokeModel/streaming paths need scoped IAM, request validation, concurrency/quota handling, explicit timeouts/cancellation and audit. Use VPC endpoints where supported. Minimize sensitive prompt logging and set retention/access policy. Version model ID, inference parameters and prompt template.

## RAG and agents

Knowledge Bases combine source sync, chunking, embeddings, retrieval and model generation; define metadata ACL, freshness, deletion propagation and evaluate retrieval/groundedness. Guardrails need policy coverage, false-positive/negative review and adversarial tests. Agents/action groups expose tools; enforce identity, authorization, idempotency, budgets and human approval in application code. Treat model/tool outputs as untrusted.

## Cost and rollout

Estimate input/output token distributions, retries, retrieval calls, tool invocations, caching and provisioned/throughput options. Track cost per useful task and per cohort. Use fixed evaluation suite for quality, safety, citations and format; stage model/prompt/index/guardrail changes with rollback. Handle throttling through bounded retry and queue policy.

## References

- [Amazon Bedrock User Guide](https://docs.aws.amazon.com/bedrock/latest/userguide/what-is-bedrock.html)
- [Bedrock Guardrails](https://docs.aws.amazon.com/bedrock/latest/userguide/guardrails.html)
- [Knowledge Bases](https://docs.aws.amazon.com/bedrock/latest/userguide/knowledge-base.html)
- [Bedrock pricing](https://aws.amazon.com/bedrock/pricing/)
