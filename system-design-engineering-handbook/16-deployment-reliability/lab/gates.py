def promote(error_rate,latency_ms,quality,safety_ok,limits):
    required={'error_rate','latency_ms','quality'}
    if set(limits)!=required or not 0<=error_rate<=1 or not 0<=quality<=1 or latency_ms<0: raise ValueError('invalid values')
    return bool(safety_ok and error_rate<=limits['error_rate'] and latency_ms<=limits['latency_ms'] and quality>=limits['quality'])
