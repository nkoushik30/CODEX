def availability(good,total):
    if total<=0 or not 0<=good<=total: raise ValueError('require 0 <= good <= total and total > 0')
    return good/total
def independent_series(*availabilities):
    if not availabilities or any(not 0<=a<=1 for a in availabilities): raise ValueError('valid availability values required')
    return __import__('math').prod(availabilities)
