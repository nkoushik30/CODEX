def retry_delays(attempts,base,cap):
    if attempts<1 or base<0 or cap<0: raise ValueError('invalid retry settings')
    return [min(base*(2**i),cap) for i in range(attempts-1)]
def remaining_budget(deadline,now,reserve=0):
    if reserve<0: raise ValueError('reserve must be nonnegative')
    return max(0,deadline-now-reserve)
