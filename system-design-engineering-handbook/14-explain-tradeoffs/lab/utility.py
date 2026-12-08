"""Transparent weighted option scoring to expose assumptions, not select architecture automatically."""
def rank(options,weights):
    if not options or not weights: raise ValueError('options and weights are required')
    if any(w<0 for w in weights.values()) or sum(weights.values())<=0: raise ValueError('weights must be nonnegative with positive total')
    names=set(weights)
    if any(set(o)!=names|{'name'} for o in options): raise ValueError('all options must provide every criterion')
    return sorted(((o['name'],sum(o[k]*w for k,w in weights.items())/sum(weights.values())) for o in options),key=lambda x:(-x[1],x[0]))
