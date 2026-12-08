from sklearn.cluster import KMeans
from sklearn.pipeline import make_pipeline
from sklearn.preprocessing import StandardScaler


def kmeans(k=2, seed=13):
    if k < 1: raise ValueError("k must be positive")
    return make_pipeline(StandardScaler(), KMeans(n_clusters=k,n_init=10,random_state=seed))
