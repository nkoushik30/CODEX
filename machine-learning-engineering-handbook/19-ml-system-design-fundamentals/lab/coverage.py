REQUIRED={'problem','target_time','baseline','offline_metric','online_metric','privacy','rollback','owner'}
def design_ready(d):
    return REQUIRED<=d.keys() and all(d[k] for k in REQUIRED)
