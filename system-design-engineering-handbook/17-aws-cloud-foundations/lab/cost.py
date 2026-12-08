def monthly_cost(components):
    if not components or any((not name or hours<0 or rate<0) for name,hours,rate in components): raise ValueError('components need nonnegative hours/rates')
    return sum(hours*rate for _,hours,rate in components)
