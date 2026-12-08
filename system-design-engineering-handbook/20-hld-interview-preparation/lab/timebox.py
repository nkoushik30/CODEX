def allocate(total_minutes,requirements=8,estimates=5,architecture=12,deep_dive=15,close=5):
    parts=[requirements,estimates,architecture,deep_dive,close]
    if total_minutes<=0 or any(x<0 for x in parts): raise ValueError('invalid time allocation')
    if sum(parts)>total_minutes: raise ValueError('allocation exceeds total interview time')
    return {'requirements':requirements,'estimates':estimates,'architecture':architecture,'deep_dive':deep_dive,'close':close,'buffer':total_minutes-sum(parts)}
