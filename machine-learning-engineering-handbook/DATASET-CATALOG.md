# Dataset catalog

## Synthetic latency batch, fixture v1

- **Source and license:** four invented numeric values supplied in this handbook. No third party dataset, download or license is needed. [Fixture](01-python-programming/python-fundamentals/datasets/latency.jsonl)
- **Rows and columns:** four records and one feature. `latency_ms` is an integer measurement in milliseconds. There is no target label or class distribution.
- **Observed values:** 12, 25, 31 and 32 ms. No missing values. The verified count is 4 and mean is 25.0 ms.
- **Use:** deterministic validation, pipeline tracing, simple profiling and a partition aggregation comparison. These values do not represent a production distribution or real people.
- **Privacy and limitations:** contains no user data. The tiny fixture does not support performance claims, model training or fairness evaluation.
- **Splitting:** no training or test split applies. The notebook uses two unequal partitions to demonstrate aggregation only. Error fixtures are constructed in temporary directories by the tests.
