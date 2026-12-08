def shard_counts(keys, shard_for, shard_count):
    if shard_count<1: raise ValueError('shard_count must be positive')
    counts=[0]*shard_count
    for key in keys:
        shard=shard_for(key)
        if not 0<=shard<shard_count: raise ValueError('invalid shard assignment')
        counts[shard]+=1
    return counts
def cache_freshness(ttl_seconds, max_stale_seconds):
    if ttl_seconds<0 or max_stale_seconds<0: raise ValueError('durations must be nonnegative')
    return {'fresh_for':ttl_seconds,'stale_limit':max_stale_seconds}
