"""Aggregate fixed prompt evaluation records; not an LLM judge."""
from statistics import mean
REQUIRED={'quality','grounding','format','safety','latency_ms','cost'}
def compare(records):
    if not records: raise ValueError('records required')
    groups={}
    for row in records:
        if set(row)!=REQUIRED|{'version','cohort'}: raise ValueError('invalid record fields')
        if any(not isinstance(row[k],(int,float)) for k in REQUIRED): raise ValueError('metrics must be numeric')
        if not 0 <= row['safety'] <= 1: raise ValueError('safety must be between zero and one')
        groups.setdefault((row['version'],row['cohort']),[]).append(row)
    return {key:{metric:mean(r[metric] for r in rows) for metric in REQUIRED} for key,rows in groups.items()}
