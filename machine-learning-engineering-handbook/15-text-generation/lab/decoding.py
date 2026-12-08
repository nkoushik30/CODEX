from math import exp
def probabilities(logits,temperature=1.0):
    if not logits or temperature<=0: raise ValueError('nonempty logits and positive temperature required')
    scaled=[x/temperature for x in logits]; mx=max(scaled); ex=[exp(x-mx) for x in scaled]; total=sum(ex)
    return [x/total for x in ex]
def greedy(logits):
    if not logits: raise ValueError('logits required')
    return max(range(len(logits)),key=lambda i:logits[i])
def within_context(input_tokens,output_limit,context_limit):
    if min(input_tokens,output_limit)<0 or context_limit<1: raise ValueError('invalid token budget')
    return input_tokens+output_limit<=context_limit
