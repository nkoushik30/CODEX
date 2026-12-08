REQUIRED={'invariant','partition_behavior','failure_mode','recovery','security','slo','owner'}
def validate_review(r):
    if not REQUIRED<=r.keys(): raise ValueError('advanced review incomplete')
    if any(not r[k] for k in REQUIRED): raise ValueError('review sections must be set')
    return True
