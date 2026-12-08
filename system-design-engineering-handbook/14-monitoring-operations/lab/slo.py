"""Small SLO arithmetic helper; defines no production measurement source."""
def error_budget(total_events, target):
    if total_events<=0 or not 0 < target <= 1: raise ValueError('events must be positive and target in (0, 1]')
    return total_events*(1-target)
def burn_rate(observed_bad_fraction, target):
    if not 0 <= observed_bad_fraction <= 1 or not 0 < target < 1: raise ValueError('invalid bad fraction or objective')
    return observed_bad_fraction/(1-target)
