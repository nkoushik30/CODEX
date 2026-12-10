import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

/** First jump1, then positive k-1/k/k+1; immutable witness contains stone indices. */
public final class FrogCrossing {
    private FrogCrossing() { }
    private record State(int index,int jump) { }
    public static Optional<List<Integer>> cross(int[] stones){if(stones.length==0)return Optional.empty();if(stones[0]!=0)throw new IllegalArgumentException("start at0");for(int i=1;i<stones.length;i++)if(stones[i]<=stones[i-1])throw new IllegalArgumentException("strictly increasing stones");Map<Integer,Integer> index=new HashMap<>();List<Set<Integer>> jumps=new ArrayList<>();for(int i=0;i<stones.length;i++){index.put(stones[i],i);jumps.add(new HashSet<>());}jumps.get(0).add(0);Map<State,State> parent=new HashMap<>();State terminal=stones.length==1?new State(0,0):null;for(int i=0;i<stones.length;i++)for(int previous:jumps.get(i))for(long step=Math.max(1L,(long)previous-1);step<=(long)previous+1;step++){long destination=(long)stones[i]+step;if(step>Integer.MAX_VALUE||destination>Integer.MAX_VALUE)continue;Integer to=index.get((int)destination);if(to!=null&&jumps.get(to).add((int)step)){State next=new State(to,(int)step);parent.put(next,new State(i,previous));if(to==stones.length-1&&terminal==null)terminal=next;}}if(terminal==null)return Optional.empty();List<Integer> path=new ArrayList<>();State state=terminal;while(state!=null){path.add(state.index());state=parent.get(state);}Collections.reverse(path);return Optional.of(List.copyOf(path));}
    public static void main(String[] args){System.out.println(cross(new int[]{0,1,3,5,6,8,12,17}));System.out.println(cross(new int[]{0,1,2,3,4,8,9,11}));}
}
