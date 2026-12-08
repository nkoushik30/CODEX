def daily_storage(writes_per_day,bytes_per_record,retention_days,replicas=1):
    if min(writes_per_day,bytes_per_record,retention_days,replicas)<=0: raise ValueError('all inputs must be positive')
    return writes_per_day*bytes_per_record*retention_days*replicas
def code_space(alphabet_size,length):
    if min(alphabet_size,length)<=0: raise ValueError('alphabet and length must be positive')
    return alphabet_size**length
