def weighted_score(criteria, weights, ratings):
    if set(weights)!=set(criteria) or set(ratings)!=set(criteria) or not criteria: raise ValueError('criteria must match')
    if any(w<0 for w in weights.values()) or sum(weights.values())<=0: raise ValueError('weights must be nonnegative with positive sum')
    if any(not 1<=r<=5 for r in ratings.values()): raise ValueError('ratings must be 1..5')
    total=sum(weights.values())
    return sum(weights[c]*ratings[c] for c in criteria)/total
