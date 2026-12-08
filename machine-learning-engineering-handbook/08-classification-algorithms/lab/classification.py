"""Classification metric helper and sklearn baseline."""
import numpy as np
from sklearn.linear_model import LogisticRegression
from sklearn.pipeline import make_pipeline
from sklearn.preprocessing import StandardScaler


def confusion_counts(actual, predicted):
    y=np.asarray(actual); p=np.asarray(predicted)
    if y.ndim != 1 or p.shape != y.shape or y.size == 0 or not set(np.unique(y)).issubset({0,1}) or not set(np.unique(p)).issubset({0,1}):
        raise ValueError("aligned non-empty binary vectors required")
    return {"tp":int(np.sum((y==1)&(p==1))),"fp":int(np.sum((y==0)&(p==1))),"tn":int(np.sum((y==0)&(p==0))),"fn":int(np.sum((y==1)&(p==0)))}


def baseline(seed=7):
    return make_pipeline(StandardScaler(), LogisticRegression(random_state=seed))
