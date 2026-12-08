def allowed_failures(total_requests, availability_slo):
    if total_requests<0 or not 0<=availability_slo<=1: raise ValueError('invalid inputs')
    return total_requests*(1-availability_slo)
def burn_rate(observed_bad_fraction, allowed_bad_fraction):
    if not 0<=observed_bad_fraction<=1 or not 0<allowed_bad_fraction<=1: raise ValueError('invalid fractions')
    return observed_bad_fraction/allowed_bad_fraction
