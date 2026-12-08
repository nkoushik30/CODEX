REQUIRED={'requirements','estimates','api_data','architecture','workflow','scaling','reliability','security','operations','cost_tradeoffs','validation'}
def validate_hld(hld):
    if not REQUIRED<=hld.keys(): raise ValueError('HLD sections missing')
    if any(not hld[k] for k in REQUIRED): raise ValueError('HLD sections must be populated')
    return True
