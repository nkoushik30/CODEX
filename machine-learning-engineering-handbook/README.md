# Machine Learning Engineering Handbook

A study repository for learning to build, evaluate and operate ML systems. The first topic teaches Python execution and data contracts through a small, reproducible profiling pipeline. It combines theory with runnable programs, a notebook, fixture data, five engineering scenarios and an assessment.

## Start studying

1. Set up CPython with the [prerequisites](PREREQUISITES.md).
2. Read [Python for machine learning](01-python-programming/README.md) and start with [Python execution and names](01-python-programming/python-fundamentals/README.md).
3. Predict the results, run the examples and use the [progress tracker](PROGRESS-TRACKER.md) to record what you can explain and demonstrate.

```sh
cd 01-python-programming/python-fundamentals
python -m examples.profile_batch datasets/latency.jsonl
python -m unittest discover -s tests -v
```

## Reference and status

- [Full curriculum](ROADMAP.md), [90, 180 and 365 day study plans](STUDY-PLAN.md) and [skill matrix](SKILL-MATRIX.md)
- [Version record](TECHNOLOGY-VERSIONS.md), [mathematical notation](MATHEMATICAL-NOTATION.md), [dataset catalog](DATASET-CATALOG.md) and [glossary](GLOSSARY.md)
- [Primary sources](RESOURCES.md) and [research papers](RESEARCH-PAPERS.md)
- [Content status](CONTENT-GENERATION-STATUS.md), [generation manifest](GENERATION-MANIFEST.md) and [validation report](VALIDATION-REPORT.md)

Study chapters and practice now cover all 20 phases at phase level. Use the [phase study index](PHASE-STUDY-INDEX.md) to navigate them and the [topic depth audit](TOPIC-DEPTH-AUDIT.md) to see where dedicated chapters remain incomplete.

**Executable companion:** [Runnable Python phase labs](labs/README.md).
