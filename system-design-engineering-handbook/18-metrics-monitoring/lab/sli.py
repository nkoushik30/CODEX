def success_ratio(good,total):
    if total<=0 or not 0<=good<=total: raise ValueError('good count must be within positive eligible total')
    return good/total
def burn_rate(bad_ratio,objective):
    if not 0<=bad_ratio<=1 or not 0<objective<1: raise ValueError('invalid bad ratio/objective')
    return bad_ratio/(1-objective)
