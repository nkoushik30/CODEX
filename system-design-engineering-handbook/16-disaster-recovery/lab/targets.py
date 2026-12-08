def assess_recovery(actual_rto,actual_rpo,target_rto,target_rpo):
    if min(actual_rto,actual_rpo,target_rto,target_rpo)<0 or min(target_rto,target_rpo)<=0: raise ValueError('invalid recovery times')
    return {'rto_met':actual_rto<=target_rto,'rpo_met':actual_rpo<=target_rpo}
