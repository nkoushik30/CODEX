from sklearn.linear_model import LogisticRegression
from sklearn.ensemble import RandomForestClassifier, HistGradientBoostingClassifier
from sklearn.pipeline import make_pipeline
from sklearn.preprocessing import StandardScaler
from sklearn.svm import SVC


def candidates(seed=19):
    return {
        "logistic": make_pipeline(StandardScaler(),LogisticRegression(random_state=seed)),
        "forest": RandomForestClassifier(n_estimators=40,min_samples_leaf=2,random_state=seed),
        "hist_gradient": HistGradientBoostingClassifier(max_iter=40,random_state=seed),
        "rbf_svm": make_pipeline(StandardScaler(),SVC(probability=True,random_state=seed)),
    }
