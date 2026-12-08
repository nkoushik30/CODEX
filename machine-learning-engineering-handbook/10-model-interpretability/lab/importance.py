from sklearn.inspection import permutation_importance


def permutation_scores(estimator, x, y, *, scoring='accuracy', repeats=5, seed=0):
    if repeats < 1:
        raise ValueError('repeats must be positive')
    result = permutation_importance(estimator, x, y, scoring=scoring,
                                    n_repeats=repeats, random_state=seed)
    return result.importances_mean, result.importances_std
