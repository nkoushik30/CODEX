# ML projects and interview evidence

A project should reproduce one coherent decision from problem definition to deployment evidence. Start with dataset identity and license, baseline and leak-resistant split, feature and target definitions, metrics and limitations. Keep a clean training script or notebook plus an inference route or batch job. Compare results under consistent data with fixed seeds where appropriate. The brief lists beginner, intermediate and advanced ML projects across classical prediction, vision, language, forecasting, retrieval and production systems. The labs here teach separate mechanisms and do not represent all those end-to-end builds.

Practice solving interview questions with evidence. For coding, derive gradient or algorithm, state complexity and test edge cases. For statistics, define assumptions and avoid causal overclaims. For serving, trace identity, request validation, artifact and telemetry. For system design, estimate rates and memory, define safety and change triggers, and give a fallback when inputs fail. Use real measured outputs for project claims. Clearly mark any hypothetical requirement or architecture.

## Interview and revision

Be able to explain one attractive metric that was insufficient, one deliberate design compromise and one observation that could change your next approach.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [scikit-learn 1.7.2 common pitfalls and data leakage](https://raw.githubusercontent.com/scikit-learn/scikit-learn/1.7.2/doc/common_pitfalls.rst)
- [scikit-learn group and time validation](https://raw.githubusercontent.com/scikit-learn/scikit-learn/1.7.2/doc/modules/cross_validation.rst)
- [MADR decision record template](https://raw.githubusercontent.com/adr/madr/develop/template/adr-template.md)
