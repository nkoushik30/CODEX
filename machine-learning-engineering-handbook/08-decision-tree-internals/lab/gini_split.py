"""Best binary Gini split on one numeric feature."""
import numpy as np


def gini(labels):
    y=np.asarray(labels)
    if y.ndim != 1 or y.size == 0: raise ValueError("non-empty label vector required")
    _,counts=np.unique(y,return_counts=True); p=counts/len(y)
    return float(1-np.sum(p*p))


def best_split(values, labels):
    x=np.asarray(values,dtype=float); y=np.asarray(labels)
    if x.ndim != 1 or y.shape != x.shape or x.size < 2 or not np.isfinite(x).all(): raise ValueError("aligned finite feature and labels required")
    order=np.argsort(x); x=x[order]; y=y[order]
    candidates=(x[:-1]+x[1:])/2
    candidates=np.unique(candidates[x[:-1] < x[1:]])
    if not len(candidates): return None
    parent=gini(y); best=None
    for t in candidates:
        left=y[x<=t]; right=y[x>t]
        gain=parent-(len(left)*gini(left)+len(right)*gini(right))/len(y)
        row=(float(gain),float(t))
        if best is None or row[0] > best[0]: best=row
    return {"threshold":best[1],"gain":best[0]}
