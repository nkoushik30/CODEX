from math import sqrt
def cosine(a,b):
    if len(a)!=len(b) or not a: raise ValueError('equal nonempty vectors required')
    na=sqrt(sum(x*x for x in a)); nb=sqrt(sum(x*x for x in b))
    if not na or not nb: raise ValueError('zero vector')
    return sum(x*y for x,y in zip(a,b))/(na*nb)
def table_bytes(vocabulary,dimension,bytes_per_value):
    if min(vocabulary,dimension,bytes_per_value)<1: raise ValueError('positive dimensions required')
    return vocabulary*dimension*bytes_per_value
