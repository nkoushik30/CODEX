def token_cost(input_tokens,output_tokens,input_rate,output_rate):
    if min(input_tokens,output_tokens,input_rate,output_rate)<0: raise ValueError('counts/rates must be nonnegative')
    return input_tokens*input_rate+output_tokens*output_rate
