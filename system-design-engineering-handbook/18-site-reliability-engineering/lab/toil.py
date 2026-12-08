def annual_hours(occurrences_per_week,minutes_each,weeks=52):
    if min(occurrences_per_week,minutes_each,weeks)<0: raise ValueError('inputs must be nonnegative')
    return occurrences_per_week*minutes_each*weeks/60
