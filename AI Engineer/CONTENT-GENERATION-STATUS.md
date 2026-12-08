# AI Engineer content-generation status

Status is file-based for 2026-12-08. `Partial` means content exists but does not meet all detailed textbook, exercise, scenario, research and validation requirements in the study-material prompt.

| Phase/topic | File path | Theory | Architecture | Code/examples | Practical tasks/solutions | Scenarios | Interview | References verified | Validation |
|---|---|---|---|---|---|---|---|---|---|
| Python engineering | `01-software-and-python-foundations/python-engineering/` | Partial | Partial | Partial | Partial | 5 briefs + notes | 20 in chapter | No (network 403) | 5 Python unit tests passed; py_compile passed |
| Linear algebra for ML | `02-mathematics-and-data-literacy/chapters/01-linear-algebra-for-ml.md` | Partial | Partial | vector example + 5 unit tests | 2 challenges | No | No | No (network 403) | tests passed |
| Probability/statistics | `02-mathematics-and-data-literacy/chapters/02-probability-and-statistics.md` | Partial | No | Wilson interval example + 4 unit tests | 2 tasks | No | No | No (network 403) | tests pending |
| Dataset versioning and pipelines | `03-data-engineering-for-ai/chapters/02-dataset-versioning-and-pipelines.md` | Partial | Partial | pipeline diagram | 3 tasks | No scenario bank | No | No (network 403) | Link check passed |
| Labeling, annotation and schema design | `03-data-engineering-for-ai/chapters/03-labeling-and-schema-design.md` | Partial | No | schema examples in text | 3 practical tasks | No separate bank | No | No (network 403) | Link check passed |
| Data quality, provenance and leakage | `03-data-engineering-for-ai/chapters/01-data-quality-and-leakage.md` | Partial | Partial | process diagram | 2 practical tasks | No scenario bank | No | No (network 403) | Link check passed |
| Supervised learning fundamentals | `04-classical-machine-learning/chapters/01-supervised-learning.md` | Partial | Partial | flow/tasks in chapter | 2 tasks | No scenario bank | No | No (network 403) | Link check passed |
| Regression and classification models | `04-classical-machine-learning/chapters/02-regression-and-classification-models.md` | Partial | No diagram | illustrative sklearn pipeline | 3 tasks | No scenario bank | No | No (network 403) | Not run |
| Metrics and cross-validation | `04-classical-machine-learning/chapters/03-metrics-and-cross-validation.md` | Partial | No diagram | metric definitions/workflows | 4 tasks | No scenarios | No | No (network 403) | Not run |
| Unsupervised learning/feature engineering | `04-classical-machine-learning/chapters/04-unsupervised-learning-and-feature-engineering.md` | Partial | No diagram | conceptual | 4 tasks | No scenario bank | No | No (network 403) | Not run |
| Data quality/lineage | `03-data-engineering-for-ai/data-quality-and-lineage/` | Partial | No | No | 1 lab/solution | No | No | No | Link check only |
| ML validation/metrics | `04-classical-machine-learning/model-validation-and-metrics/` | Partial | No | No | 1 lab/solution | No | No | No | Link check only |
| Neural network fundamentals | `05-deep-learning-and-pytorch/chapters/01-neural-network-basics.md` | Partial | Partial | training flow diagram | 4 tasks | No scenario bank | No | No (network 403) | Not run |
| Optimization and regularization | `05-deep-learning-and-pytorch/chapters/02-optimization-and-regularization.md` | Partial | training loop | concepts/tasks | 4 tasks | No scenario bank | No | No (network 403) | Not run |
| PyTorch training | `05-deep-learning-and-pytorch/pytorch-training/` | Partial | No | Illustrative snippet | No separate lab | No | No | No | Not run |
| Tokenization and attention | `06-transformers-and-foundation-models/chapters/01-tokenization-and-attention.md` | Partial | Mermaid architecture | concepts/tasks | 4 tasks | No scenario bank | No | No (network 403) | Not run |
| Foundation-model inference and selection | `06-transformers-and-foundation-models/chapters/02-inference-and-model-selection.md` | Partial | inference lifecycle | 4 tasks | No scenario bank | No | No (network 403) | Not run; no model/API call |
| Transformer fundamentals | `06-transformers-and-foundation-models/transformer-fundamentals/` | Partial | No | No | No | No | No | No | Not run |
| Retrieval pipeline and evaluation | `08-retrieval-and-rag-systems/chapters/01-retrieval-pipeline-and-evaluation.md` | Partial | retrieval diagram in earlier module | 4 tasks | No separate bank | No | No (network 403) | Not run; no vector DB call |
| RAG engineering | `08-retrieval-and-rag-systems/rag-engineering/` | Partial | Partial | Conceptual | 1 lab/solution | No | No | No | Link check only |
| Tool calling and agent workflows | `07-llm-application-engineering/chapters/02-tool-calling-and-agent-workflows.md` | Partial | sequence diagram | 4 tasks | injection/loop cases | No | No (network 403) | Not run; no provider call |
| Prompt design and structured output | `07-llm-application-engineering/chapters/01-prompt-design-and-structured-output.md` | Partial | workflow in text | 4 tasks | injection cases | No | No (network 403) | Not run; no provider call |
| Evaluation datasets and metrics | `09-evaluation-and-experimentation/chapters/01-evaluation-datasets-and-metrics.md` | Partial | process/workflow | 4 tasks | evaluation cases | No | No (network 403) | Not run; no model evaluation |
| Experiment design and human review | `09-evaluation-and-experimentation/chapters/02-experiment-design-and-human-review.md` | Partial | experiment workflow | 4 tasks | review cases | No | No (network 403) | Not run |
| LLM evaluation | `09-evaluation-and-experimentation/llm-evaluation/` | Partial | No | No | No | No | No | No | Not run |
| Model delivery/monitoring | `12-mlops-and-llmops/model-delivery-and-monitoring/` | Partial | Partial | No | No | No | No | No | Not run |
| Other phase topics/subtopics | Phase guides 1–14 | Outline only | No | No | No | No | No | No | Not applicable |

| AI threat modeling and prompt injection | `13-ai-security-safety-and-governance/chapters/01-ai-threat-modeling-and-prompt-injection.md` | Partial | Partial | threat model/controls | tasks and incident cases | 4 scenarios | Review questions | No (network 403) | Link check passed |
| Privacy, data handling and governance | `13-ai-security-safety-and-governance/chapters/02-privacy-and-governance.md` | Partial | Data-flow lifecycle | worked support-assistant example | exercise and solution outline | 4 cases | Review questions | No (network 403) | Link check passed |

| Model supply chains and AI red teaming | `13-ai-security-safety-and-governance/chapters/03-model-supply-chain-and-red-teaming.md` | Partial | Release chain | test matrix and release gate outline | release-gate lab and incident workflow | 6 threat classes | Review questions | No (network 403) | Link check passed |
| Abuse monitoring and incident response | `13-ai-security-safety-and-governance/chapters/04-abuse-monitoring-and-incident-response.md` | Partial | Incident lifecycle | monitoring and kill-switch guidance | tabletop exercise | 1 detailed incident scenario | Review questions | No (network 403) | Link check passed |
Network source requests for Python, pytest and Linux documentation returned HTTP tunnel 403; no external-source content was fetched in this batch. Official links remain citations to verify later. Do not mark references verified until actual source pages are accessed and checked.

## Next file: `13-ai-security-safety-and-governance/chapters/05-human-oversight-and-impact-assessment.md`. Continue the remaining topics phase-by-phase; split large topics into chapters.
