import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.OptionalInt;
import java.util.Random;
import java.util.TreeSet;

public final class BstChecks {
    private static int checks;
    private BstChecks() { }
    private static void check(boolean condition){checks++;if(!condition)throw new AssertionError("check "+checks);}
    private static OptionalInt optional(Integer value){return value==null?OptionalInt.empty():OptionalInt.of(value);}
    private static void collect(BstAlgorithms.Node node,List<BstAlgorithms.Node> nodes){if(node==null)return;collect(node.left,nodes);nodes.add(node);collect(node.right,nodes);}
    private static void rejects(Runnable action){boolean failed=false;try{action.run();}catch(IllegalArgumentException e){failed=true;}check(failed);}
    public static void main(String[] args) {
        Random random=new Random(1401);BstAlgorithms.Node root=null;TreeSet<Integer> model=new TreeSet<>();
        for(int op=0;op<12000;op++) {
            int key=random.nextInt(401)-200;
            if(random.nextBoolean()){root=BstAlgorithms.insert(root,key);model.add(key);}else{BstAlgorithms.Node removed=BstAlgorithms.search(root,key);root=BstAlgorithms.delete(root,key);model.remove(key);if(removed!=null)check(removed.left==null&&removed.right==null);}
            check(BstAlgorithms.validate(root));check(BstAlgorithms.inorder(root).equals(new ArrayList<>(model)));check((BstAlgorithms.search(root,key)!=null)==model.contains(key));
            check(BstAlgorithms.minimum(root).equals(optional(model.isEmpty()?null:model.first())));check(BstAlgorithms.maximum(root).equals(optional(model.isEmpty()?null:model.last())));
            for(int query:new int[]{key,Integer.MIN_VALUE,Integer.MAX_VALUE}){check(BstAlgorithms.floor(root,query).equals(optional(model.floor(query))));check(BstAlgorithms.ceiling(root,query).equals(optional(model.ceiling(query))));check(BstAlgorithms.predecessor(root,query).equals(optional(model.lower(query))));check(BstAlgorithms.successor(root,query).equals(optional(model.higher(query))));}
            List<Integer> sorted=new ArrayList<>(model),descending=new ArrayList<>(sorted);Collections.reverse(descending);BstAlgorithms.Iterator iterator=new BstAlgorithms.Iterator(root,true);List<Integer> got=new ArrayList<>();while(iterator.hasNext())got.add(iterator.nextInt());check(got.equals(descending));
            int rank=1+random.nextInt(model.size()+2);check(BstAlgorithms.kth(root,rank,false).equals(rank<=sorted.size()?OptionalInt.of(sorted.get(rank-1)):OptionalInt.empty()));check(BstAlgorithms.kth(root,rank,true).equals(rank<=descending.size()?OptionalInt.of(descending.get(rank-1)):OptionalInt.empty()));
            int low=random.nextInt(501)-250,high=random.nextInt(501)-250;long expected=0;for(int value:model)if(value>=low&&value<=high)expected+=value;check(BstAlgorithms.rangeSum(root,low,high)==expected);
        }
        for(int n=0;n<=100;n++) {
            int[] values=new int[n];for(int i=0;i<n;i++)values[i]=i*3-150;BstAlgorithms.Node balanced=BstAlgorithms.fromSorted(values);check(BstAlgorithms.validate(balanced));List<BstAlgorithms.Node> nodes=new ArrayList<>();collect(balanced,nodes);check(nodes.size()==n);check(!BstAlgorithms.recoverSwapped(balanced));
            if(n>1)for(int trial=0;trial<20;trial++){int a=random.nextInt(n),b=random.nextInt(n-1);if(b>=a)b++;int swap=nodes.get(a).key;nodes.get(a).key=nodes.get(b).key;nodes.get(b).key=swap;check(!BstAlgorithms.validate(balanced));check(BstAlgorithms.recoverSwapped(balanced));for(int i=0;i<n;i++)check(nodes.get(i).key==values[i]);}
        }
        BstAlgorithms.Node cycle=new BstAlgorithms.Node(1);cycle.left=cycle;rejects(()->BstAlgorithms.validate(cycle));rejects(()->BstAlgorithms.fromSorted(new int[]{1,1}));rejects(()->BstAlgorithms.fromSorted(new int[]{2,1}));rejects(()->BstAlgorithms.kth(null,0,false));
        BstAlgorithms.Node extreme=BstAlgorithms.fromSorted(new int[]{Integer.MIN_VALUE,0,Integer.MAX_VALUE});check(BstAlgorithms.validate(extreme));check(BstAlgorithms.rangeSum(extreme,Integer.MIN_VALUE,Integer.MAX_VALUE)==-1);check(BstAlgorithms.lowestCommonAncestor(extreme,Integer.MIN_VALUE,Integer.MAX_VALUE)==extreme);check(BstAlgorithms.lowestCommonAncestor(extreme,1,0)==null);
        BstAlgorithms.Node chain=new BstAlgorithms.Node(0),tail=chain;for(int i=1;i<20000;i++){tail.right=new BstAlgorithms.Node(i);tail=tail.right;}check(BstAlgorithms.validate(chain));check(BstAlgorithms.kth(chain,20000,false).orElseThrow()==19999);check(BstAlgorithms.lowestCommonAncestor(chain,123,19999).key==123);check(BstAlgorithms.rangeSum(chain,0,19999)==199990000L);BstAlgorithms.Node oldRoot=chain;chain=BstAlgorithms.delete(chain,0);check(chain.key==1&&oldRoot.left==null&&oldRoot.right==null);
        BstAlgorithms.Node bad=BstAlgorithms.fromSorted(new int[]{1,2,3,4});List<BstAlgorithms.Node> badNodes=new ArrayList<>();collect(bad,badNodes);int[] invalid={2,1,4,3};for(int i=0;i<4;i++)badNodes.get(i).key=invalid[i];List<Integer> before=BstAlgorithms.inorder(bad);rejects(()->BstAlgorithms.recoverSwapped(bad));check(BstAlgorithms.inorder(bad).equals(before));
        BstAlgorithms.Node duplicate=new BstAlgorithms.Node(1);duplicate.left=new BstAlgorithms.Node(1);rejects(()->BstAlgorithms.recoverSwapped(duplicate));check(duplicate.key==1&&duplicate.left.key==1);
        System.out.println("BST TreeSet / bounds / deletion identity / swapped-key recovery checks passed: "+checks);
    }
}
