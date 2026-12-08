def route_finding(finding):
    required={'id','severity','account','resource','owner','runbook'}
    if not required<=finding.keys(): raise ValueError('finding routing metadata missing')
    if finding['severity'] not in ('critical','high','medium','low'): raise ValueError('unknown severity')
    if finding['severity'] in ('critical','high') and not finding['runbook']: raise ValueError('high severity needs runbook')
    return 'page' if finding['severity']=='critical' else 'ticket'
