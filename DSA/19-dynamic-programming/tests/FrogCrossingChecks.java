import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public final class FrogCrossingChecks {
    private static long checks;
    private static void check(boolean condition){checks++;if(!condition)throw new AssertionError("check "+checks);}
    /** Exhaustive path tree, no cached state sets or index map. */
    private static boolean model(int[] stones,int at,long previous){if(at==stones.length-1)return true;for(int next=at+1;next<stones.length;next++){long step=(long)stones[next]-stones[at];if(step>=1&&step>=previous-1&&step<=previous+1&&model(stones,next,step))return true;}return false;}
    private static void compare(int[] stones){int[] saved=stones.clone();boolean expected=stones.length>0&&model(stones,0,0);Optional<List<Integer>> found=FrogCrossing.cross(stones);check(found.isPresent()==expected);check(Arrays.equals(stones,saved));found.ifPresent(path->{check(path.get(0)==0&&path.get(path.size()-1)==stones.length-1);long previous=0;for(int i=1;i<path.size();i++){int a=path.get(i-1),b=path.get(i);check(b>a);long step=(long)stones[b]-stones[a];check(step>0&&step>=previous-1&&step<=previous+1);previous=step;}});}
    private static void invalid(Runnable action){boolean caught=false;try{action.run();}catch(IllegalArgumentException expected){caught=true;}check(caught);}
    public static void main(String[] args){compare(new int[]{});for(int mask=0;mask<(1<<12);mask++){int[] stones=new int[1+Integer.bitCount(mask)];int at=1;for(int p=1;p<=12;p++)if((mask&(1<<(p-1)))!=0)stones[at++]=p;compare(stones);}compare(new int[]{0,1,3,5,6,8,12,17});compare(new int[]{0,1,2,3,4,8,9,11});compare(new int[]{0,Integer.MAX_VALUE});compare(new int[]{0,1,Integer.MAX_VALUE});invalid(()->FrogCrossing.cross(new int[]{1}));invalid(()->FrogCrossing.cross(new int[]{0,1,1}));invalid(()->FrogCrossing.cross(new int[]{0,-1}));System.out.println("Frog crossing exhaustive path-tree / witness checks passed: "+checks);}
}
