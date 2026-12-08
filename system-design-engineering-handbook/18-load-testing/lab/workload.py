def offered_requests(rate_per_second,duration_seconds):
    if rate_per_second<0 or duration_seconds<=0: raise ValueError('invalid rate or duration')
    return rate_per_second*duration_seconds
def success_rate(successful,offered):
    if offered<=0 or not 0<=successful<=offered: raise ValueError('invalid counts')
    return successful/offered
