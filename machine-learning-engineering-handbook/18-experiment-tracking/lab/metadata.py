REQUIRED={'run_id','source','data_version','config','environment','seed','metric_definition'}
def validate_run(meta):
    if not REQUIRED<=meta.keys(): raise ValueError('run metadata incomplete')
    if any(meta[k] is None or meta[k]=='' for k in REQUIRED): raise ValueError('run metadata blank')
    return True
