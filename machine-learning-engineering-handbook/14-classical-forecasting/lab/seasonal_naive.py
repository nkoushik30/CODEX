def forecast(values,season,horizon):
    if season<1 or horizon<1 or len(values)<season: raise ValueError('insufficient data or invalid horizon')
    return [values[-season+i%season] for i in range(horizon)]
