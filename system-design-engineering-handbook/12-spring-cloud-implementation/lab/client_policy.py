def validate_policy(connect_ms,read_ms,attempts,deadline_ms):
    if min(connect_ms,read_ms,deadline_ms)<1 or attempts<1: raise ValueError('positive limits required')
    if connect_ms+read_ms*attempts>deadline_ms: raise ValueError('attempt budget exceeds deadline')
    return True
