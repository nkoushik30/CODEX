from sklearn.datasets import make_classification
from sklearn.linear_model import LogisticRegression
from sklearn.model_selection import GridSearchCV, StratifiedKFold
from sklearn.pipeline import make_pipeline
from sklearn.preprocessing import StandardScaler


def run_small_search(seed=7):
    x, y = make_classification(n_samples=160, n_features=8, n_informative=5,
                               random_state=seed, class_sep=0.8)
    model = make_pipeline(StandardScaler(), LogisticRegression(max_iter=500, random_state=seed))
    cv = StratifiedKFold(n_splits=3, shuffle=True, random_state=seed)
    search = GridSearchCV(model, {'logisticregression__C': [0.1, 1.0, 10.0]},
                          scoring='roc_auc', cv=cv, n_jobs=1, refit=True,
                          return_train_score=False)
    search.fit(x, y)
    return search.best_params_, float(search.best_score_), search.best_estimator_
