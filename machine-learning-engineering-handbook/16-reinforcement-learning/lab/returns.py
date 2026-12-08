def discounted_return(rewards,gamma,terminated=True):
    if not 0<=gamma<=1 or not rewards: raise ValueError('gamma in [0,1] and rewards required')
    if any(not isinstance(r,(int,float)) for r in rewards): raise ValueError('rewards must be numeric')
    return sum((gamma**t)*r for t,r in enumerate(rewards))
def q_learning_target(reward,gamma,max_next,terminated):
    if not 0<=gamma<=1: raise ValueError('gamma must be in [0,1]')
    return reward if terminated else reward+gamma*max_next
