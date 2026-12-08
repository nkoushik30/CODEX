def retry_delays(base,cap,attempts):
    if base<=0 or cap<=0 or attempts<0: raise ValueError('positive delays and nonnegative attempts required')
    return [min(cap,base*(2**i)) for i in range(attempts)]
def may_retry(transient,idempotent,remaining_ms,delay_ms):
    return bool(transient and idempotent and remaining_ms>delay_ms and delay_ms>0)
