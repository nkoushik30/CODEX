def validate_run(steps,tool_calls,tokens,elapsed_ms,limits):
    values={'steps':steps,'tool_calls':tool_calls,'tokens':tokens,'elapsed_ms':elapsed_ms}
    if set(limits)!=set(values) or any(v<0 for v in values.values()) or any(l<=0 for l in limits.values()): raise ValueError('invalid counters or limits')
    return {k:values[k]<=limits[k] for k in values}
