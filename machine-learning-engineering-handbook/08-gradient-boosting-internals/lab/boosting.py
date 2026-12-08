from sklearn.ensemble import HistGradientBoostingRegressor


def model(learning_rate=0.1, max_iter=80, max_leaf_nodes=7):
    if not 0 < learning_rate <= 1 or max_iter < 1 or max_leaf_nodes < 2:
        raise ValueError("invalid boosting configuration")
    return HistGradientBoostingRegressor(learning_rate=learning_rate,max_iter=max_iter,max_leaf_nodes=max_leaf_nodes,random_state=23)
