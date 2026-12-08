def fanout_writes(posts_per_second,followers,write_fraction=1):
    if min(posts_per_second,followers)<0 or not 0<=write_fraction<=1: raise ValueError('invalid rates/fraction')
    return posts_per_second*followers*write_fraction
def estimate_storage(events_per_day,bytes_per_event,days,replicas=1):
    if min(events_per_day,bytes_per_event,days,replicas)<=0: raise ValueError('positive assumptions required')
    return events_per_day*bytes_per_event*days*replicas
