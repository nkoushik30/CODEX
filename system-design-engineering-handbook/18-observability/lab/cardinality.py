def series_count(label_sets,limit):
    if limit<=0: raise ValueError('limit must be positive')
    if any(not isinstance(labels,tuple) for labels in label_sets): raise ValueError('labels must be tuples')
    count=len(set(label_sets))
    return {'count':count,'within_limit':count<=limit}
