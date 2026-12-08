def should_abort(error_rate, latency_ms, max_error_rate, max_latency_ms):
    values=(error_rate,max_error_rate)
    if any(not 0<=x<=1 for x in values) or min(latency_ms,max_latency_ms)<0: raise ValueError('invalid threshold')
    return error_rate>max_error_rate or latency_ms>max_latency_ms
