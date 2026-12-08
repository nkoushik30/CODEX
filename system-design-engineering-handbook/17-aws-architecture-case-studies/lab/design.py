REQUIRED={'workload','trust_boundary','data_store','failure_mode','recovery_target','cost_driver','owner'}
def validate_design(d):
    if not REQUIRED<=d.keys(): raise ValueError('design review fields missing')
    if any(not d[k] for k in REQUIRED): raise ValueError('design review fields must be set')
    return True
