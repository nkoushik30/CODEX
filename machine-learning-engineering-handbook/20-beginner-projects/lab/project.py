REQUIRED={'objective','data_license','split','baseline','metric','limitations','evidence_tier'}
def validate_project(p):
    if not REQUIRED<=p.keys(): raise ValueError('project README incomplete')
    if p['evidence_tier'] not in ('design','prototype','benchmark','staging','production'): raise ValueError('invalid evidence tier')
    if any(not p[k] for k in REQUIRED): raise ValueError('required sections blank')
    return True
