# Reproducible Python labs across the ML curriculum

On Python 3.12 create an isolated environment, install `requirements.txt`, and run `python -m unittest discover -s tests -v` and `python ml_labs.py` from this directory. The examples use small synthetic fixtures and a fixed seed where randomness applies. They require no model download, cloud resources or private data.

| Topic | Mechanism |
|---|---|
| Mathematics, structures and tables | Numerical gradient check, streaming top-k, Pandas join cardinality |
| SQL and feature engineering | SQLite point-in-time join, fold-safe fitted preprocessing |
| Supervised and unsupervised | Regression baseline and model, shallow tree, K-means and PCA |
| Evaluation and neural networks | Confusion metrics, XOR backpropagation, stable arithmetic |
| Vision and text | 2D cross-correlation, TF-IDF classifier, authorized retrieval |
| Forecasting, recommendation and RL | Persistence MAE, top-k ranking, terminal and nonterminal update |
| Deployment and lineage | Strict numeric response contract and SHA-256 identity |

Start `python serve.py` for the optional loopback endpoint on port 8090. `GET /health` returns the fixture version. `POST /predict` accepts JSON such as `{"features":[3,2]}` and returns a deterministic score. The built-in server is for local practice. The fixed affine weights support boundary tests without a downloaded model. This suite does not measure production performance, run a large language model or validate cloud integrations.
