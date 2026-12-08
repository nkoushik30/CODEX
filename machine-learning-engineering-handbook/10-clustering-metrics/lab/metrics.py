"""A bounded wrapper around sklearn silhouette scoring, with explicit label checks."""
from sklearn.metrics import silhouette_score


def checked_silhouette(features, labels, *, metric="euclidean", sample_size=None, random_state=0):
    if len(features) != len(labels):
        raise ValueError("features and labels must have equal length")
    unique = set(labels)
    if len(labels) < 3 or len(unique) < 2 or len(unique) >= len(labels):
        raise ValueError("silhouette needs 2..n-1 distinct labels and at least 3 samples")
    if sample_size is not None and (sample_size < len(unique) or sample_size > len(labels)):
        raise ValueError("sample_size must cover every label and not exceed n")
    return float(silhouette_score(features, labels, metric=metric, sample_size=sample_size, random_state=random_state))
