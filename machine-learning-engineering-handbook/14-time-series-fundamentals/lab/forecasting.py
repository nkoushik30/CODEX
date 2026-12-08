def chronological_split(values,cutoff):
    if not 0<cutoff<len(values): raise ValueError('cutoff must split nonempty train/test')
    return values[:cutoff],values[cutoff:]
def mae(actual,predicted):
    if not actual or len(actual)!=len(predicted): raise ValueError('equal nonempty arrays required')
    return sum(abs(a-p) for a,p in zip(actual,predicted))/len(actual)
