"""Deterministic ML examples on synthetic data for the phase chapters."""
from __future__ import annotations

import hashlib
import heapq
import json
import sqlite3
from pathlib import Path

import numpy as np
import pandas as pd
from numpy.lib.stride_tricks import sliding_window_view
from sklearn.cluster import KMeans
from sklearn.compose import ColumnTransformer
from sklearn.decomposition import PCA
from sklearn.feature_extraction.text import TfidfVectorizer
from sklearn.impute import SimpleImputer
from sklearn.linear_model import LinearRegression, LogisticRegression
from sklearn.pipeline import Pipeline, make_pipeline
from sklearn.preprocessing import OneHotEncoder, StandardScaler
from sklearn.tree import DecisionTreeClassifier
from threadpoolctl import threadpool_limits


def mse_gradient(features: np.ndarray, weights: np.ndarray, target: np.ndarray):
    residual = features @ weights - target
    return float(np.mean(residual ** 2)), 2 * features.T @ residual / len(target)


def top_k(values, k: int) -> list[int]:
    if k < 0:
        raise ValueError("k must be nonnegative")
    return heapq.nlargest(k, values)


def join_customers(events: pd.DataFrame, customers: pd.DataFrame) -> pd.DataFrame:
    return events.merge(customers, on="customer", how="left", validate="many_to_one", indicator=True)


def latest_features() -> list[tuple]:
    with sqlite3.connect(":memory:") as db:
        db.executescript("""
          CREATE TABLE example(id INTEGER PRIMARY KEY, entity TEXT, cutoff INTEGER);
          CREATE TABLE event(id INTEGER PRIMARY KEY, entity TEXT, happened INTEGER, known INTEGER, value INTEGER);
          INSERT INTO example VALUES (1,'a',15),(2,'a',40),(3,'b',20);
          INSERT INTO event VALUES (1,'a',10,10,5),(2,'a',11,30,7),(3,'a',50,50,99);
        """)
        return db.execute("""
          SELECT x.id, (SELECT e.value FROM event e
                         WHERE e.entity=x.entity AND e.happened<=x.cutoff AND e.known<=x.cutoff
                         ORDER BY e.happened DESC,e.id DESC LIMIT 1) AS value
          FROM example x ORDER BY x.id
        """).fetchall()


def preprocessing() -> ColumnTransformer:
    return ColumnTransformer([
        ("number", make_pipeline(SimpleImputer(strategy="median"), StandardScaler()), ["quantity"]),
        ("category", OneHotEncoder(handle_unknown="ignore", sparse_output=False), ["region"]),
    ])


def training_frame() -> pd.DataFrame:
    return pd.DataFrame({"quantity": [1.0, 3.0, np.nan], "region": ["north", "south", "north"]})


def supervised() -> tuple[float, float, float]:
    train = np.arange(12, dtype=float).reshape(-1, 1)
    test = np.arange(12, 16, dtype=float).reshape(-1, 1)
    values = 3 * train[:, 0] + 4
    held = 3 * test[:, 0] + 4
    mean_error = float(np.mean(np.abs(held - values.mean())))
    model_error = float(np.mean(np.abs(held - LinearRegression().fit(train, values).predict(test))))
    tree = DecisionTreeClassifier(max_depth=1, random_state=7).fit(train, train[:, 0] >= 6)
    split_check = float(tree.score(np.array([[3.5], [7.0]]), [False, True]))
    return mean_error, model_error, split_check


def unsupervised() -> tuple[float, float]:
    points = np.array([[0., 0.], [0., 1.], [8., 8.], [8., 9.]])
    with threadpool_limits(limits=1):
        fitted = KMeans(n_clusters=2, random_state=7, n_init=10).fit(points)
        explained = PCA(n_components=1).fit(points).explained_variance_ratio_[0]
    return float(fitted.inertia_), float(explained)


def binary_metrics(tp: int, fp: int, fn: int, tn: int) -> dict[str, float]:
    if min(tp, fp, fn, tn) < 0 or tp + fp + fn + tn == 0:
        raise ValueError("invalid confusion counts")
    precision = tp / (tp + fp) if tp + fp else 0.0
    recall = tp / (tp + fn) if tp + fn else 0.0
    f1 = 2 * precision * recall / (precision + recall) if precision + recall else 0.0
    return {"accuracy": (tp + tn)/(tp + fp + fn + tn), "precision": precision, "recall": recall, "f1": f1}


def _sigmoid(logits):
    return 1 / (1 + np.exp(-np.clip(logits, -60, 60)))


def xor_network() -> np.ndarray:
    rng = np.random.default_rng(4)
    x = np.array([[0., 0.], [0., 1.], [1., 0.], [1., 1.]])
    y = np.array([[0.], [1.], [1.], [0.]])
    w1 = rng.normal(0, 0.7, (2, 6))
    b1 = np.zeros((1, 6))
    w2 = rng.normal(0, 0.7, (6, 1))
    b2 = np.zeros((1, 1))
    for _ in range(1_000):
        hidden = np.tanh(x @ w1 + b1)
        output = _sigmoid(hidden @ w2 + b2)
        error = (output - y) / len(y)
        hidden_error = (error @ w2.T) * (1 - hidden ** 2)
        w2 -= 0.5 * hidden.T @ error
        b2 -= 0.5 * error.sum(axis=0)
        w1 -= 0.5 * x.T @ hidden_error
        b1 -= 0.5 * hidden_error.sum(axis=0)
    return _sigmoid(np.tanh(x @ w1 + b1) @ w2 + b2).ravel()


def image_filter(image: np.ndarray, kernel: np.ndarray, stride: int = 1):
    if image.ndim != 2 or kernel.ndim != 2 or stride < 1 or not kernel.size:
        raise ValueError("expected nonempty 2D kernel, 2D image, and positive stride")
    patches = sliding_window_view(image, kernel.shape)[::stride, ::stride]
    return np.einsum("ijab,ab->ij", patches, kernel)


def text_classifier() -> Pipeline:
    samples = ["parcel shipped", "order sent", "parcel delivery", "invoice due", "pay invoice", "billing amount"]
    labels = ["ship"] * 3 + ["bill"] * 3
    return make_pipeline(TfidfVectorizer(ngram_range=(1, 2)), LogisticRegression(random_state=7)).fit(samples, labels)


def forecast_and_rank() -> tuple[float, float, float]:
    series = np.array([10, 11, 10, 14, 15, 16])
    # Each estimate uses the observation immediately before its prediction time.
    mae = float(np.abs(series[3:] - series[2:-1]).mean())
    relevant = {"a", "c", "d", "e"}
    hits = len(relevant.intersection(["a", "b", "c"]))
    return mae, hits / 3, hits / len(relevant)


def authorized_retrieve(query: str, tenant: str, documents: list[tuple[str, str, str]], k: int = 2):
    if k < 1:
        raise ValueError("k must be positive")
    visible = [(identifier, text) for scope, identifier, text in documents if scope == tenant]
    if not visible:
        return []
    vectorizer = TfidfVectorizer(token_pattern=r"(?u)\b\w+\b")
    matrix = vectorizer.fit_transform([text for _, text in visible])
    probe = vectorizer.transform([query])
    scores = (matrix @ probe.T).toarray()[:, 0]
    ranked = sorted(zip((identifier for identifier, _ in visible), scores), key=lambda pair: (-pair[1], pair[0]))
    return [(identifier, float(score)) for identifier, score in ranked if score > 0][:k]


def q_update(value: float, reward: float, next_max: float, *, terminal: bool, rate=0.5, discount=0.9):
    target = reward if terminal else reward + discount * next_max
    return value + rate * (target - value)


def artifact_manifest(path: Path, model_version: str) -> dict[str, str]:
    with path.open("rb") as artifact:
        digest = hashlib.file_digest(artifact, "sha256").hexdigest()
    return {"model_version": model_version, "sha256": digest, "feature_schema": "two-numeric-values-v1"}


def validate_artifact(path: Path, recorded: dict[str, str]) -> bool:
    return artifact_manifest(path, recorded["model_version"]) == recorded


def demo() -> dict:
    features = np.array([[1., 2.], [3., 4.]])
    loss, gradient = mse_gradient(features, np.array([1., 0.]), np.array([2., 2.]))
    return {"mse": loss, "gradient": gradient.tolist(), "point_in_time": latest_features(),
            "supervised_baseline_mae_fit_mae_tree_accuracy": supervised(), "inertia_and_pca": unsupervised(),
            "metrics": binary_metrics(20, 10, 30, 940), "xor": np.round(xor_network(), 4).tolist(),
            "forecast_mae_precision_recall": forecast_and_rank(), "q_nonterminal": q_update(2, 1, 4, terminal=False)}


if __name__ == "__main__":
    print(json.dumps(demo(), indent=2))
