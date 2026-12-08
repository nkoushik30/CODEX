def calculate(subtotal, strategy):
    if subtotal<0: raise ValueError('subtotal must be nonnegative')
    result=strategy(subtotal)
    if result<0: raise ValueError('strategy returned invalid price')
    return result
def regular(x): return x
def member_discount(x): return x*.9
