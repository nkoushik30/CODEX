def scaling_efficiency(single_time,parallel_time,workers):
    if min(single_time,parallel_time,workers)<=0: raise ValueError('inputs must be positive')
    return single_time/(workers*parallel_time)
def cost_per_useful(results,cost):
    useful=sum(1 for x in results if x)
    if not results or cost<0 or useful==0: raise ValueError('positive useful outputs and nonnegative cost required')
    return cost/useful
