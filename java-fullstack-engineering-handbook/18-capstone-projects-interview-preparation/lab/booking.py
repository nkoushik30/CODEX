def overlaps(a_start,a_end,b_start,b_end):
    if a_start>=a_end or b_start>=b_end: raise ValueError('interval must have positive duration')
    return a_start<b_end and b_start<a_end
def can_book(existing,start,end): return not any(overlaps(start,end,a,b) for a,b in existing)
