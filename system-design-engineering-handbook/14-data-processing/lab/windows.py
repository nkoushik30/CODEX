def tumbling_counts(events,window_seconds,watermark):
    if window_seconds<=0: raise ValueError('window must be positive')
    counts={}; late=[]
    for timestamp,key in events:
        if timestamp<watermark: late.append((timestamp,key)); continue
        start=(timestamp//window_seconds)*window_seconds
        counts[(start,key)]=counts.get((start,key),0)+1
    return counts,late
