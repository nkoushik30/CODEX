def downstream_qps(external_rps, calls_per_request, retry_factor=1):
    if min(external_rps,calls_per_request)<0 or retry_factor<1: raise ValueError('invalid load inputs')
    return external_rps*calls_per_request*retry_factor
