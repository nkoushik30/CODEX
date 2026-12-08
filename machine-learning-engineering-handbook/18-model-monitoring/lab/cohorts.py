def outcome_rate(correct,total):
    if total<=0 or not 0<=correct<=total: raise ValueError('invalid matured cohort counts')
    return correct/total
def monitoring_status(labeled,expected):
    if expected<=0 or not 0<=labeled<=expected: raise ValueError('invalid label counts')
    return 'complete' if labeled==expected else 'incomplete'
