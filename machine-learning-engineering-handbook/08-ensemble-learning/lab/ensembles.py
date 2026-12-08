from sklearn.ensemble import RandomForestClassifier, HistGradientBoostingClassifier


def candidate_models(seed=17):
    return {
        "forest": RandomForestClassifier(n_estimators=40, min_samples_leaf=2, random_state=seed),
        "boosting": HistGradientBoostingClassifier(max_iter=40, max_leaf_nodes=7, random_state=seed),
    }
