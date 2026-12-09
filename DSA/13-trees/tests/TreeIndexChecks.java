import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public final class TreeIndexChecks {
    private static int checks;
    private TreeIndexChecks() { }
    private static void check(boolean condition){checks++;if(!condition)throw new AssertionError("check "+checks);}
    private static void rejects(Runnable action){boolean failed=false;try{action.run();}catch(IllegalArgumentException e){failed=true;}check(failed);}
    private static void descendants(TreeTraversals.Node node,List<TreeTraversals.Node> out){if(node==null)return;out.add(node);descendants(node.left,out);descendants(node.right,out);}
    public static void main(String[] args) {
        Random random=new Random(1306);TreeIndex empty=new TreeIndex(null);check(empty.size()==0);rejects(()->empty.depth(null));
        for(int trial=0;trial<400;trial++) {
            TreeTraversals.Node root=new TreeTraversals.Node(1);List<TreeTraversals.Node> available=new ArrayList<>();available.add(root);
            for(int i=1,n=1+random.nextInt(35);i<n;i++) {
                TreeTraversals.Node parent=available.get(random.nextInt(available.size())),child=new TreeTraversals.Node(1);
                if(parent.left==null&&parent.right==null){if(random.nextBoolean())parent.left=child;else parent.right=child;}
                else if(parent.left==null)parent.left=child;else parent.right=child;
                if(parent.left!=null&&parent.right!=null)available.remove(parent);available.add(child);
            }
            List<TreeTraversals.Node> nodes=new ArrayList<>();Map<TreeTraversals.Node,TreeTraversals.Node> parents=new IdentityHashMap<>();ArrayDeque<TreeTraversals.Node> queue=new ArrayDeque<>();queue.add(root);parents.put(root,null);
            while(!queue.isEmpty()){TreeTraversals.Node node=queue.remove();nodes.add(node);for(TreeTraversals.Node child:new TreeTraversals.Node[]{node.left,node.right})if(child!=null){parents.put(child,node);queue.add(child);}}
            TreeIndex index=new TreeIndex(root);check(index.size()==nodes.size());
            for(TreeTraversals.Node a:nodes) {
                List<TreeTraversals.Node> ancestors=new ArrayList<>();for(TreeTraversals.Node p=a;p!=null;p=parents.get(p))ancestors.add(p);
                check(index.depth(a)==ancestors.size()-1);for(int k=0;k<ancestors.size();k++)check(index.kthAncestor(a,k).orElseThrow()==ancestors.get(k));check(index.kthAncestor(a,Long.MAX_VALUE).isEmpty());
                List<TreeTraversals.Node> subtree=new ArrayList<>();descendants(a,subtree);
                Map<TreeTraversals.Node,Integer> distances=new IdentityHashMap<>();queue.add(a);distances.put(a,0);
                while(!queue.isEmpty()){TreeTraversals.Node v=queue.remove();for(TreeTraversals.Node next:new TreeTraversals.Node[]{v.left,v.right,parents.get(v)})if(next!=null&&!distances.containsKey(next)){distances.put(next,distances.get(v)+1);queue.add(next);}}
                int eccentricity=0;
                for(TreeTraversals.Node b:nodes) {
                    TreeTraversals.Node expected=b;while(!ancestors.contains(expected))expected=parents.get(expected);
                    check(index.lowestCommonAncestor(a,b)==expected);check(index.distance(a,b)==distances.get(b));check(index.isAncestor(a,b)==subtree.contains(b));check((index.entry(a)<=index.entry(b)&&index.entry(b)<index.exit(a))==subtree.contains(b));eccentricity=Math.max(eccentricity,distances.get(b));
                }
                check(index.burningTime(a)==eccentricity);
                for(int k=0;k<=eccentricity+1;k++){List<TreeTraversals.Node> expected=new ArrayList<>();for(TreeTraversals.Node node:nodes)if(distances.get(node)==k)expected.add(node);check(index.nodesAtDistance(a,k).equals(expected));}
            }
            rejects(()->index.depth(new TreeTraversals.Node(1)));rejects(()->index.kthAncestor(root,-1));rejects(()->index.nodesAtDistance(root,-1));
            TreeTraversals.Node oldLeft=root.left,oldRight=root.right;root.left=null;root.right=null;check(index.size()==nodes.size());for(TreeTraversals.Node node:nodes)check(index.lowestCommonAncestor(root,node)==root);root.left=oldLeft;root.right=oldRight;
        }
        TreeTraversals.Node root=new TreeTraversals.Node(1),tail=root;for(int i=1;i<20000;i++){tail.left=new TreeTraversals.Node(1);tail=tail.left;}TreeIndex deep=new TreeIndex(root);check(deep.depth(tail)==19999);check(deep.kthAncestor(tail,19999).orElseThrow()==root);check(deep.distance(root,tail)==19999);check(deep.burningTime(root)==19999);check(deep.exit(root)==20000);
        System.out.println("Ancestor chain / all-pairs BFS / Euler subtree / snapshot identity checks passed: "+checks);
    }
}
