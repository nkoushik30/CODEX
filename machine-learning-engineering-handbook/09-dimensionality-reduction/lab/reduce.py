from sklearn.decomposition import PCA
from sklearn.pipeline import make_pipeline
from sklearn.preprocessing import StandardScaler


def pca_pipeline(n_components=2):
    if n_components < 1: raise ValueError("component count must be positive")
    return make_pipeline(StandardScaler(),PCA(n_components=n_components,random_state=3))
