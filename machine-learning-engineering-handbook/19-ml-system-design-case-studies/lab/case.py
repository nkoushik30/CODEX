REQUIRED={'product_decision','label_timing','baseline','offline_eval','online_eval','data_flow','privacy','failure_mode','owner','evidence_level'}
def validate_case(case):
    if not REQUIRED<=case.keys(): raise ValueError('ML case sections incomplete')
    if case['evidence_level'] not in ('design','prototype','benchmark','staging','production'): raise ValueError('unknown evidence level')
    if any(not case[k] for k in REQUIRED): raise ValueError('case fields must be set')
    return True
