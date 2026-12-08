# Technology versions

| Component | Verified for the opening topic |
|---|---|
| CPython | 3.12.14 on Linux, using its standard library and `unittest`. |
| Notebook execution | `nbclient` 0.10.2 and `ipykernel` 6.30.1 in a fresh virtual environment. |
| Notebook format | `nbformat` 5.11.1, notebook specification v4.5. |
| Notebook dependencies | [Resolved Linux environment](requirements-notebook.txt). The command line examples need none of these packages. |
| Polars topic fixture | 2.2.0, installed into a temporary target directory; two lazy-pipeline tests passed. This does not benchmark large data. |

Version decisions for NumPy, scikit-learn, PyTorch, TensorFlow, data systems and AWS SDKs are deferred to the first implementation that actually uses each dependency. The [content status](CONTENT-GENERATION-STATUS.md) records the opening tests and research scope. The CPython patch and notebook versions described here report what was tested on 2026-12-08.
