def validate_case(case):
    required={'asset','boundary','threat','control','test','owner','residual_risk'}
    if not required<=case.keys(): raise ValueError('case fields missing')
    if any(not str(case[k]).strip() for k in required): raise ValueError('case fields must be nonblank')
    return True
