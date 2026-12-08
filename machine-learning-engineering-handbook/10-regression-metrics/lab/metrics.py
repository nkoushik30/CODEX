import numpy as np


def _vectors(actual,predicted):
    y=np.asarray(actual,dtype=float); p=np.asarray(predicted,dtype=float)
    if y.ndim!=1 or p.shape!=y.shape or y.size==0 or not np.isfinite(y).all() or not np.isfinite(p).all(): raise ValueError("aligned finite non-empty vectors required")
    return y,p


def regression_metrics(actual,predicted):
    y,p=_vectors(actual,predicted); err=y-p; denom=float(np.sum((y-y.mean())**2))
    r2=1-float(np.sum(err**2))/denom if denom else (1.0 if np.all(err==0) else 0.0)
    return {"mae":float(np.mean(np.abs(err))),"rmse":float(np.sqrt(np.mean(err**2))),"r2":r2}


def pinball_loss(actual,predicted,quantile):
    if not 0<quantile<1: raise ValueError("quantile must be in (0,1)")
    y,p=_vectors(actual,predicted); err=y-p
    return float(np.mean(np.maximum(quantile*err,(quantile-1)*err)))
