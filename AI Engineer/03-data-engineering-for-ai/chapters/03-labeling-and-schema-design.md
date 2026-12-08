# Dataset schemas, labeling and annotation quality

**Priority:** P0 · **Prerequisites:** data quality, classification basics and task definition. **Goal:** convert an intended task into a consistent label/schema design and measure annotation uncertainty.

## Define the task before labeling

A label is an operationalized target, not an objective fact by default. Define the unit being labeled (document, span, image, turn, event), the allowed label set, edge cases, time context, intended users and decisions supported. A “positive” class must have an observable rule. If the same example can legitimately receive two labels, the taxonomy or instructions may be underspecified.

Create annotation guidelines with positive, negative, boundary and ambiguous examples. Specify how to handle missing evidence, multiple labels, out-of-scope records, disagreement and abstention. Pilot the rubric on a small set, review disagreements, revise instructions, then measure agreement on a fresh sample. Do not optimize agreement by erasing meaningful ambiguity.

## Schema design

A schema should express field names, types, required/optional values, constraints, label vocabulary, null semantics and version. Distinguish an absent field from a null value and from a sentinel string such as "unknown". Validate at ingestion and again before training. Preserve source IDs and offsets so labels can be traced to evidence without duplicating sensitive content unnecessarily.

For text span labels, define character/token offset convention and normalization behavior. Unicode normalization, whitespace cleanup and tokenization can shift offsets. For multi-label tasks, record each label explicitly and define whether empty means none or unknown. For ranking preferences, store comparison context and annotator rationale where appropriate.

## Agreement and adjudication

Inter-annotator agreement measures consistency, not truth. Raw percent agreement is intuitive but can be inflated by class imbalance. Cohen's kappa or Krippendorff's alpha adjust for chance under assumptions; metric choice depends on label type, missingness, number of annotators and sampling. Report the annotation design and prevalence alongside the statistic. Adjudication resolves cases but should preserve the original labels and resolution reason for audit.

A useful workflow separates: independent labeling; agreement/error analysis; adjudication; guideline revision; targeted relabeling. Track agreement by label and cohort where sample size permits and privacy policy allows. Human labels can encode social or institutional bias; domain review and representative sampling are necessary.

## Weak, synthetic and model-assisted labels

Weak supervision combines imperfect labeling functions or heuristics; errors can be correlated, so majority vote is not automatically correct. Synthetic examples can fill coverage gaps but may reproduce generator bias, artifacts or unrealistic language. Model-assisted labeling can speed work, but requires human review, provenance and checks against automation bias. Keep human gold/evaluation sets independent from model-generated training labels.

## Practical tasks

1. Write a labeling rubric for a three-class text task, including unknown/out-of-scope behavior and ten edge examples.
2. Have two reviewers independently label a small synthetic/public set. Compute agreement, inspect disagreement by class, revise rules and preserve both original/adjudicated labels.
3. Define a JSON schema and tests for required fields, valid label values, offsets and nulls; version the schema and migration plan.

## Troubleshooting

- **High agreement, poor model quality:** labels may be consistently wrong, target may not match deployment, or data may be unrepresentative.
- **Low agreement concentrated in one class:** inspect class definition and ambiguous examples; consider taxonomy split/merge or abstention.
- **Span offsets no longer match:** check Unicode normalization, newline conversion and tokenization version.
- **Model-assisted labels are unusually confident:** review selection bias and leakage from the model into evaluation labels.
- **Schema migration drops records:** validate old/new mapping and retain unknown values rather than silently coercing.

## Assessment

1. Why is a label not necessarily ground truth?
2. What should an annotation guideline specify?
3. Why does high percent agreement mislead under class imbalance?
4. What does Cohen's kappa adjust for?
5. How should disagreement be preserved through adjudication?
6. What risks arise from model-generated labels?
7. Why define null/unknown/absent separately?
8. How can Unicode changes break span offsets?
9. Why keep gold evaluation labels independent?
10. When might abstention be preferable to forcing a class?

## Key notes

- Operationalize the task, unit and decision before labeling.
- Guidelines require boundary and ambiguous examples.
- Agreement measures consistency, not correctness.
- Choose agreement metrics for label type and sampling design.
- Preserve independent labels and adjudication provenance.
- Class imbalance affects raw agreement interpretation.
- Unknown, absent and null are different data states.
- Span offsets depend on exact text normalization/version.
- Weak labeling functions can have correlated errors.
- Synthetic data needs coverage and artifact review.
- Model-assisted labeling creates automation-bias risk.
- Keep gold evaluation data independent of generated labels.
- Version schema and migration semantics.
- Track label quality without exposing sensitive examples.
- Revisit rubrics when production use or population changes.

## References and research status

[Krippendorff, Content Analysis](https://us.sagepub.com/en-us/nam/content-analysis/book258450), [Datasheets for Datasets](https://arxiv.org/abs/1803.09010), [JSON Schema](https://json-schema.org/), and [NIST AI RMF](https://www.nist.gov/itl/ai-risk-management-framework). Sources could not be fetched due to HTTP tunnel 403; metrics and standards are cited but not independently verified in this run.
