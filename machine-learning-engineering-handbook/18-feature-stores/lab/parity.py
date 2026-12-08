def compare_features(offline,online,tolerance=0):
    if set(offline)!=set(online) or tolerance<0: raise ValueError('schema/tolerance invalid')
    return {k:abs(float(offline[k])-float(online[k]))<=tolerance for k in offline}
