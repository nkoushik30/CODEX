def estimate_storage(records,bytes_per_record,index_fraction,replicas,retention_factor=1):
    if records<=0 or bytes_per_record<=0 or replicas<=0 or retention_factor<=0 or not 0<=index_fraction<=10: raise ValueError('invalid storage assumptions')
    raw=records*bytes_per_record*retention_factor
    return raw*(1+index_fraction)*replicas
