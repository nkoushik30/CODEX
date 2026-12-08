def utilization(arrival_rate,service_rate):
    if arrival_rate<0 or service_rate<=0: raise ValueError('invalid rates')
    return arrival_rate/service_rate
def estimated_wait(arrival_rate,service_rate):
    u=utilization(arrival_rate,service_rate)
    if u>=1: return float('inf')
    return u/(service_rate-arrival_rate)
