def check_context(input_tokens,output_tokens,context_limit,reserve=0):
    if min(input_tokens,output_tokens,reserve)<0 or context_limit<1: raise ValueError('invalid token counts')
    return input_tokens+output_tokens+reserve<=context_limit
def request_cost(input_tokens,output_tokens,input_rate_per_million,output_rate_per_million):
    if min(input_tokens,output_tokens,input_rate_per_million,output_rate_per_million)<0: raise ValueError('inputs must be nonnegative')
    return (input_tokens*input_rate_per_million+output_tokens*output_rate_per_million)/1_000_000
