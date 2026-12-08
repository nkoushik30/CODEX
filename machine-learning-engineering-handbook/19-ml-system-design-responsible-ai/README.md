# ML system design and responsible evaluation

An ML architecture starts with a business action, availability of information, feedback timeline and responsible ownership. For a refund review model, define whom the system scores, what decision follows, what information is available and how a human can challenge an outcome. Specify failure and fallback semantics when a required feature is stale. Connect the offline pipeline and online serving through a versioned feature contract. Separate online latency from feedback availability and avoid presumed causal interpretation of predictions.

Evaluate performance by decision conditions and relevant slices, with sample sizes and uncertainty. A global metric can conceal a systematic disparity. Fairness definitions can conflict at different base rates, so choose criteria in consultation with stakeholders and document limitations. Data minimization, authorization and retention constrain candidate features. Add model summaries, review criteria, rollback and incident procedures. Promote by meaningful gates and avoid using a proxy metric as a replacement for broader human evaluation.

## Interview and revision

Discuss why calibration, equal opportunity and demographic parity answer different questions and cannot substitute automatically for product governance.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [scikit-learn 1.7.2 common pitfalls and data leakage](https://raw.githubusercontent.com/scikit-learn/scikit-learn/1.7.2/doc/common_pitfalls.rst)
- [scikit-learn group and time validation](https://raw.githubusercontent.com/scikit-learn/scikit-learn/1.7.2/doc/modules/cross_validation.rst)
- [OWASP authorization guidance](https://raw.githubusercontent.com/OWASP/CheatSheetSeries/master/cheatsheets/Authorization_Cheat_Sheet.md)
- [MADR decision record template](https://raw.githubusercontent.com/adr/madr/develop/template/adr-template.md)
