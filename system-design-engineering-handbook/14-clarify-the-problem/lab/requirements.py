REQUIRED={'actors','use_cases','latency_p99_ms','availability','rto_minutes','rpo_minutes','non_goals'}
def validate(req):
    missing=REQUIRED-set(req)
    if missing: raise ValueError(f'missing: {sorted(missing)}')
    if req['latency_p99_ms']<=0 or req['rto_minutes']<0 or req['rpo_minutes']<0 or not 0<=req['availability']<=1: raise ValueError('invalid objective')
    if not req['actors'] or not req['use_cases']: raise ValueError('actors/use cases required')
    return True
