def weight_bytes(parameters,bytes_per_parameter):
    if parameters<0 or bytes_per_parameter<=0: raise ValueError('invalid model dimensions')
    return parameters*bytes_per_parameter
def kv_cache_bytes(layers,sequence_length,kv_heads,head_dim,bytes_per_value,batch=1):
    if min(layers,sequence_length,kv_heads,head_dim,batch)<1 or bytes_per_value<=0: raise ValueError('dimensions must be positive')
    return 2*layers*sequence_length*kv_heads*head_dim*bytes_per_value*batch
