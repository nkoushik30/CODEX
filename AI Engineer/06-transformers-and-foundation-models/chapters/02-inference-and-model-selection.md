# Foundation-model inference and model selection

**Priority:** P0 · **Prerequisites:** tokenization, attention and evaluation. **Goal:** choose a model for a defined workload and understand inference constraints beyond benchmark scores.

## Inference lifecycle

Inference transforms an input into model output using a specific model artifact or hosted model version, tokenizer/template, decoding configuration and runtime. A request is tokenized, validated against context/input limits, scheduled for compute, executed through model layers, decoded into tokens and postprocessed. Hosted APIs add networking, authentication, provider queueing, rate limits, data-handling terms and version change risks. Record model/provider/version and configuration with evaluation results.

Autoregressive generation repeatedly predicts the next-token distribution conditioned on prior tokens. Greedy decoding chooses the maximum each step; temperature rescales logits before sampling; top-k/top-p restrict candidate mass. These settings alter diversity and error patterns, not factual reliability. A lower temperature does not guarantee truth. Stop sequences and output-token limits bound generation but can truncate structured responses.

## Model choice

Select using a representative task set and explicit constraints: quality, latency percentiles, throughput, context, modalities, tool support, licensing, privacy, deployment control, reliability and total cost. Public leaderboards can be stale, use different prompts/data, or optimize unrelated tasks. Run your own evaluation under the intended prompt, retrieval and tool conditions. A smaller model may win on cost/latency if the task is narrow; a larger model may fail a strict format or privacy requirement.

Open-weight deployment allows more control but shifts responsibility for GPU capacity, patching, licensing, security and operations to the team. Hosted APIs reduce infrastructure work but introduce provider dependency, pricing, rate limits, policy/data terms and possible version drift. Model selection should include exit/migration strategy.

## Performance and memory

Weights consume memory; activations and key/value (KV) cache add runtime memory. KV cache scales with layers, batch, sequence length, hidden/head dimensions and precision. Batching improves accelerator utilization but can increase queue latency and memory; dynamic batching trades waiting against throughput. Quantization reduces weight/cache memory with possible task-quality degradation. Speculative decoding and optimized attention can improve performance under specific hardware/model combinations.

Measure time-to-first-token, inter-token latency, total latency, throughput, concurrency, error rate and cost per successful task. A single average hides tail latency. Include prompt length and generated length in measurements; tokenizer and template changes alter workload. Warm and cold-start behavior can differ.

## Hosted API reliability

Use finite connect/read and overall deadlines, bounded concurrency, provider-aware rate-limit handling and safe retries. A request timeout may occur after the provider processed and billed the request. Avoid retry storms; use backoff/jitter and idempotency where supported. Validate structured output and have a safe fallback or escalation path. Track provider/model version, request ID, token usage and outcome while minimizing prompt logging.

## Practical tasks

1. Compare two models on a versioned evaluation set, including quality, structured-output success, latency percentiles, context and estimated cost.
2. Vary temperature/top-p on an appropriate creative task and a constrained extraction task; explain why a setting is task-dependent.
3. Estimate memory for weights and KV cache from a documented model shape; compare quantized/full-precision trade-offs.
4. Simulate timeout and rate limit with a fake provider; prove retries are bounded and errors are normalized.

## Assessment

1. What configuration belongs in an inference experiment record?
2. Why does temperature not guarantee factuality?
3. What determines KV-cache memory growth?
4. Why can batching improve throughput but worsen latency?
5. What makes a public benchmark insufficient for model selection?
6. Compare hosted API and open-weight operational responsibilities.
7. Why can retrying a timed-out request increase cost?
8. What is time-to-first-token?
9. Why measure tail latency?
10. What should happen when generated structured output is invalid?

## Key notes

- Model, tokenizer, template and decoding config form one inference setup.
- Tokenization affects cost, context and latency.
- Decoding controls diversity, not factuality.
- Context windows include prompt and output tokens.
- Evaluate with representative task data.
- Track version and provider changes.
- Open weights transfer operations/security responsibility to the team.
- Hosted APIs add dependency, terms and pricing risks.
- KV cache trades memory for incremental generation speed.
- Quantization requires quality/latency measurement.
- Batching affects throughput and tail latency.
- Measure time-to-first-token and inter-token latency.
- Timeouts may happen after remote work completes.
- Bound retries, concurrency and token budgets.
- Avoid raw prompt logging without a reviewed need.

## References and research status

[Hugging Face text generation](https://huggingface.co/docs/transformers/generation_strategies), [vLLM docs](https://docs.vllm.ai/), and each provider's current model/pricing/data terms. Network requests returned HTTP tunnel 403; no model or API was run and no live pricing/version was verified.
