def choose_async(predicted_ms,caller_budget_ms):
    if min(predicted_ms,caller_budget_ms)<=0: raise ValueError('budgets must be positive')
    return predicted_ms>caller_budget_ms
def useful_throughput(completed,quality_passed,seconds):
    if seconds<=0 or not 0<=quality_passed<=completed: raise ValueError('invalid counts or duration')
    return quality_passed/seconds
