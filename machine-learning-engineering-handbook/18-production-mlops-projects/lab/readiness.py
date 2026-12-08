REQUIRED={'owner','data_contract','evaluation','security_review','rollout','monitoring','rollback','limitations'}
def validate_project(p):
    if not REQUIRED<=p.keys(): raise ValueError('production project evidence incomplete')
    if any(not p[k] for k in REQUIRED): raise ValueError('project sections must be nonblank')
    return True
