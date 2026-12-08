def aggregate_capacity(per_replica_rps,replicas,efficiency):
    if per_replica_rps<0 or replicas<1 or not 0<efficiency<=1: raise ValueError('invalid scale inputs')
    return per_replica_rps*replicas*efficiency
def replicas_needed(target_rps,per_replica_rps,efficiency):
    if target_rps<0 or per_replica_rps<=0 or not 0<efficiency<=1: raise ValueError('invalid scale inputs')
    return int((target_rps/(per_replica_rps*efficiency))+0.999999999)
