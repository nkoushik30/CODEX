def series_availability(component_availabilities):
    if not component_availabilities or any(not 0<=x<=1 for x in component_availabilities): raise ValueError('availability values must be in [0,1]')
    result=1.0
    for value in component_availabilities: result*=value
    return result
def recovery_objectives(rto_minutes,rpo_minutes):
    if min(rto_minutes,rpo_minutes)<0: raise ValueError('objectives must be nonnegative')
    return {'rto_minutes':rto_minutes,'rpo_minutes':rpo_minutes}
