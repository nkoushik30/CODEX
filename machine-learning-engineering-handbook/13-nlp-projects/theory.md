# NLP Engineering Projects

NLP projects should demonstrate a complete evidence chain from problem framing through deployment and monitoring. This project template combines text processing, traditional baselines, word embeddings, sequence models, Transformers and responsible evaluation. A notebook score alone is not a deployable project.

## Project: support ticket intent and urgency triage

Define prediction unit (ticket/message/thread), label ontology, urgency policy, supported languages, abstention path, human override and latency/privacy constraints with stakeholders. Establish baseline with keyword/majority and TF-IDF logistic regression or Naive Bayes. Compare word/character features, static embeddings and Transformer fine-tuning under the same grouped/temporal split. If token spans are required, include sequence tagging or extractive rationale task with exact span metrics. Keep thread/customer duplicates in one split. Fit vocabulary/tokenizer preprocessing on permitted training data; version tokenizer/checkpoint.

## Evaluation and error analysis

Use macro-F1 and per-class precision/recall, confusion matrix, calibration and cost-based operating threshold. Measure false urgency and missed critical cases separately. Report time/site/language/customer-size slices and confidence intervals at customer/thread level. Use a locked test set after validation-based selection. Human labels need adjudication and uncertainty policy. Test adversarial text, prompt injection and empty/long inputs. Review PII and retention before corpus use.

## Serving and monitoring

Package model, tokenizer, text normalization, label map, thresholds and dependencies. Service returns class, confidence/abstention, model version and traceable decision metadata. Use timeout, bounded concurrency, privacy-safe logs and human escalation. Monitor volume, latency, label mix, drift, unknown/truncation/OOV, override rate and delayed outcomes. Periodic relabeling and retraining must use provenance and revalidation. Roll back model and preprocessing together.

## Deliverables

Provide data card, model card, split manifest, baseline comparison, experiment table, error report, reproducible environment, API contract, unit/contract tests, deployment runbook and rollback plan. Clearly separate measured results from assumptions and known limitations.

## References

- [scikit-learn text classification](https://scikit-learn.org/stable/tutorial/text_analytics/working_with_text_data.html)
- [Hugging Face text classification](https://huggingface.co/docs/transformers/tasks/sequence_classification)
- [NIST AI RMF](https://www.nist.gov/itl/ai-risk-management-framework)
