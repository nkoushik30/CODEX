# Transformer-Based NLP Models

Transformer NLP systems pair architecture with tokenizer, objective, data and inference contract. Encoder models such as BERT use bidirectional context for classification, token tagging and extractive QA; decoder-only models use causal next-token training for generation; encoder-decoder models map input sequences to output sequences. Model names do not guarantee suitability or license.

## Fine-tuning workflows

Pin checkpoint/tokenizer revision, license, provenance and pretraining data caveats. Tokenize with matching special tokens, truncation, padding and attention masks. Split by user/document/time before augmentation or chunking. For classification, pool/aggregate token outputs with a task head and use class-aware metrics. Token tagging aligns labels to subword pieces using a documented first-piece/aggregation policy and ignores special/pad positions. QA aligns answer spans to token offsets and handles unanswerable/truncated examples. Generation uses prompt/instruction format, decoding parameters, stop tokens and safety constraints.

Fine-tune all weights, adapters/LoRA or prompt parameters depending data/compute/latency tradeoff. Freeze/unfreeze schedules, learning rate, batch, warmup, weight decay, gradient clipping, mixed precision and checkpoint selection must be documented. LoRA reduces trainable parameters but retains base model inference cost unless merged/optimized. Gradient accumulation emulates larger batch but not identical dynamics. Early stopping and hyperparameter choice use validation only.

## Evaluation, serving and safety

Evaluate task metrics beyond loss: macro-F1, exact match, span F1, ROUGE/BLEU with caution, factuality/hallucination review, calibration and subgroup analysis. Benchmark generation latency/tokens/sec, KV cache memory, batch/concurrency and prompt lengths. RAG, fine-tuning and prompt engineering address different knowledge/control needs. Validate retrieval separately; grounding does not guarantee truth. Handle prompt injection, PII, harmful output, copyright, refusal behavior and human escalation according to risk. Keep model/checkpoint/tokenizer/data/config hashes and rollback path.

## References

- [BERT paper](https://arxiv.org/abs/1810.04805)
- [Hugging Face task guides](https://huggingface.co/docs/transformers/tasks/sequence_classification)
- [PEFT documentation](https://huggingface.co/docs/peft/)
