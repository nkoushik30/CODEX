def ingestion_lag(source_time,index_time):
    if index_time<source_time: raise ValueError('index time precedes source')
    return index_time-source_time
def is_fresh(lag_seconds,slo_seconds):
    if min(lag_seconds,slo_seconds)<0: raise ValueError('lag and SLO must be nonnegative')
    return lag_seconds<=slo_seconds
