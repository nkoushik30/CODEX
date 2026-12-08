import math
def validate_vector(values,dimension,minimum,maximum):
    if dimension<=0 or len(values)!=dimension: raise ValueError('dimension mismatch')
    if any(not isinstance(v,(int,float)) or not math.isfinite(v) or not minimum<=v<=maximum for v in values): raise ValueError('invalid value')
    return True
