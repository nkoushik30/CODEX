REQUIRED={'versions','evaluation','subgroups','threat_model','incident_plan','capacity','rollback','residual_risk','owner'}
def validate_advanced_review(r):
    if not REQUIRED<=r.keys(): raise ValueError('advanced evidence incomplete')
    if any(not r[k] for k in REQUIRED): raise ValueError('advanced evidence blank')
    if r['evaluation'] not in ('offline','benchmark','staging','production'): raise ValueError('label evidence accurately')
    return True
