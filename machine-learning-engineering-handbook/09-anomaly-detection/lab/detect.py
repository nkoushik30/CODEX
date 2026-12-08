from sklearn.ensemble import IsolationForest
from sklearn.pipeline import make_pipeline
from sklearn.preprocessing import StandardScaler


def detector(contamination=0.05, seed=29):
    if not 0 < contamination <= 0.5: raise ValueError("contamination must be in (0,0.5]")
    return make_pipeline(StandardScaler(),IsolationForest(contamination=contamination,n_estimators=100,random_state=seed))
