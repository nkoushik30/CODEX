def authorize_experiment(scope,stop_signal,baseline,owner,production=False):
    if not scope or not stop_signal or not baseline or not owner: raise ValueError('scope, stop signal, baseline and owner required')
    if production and scope!='small-cohort': raise ValueError('production experiment must use bounded cohort')
    return True
