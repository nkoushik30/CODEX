def raw_capacity(logical_bytes,replicas,overhead_fraction=0.0,headroom_fraction=0.0):
    if logical_bytes<0 or replicas<1 or not 0<=overhead_fraction<1 or not 0<=headroom_fraction<1: raise ValueError('invalid capacity inputs')
    return logical_bytes*replicas*(1+overhead_fraction)/(1-headroom_fraction)
def restore_hours(bytes_to_restore,throughput_bytes_per_second):
    if bytes_to_restore<0 or throughput_bytes_per_second<=0: raise ValueError('invalid restore inputs')
    return bytes_to_restore/throughput_bytes_per_second/3600
