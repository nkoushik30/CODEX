"""LoRA trainable parameter count for one dense projection; estimate only."""
def lora_parameters(input_width, output_width, rank):
    if min(input_width,output_width,rank)<=0: raise ValueError('dimensions and rank must be positive')
    if rank>min(input_width,output_width): raise ValueError('rank exceeds projection dimensions')
    return rank*(input_width+output_width)
