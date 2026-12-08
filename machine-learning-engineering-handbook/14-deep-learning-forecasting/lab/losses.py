def mae(actual,predicted):
    if not actual or len(actual)!=len(predicted): raise ValueError('equal nonempty arrays required')
    return sum(abs(a-p) for a,p in zip(actual,predicted))/len(actual)
def pinball(actual,predicted,quantile):
    if not 0<quantile<1 or not actual or len(actual)!=len(predicted): raise ValueError('invalid inputs')
    return sum(max(quantile*(a-p),(quantile-1)*(a-p)) for a,p in zip(actual,predicted))/len(actual)
