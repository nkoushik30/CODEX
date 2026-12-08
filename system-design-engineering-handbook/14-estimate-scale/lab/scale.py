SECONDS_PER_DAY=86400
def average_rps(requests_per_day):
    if requests_per_day<0: raise ValueError('requests must be nonnegative')
    return requests_per_day/SECONDS_PER_DAY
def concurrency(rps,latency_seconds):
    if min(rps,latency_seconds)<0: raise ValueError('inputs must be nonnegative')
    return rps*latency_seconds
def storage_bytes(writes_per_day,record_bytes,retention_days,replicas=1):
    if min(writes_per_day,record_bytes,retention_days)<0 or replicas<1: raise ValueError('invalid storage inputs')
    return writes_per_day*record_bytes*retention_days*replicas
