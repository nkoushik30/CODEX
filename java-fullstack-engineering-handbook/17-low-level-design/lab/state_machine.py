TRANSITIONS={'available':{'reserve':'reserved'},'reserved':{'checkout':'checked_out','cancel':'available'},'checked_out':{'return':'available'}}
def transition(state,event):
    try: return TRANSITIONS[state][event]
    except KeyError as e: raise ValueError(f'invalid transition: {state}/{event}') from e
