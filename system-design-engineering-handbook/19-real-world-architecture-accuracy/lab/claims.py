REQUIRED={'claim','source_url','accessed','scope','evidence_type','owner'}
def validate_claim(c):
    if not REQUIRED<=c.keys(): raise ValueError('claim evidence metadata incomplete')
    if any(not c[k] for k in REQUIRED): raise ValueError('claim fields must be populated')
    if c['evidence_type'] not in ('documented','assumption','estimate','benchmark','production'): raise ValueError('invalid evidence type')
    return True
