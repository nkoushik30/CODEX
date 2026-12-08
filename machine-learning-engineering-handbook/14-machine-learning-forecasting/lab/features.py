def lag_features(history,origin,lags):
    if origin>len(history) or origin<0 or any(l<1 or origin-l<0 for l in lags): raise ValueError('lag unavailable at origin')
    return {f'lag_{l}':history[origin-l] for l in lags}
def require_known_future(values,origin,horizon):
    if len(values)<origin+horizon: raise ValueError('future covariate unavailable')
    return values[origin:origin+horizon]
