# Fine-tuning and parameter-efficient adaptation

**Priority:** P1 · **Prerequisites:** transformer fundamentals, evaluation and data governance. **Goal:** decide when adaptation is justified and run a controlled, licensed experiment.

## Prompting, retrieval or fine-tuning?

Prompting changes instructions/context without changing model weights. Retrieval supplies external evidence at inference. Fine-tuning updates some or all model parameters using examples. Use retrieval when facts must be current, attributable or access-controlled; use prompting for clear instruction/task shaping; consider fine-tuning when repeated behavior/style or domain patterns are not achieved economically through prompt/context and an adequate licensed dataset exists. These approaches can combine, but each increases system complexity.

Fine-tuning does not reliably inject a changing database of facts, guarantee correctness or remove safety requirements. It can teach formats, task mappings or style but may memorize training data. Establish a baseline with prompt-only or retrieval before paying for training.

## Full fine-tuning and PEFT

Full fine-tuning updates most/all weights and requires more compute/storage. Parameter-efficient fine-tuning (PEFT) freezes base weights and trains a smaller set of parameters. LoRA injects low-rank trainable matrices into selected weight updates, reducing trainable parameter count. Adapters/prefix/prompt tuning are other methods with different placement and capability trade-offs. Quantized PEFT methods can lower memory but introduce implementation/quality dependencies.

A small adapter is not necessarily portable across arbitrary base-model revisions or tokenizer/config changes. Record exact base model revision, tokenizer, target modules, rank/alpha/dropout, training data, framework versions and merge/serving procedure. Validate after any merge or quantization.

## Data and training process

Training examples need consistent task format, valid rights and privacy, deduplication and held-out evaluation. Split by source/user/time to prevent leakage. Keep safety/format test sets separate. Start with a small pilot, inspect loss and examples, compare against baseline and conduct error analysis. Train/validation curves diagnose optimization but do not establish user success.

Fine-tuning can memorize rare or sensitive strings. Use data minimization, access controls and deletion plans, scan outputs for memorized content, and ensure the base/model license permits use and redistribution. Model weights and adapters are artifacts requiring provenance and vulnerability/security handling.

## Cost and operational decision

Compare training/compute/storage/evaluation and maintenance cost with inference-time prompt/retrieval cost. Include data labeling and refresh when behavior changes. A trained model needs versioned rollout, monitoring, rollback and retraining policy. Training can shift behavior on unrelated tasks; evaluate regressions across the broader suite.

## Practical tasks

1. Write a decision memo comparing prompt-only, RAG and fine-tuning for a changing policy knowledge base.
2. Design a licensed, deduplicated instruction dataset and leakage-safe split for a format-following task.
3. Run a local small-model adapter experiment only if appropriate hardware is available; record base revision, config, quality, memory and latency. Otherwise produce a reproducible experiment specification without claiming execution.
4. Test for regressions, memorization and harmful behavior on a separate evaluation set.

## Assessment

1. When is retrieval preferable to fine-tuning?
2. What does LoRA train and freeze?
3. Why is adapter tied to base revision/configuration?
4. How can fine-tuning memorize data?
5. Why split by source/user/time?
6. What should an experiment record?
7. Why compare against prompt/RAG baseline?
8. What happens to unrelated behavior after fine-tuning?
9. What license checks are needed?
10. What is a rollback unit for adapted models?

## Key notes

- Establish baseline before fine-tuning.
- Use retrieval for current attributable facts.
- Fine-tuning changes behavior/weights, not a live database.
- PEFT updates fewer parameters but still needs validation.
- LoRA adapters depend on base model/configuration.
- Dataset license and privacy are prerequisites.
- Deduplicate and split to avoid leakage.
- Held-out safety/format tests remain separate.
- Evaluate broad regressions, not only target task.
- Check for memorization and sensitive data exposure.
- Record model, tokenizer, code, data and hyperparameters.
- Validate merged/quantized artifacts separately.
- Compare total lifecycle cost with alternatives.
- Version, monitor and rollback adapters/models.
- Do not claim a run unless actually executed.

## References and research status

[Hugging Face PEFT](https://huggingface.co/docs/peft/), [LoRA paper](https://arxiv.org/abs/2106.09685), and the specific base model's license/model card. External pages could not be fetched due HTTP tunnel 403; no training run was performed.
