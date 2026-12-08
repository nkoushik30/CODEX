def accept_feedback(consented,contains_sensitive,retention_days):
    if retention_days<0: raise ValueError('retention must be nonnegative')
    return bool(consented and not contains_sensitive and retention_days>0)
