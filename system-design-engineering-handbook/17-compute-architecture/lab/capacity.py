def n_plus_one_capacity(instances,per_instance,failed_domains=1):
    if instances<=failed_domains or per_instance<=0: raise ValueError('need surviving capacity and positive unit size')
    return (instances-failed_domains)*per_instance
def meets_peak(instances,per_instance,failed_domains,peak):
    if peak<=0: raise ValueError('peak must be positive')
    return n_plus_one_capacity(instances,per_instance,failed_domains)>=peak
