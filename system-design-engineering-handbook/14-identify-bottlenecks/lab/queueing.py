def net_backlog_rate(arrival_per_second,service_per_second):
    if min(arrival_per_second,service_per_second)<0: raise ValueError('rates must be nonnegative')
    return arrival_per_second-service_per_second
def drain_seconds(backlog,arrival_per_second,service_per_second):
    net=service_per_second-arrival_per_second
    if backlog<0 or net<=0: raise ValueError('positive net drain capacity required')
    return backlog/net
