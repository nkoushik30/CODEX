import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public final class TreeRelationChecks {
    private static int checks;
    private TreeRelationChecks() { }
    private static void check(boolean condition){checks++;if(!condition)throw new AssertionError("check "+checks);}
    private static TreeTraversals.Node copy(TreeTraversals.Node node){if(node==null)return null;TreeTraversals.Node result=new TreeTraversals.Node(node.value);result.left=copy(node.left);result.right=copy(node.right);return result;}
    private static String encode(TreeTraversals.Node node,boolean mirror){return node==null?"#":node.value+","+encode(mirror?node.right:node.left,mirror)+","+encode(mirror?node.left:node.right,mirror);}
    private static void paths(TreeTraversals.Node node,List<Integer> path,List<List<Integer>> output){if(node==null)return;path.add(node.value);if(node.left==null&&node.right==null)output.add(List.copyOf(path));else{paths(node.left,path,output);paths(node.right,path,output);}path.remove(path.size()-1);}
    private static long starts(TreeTraversals.Node node,long sum,long target){if(node==null)return 0;long next=sum+node.value;return(next==target?1:0)+starts(node.left,next,target)+starts(node.right,next,target);}
    private static long allStarts(TreeTraversals.Node node,long target){return node==null?0:starts(node,0,target)+allStarts(node.left,target)+allStarts(node.right,target);}
    private static void preorder(TreeTraversals.Node node,List<TreeTraversals.Node> output){if(node==null)return;output.add(node);preorder(node.left,output);preorder(node.right,output);}
    private static boolean contains(TreeTraversals.Node root,TreeTraversals.Node candidate){if(candidate==null)return true;if(root==null)return false;return encode(root,false).equals(encode(candidate,false))||contains(root.left,candidate)||contains(root.right,candidate);}
    public static void main(String[] args) {
        check(TreeRelations.rootToLeafPaths(null).isEmpty());check(TreeRelations.rootToLeafSum(null,0).isEmpty());check(TreeRelations.countDownwardSum(null,0)==0);check(TreeRelations.symmetric(null));check(TreeRelations.identical(null,null));check(TreeRelations.containsSubtree(null,null));
        Random random=new Random(1305);
        for(int trial=0;trial<2000;trial++) {
            TreeTraversals.Node root=new TreeTraversals.Node(random.nextInt(7)-3);List<TreeTraversals.Node> available=new ArrayList<>();available.add(root);
            for(int i=1,n=1+random.nextInt(25);i<n;i++) {
                TreeTraversals.Node parent=available.get(random.nextInt(available.size())),child=new TreeTraversals.Node(random.nextInt(7)-3);
                if(parent.left==null&&parent.right==null){if(random.nextBoolean())parent.left=child;else parent.right=child;}
                else if(parent.left==null)parent.left=child;else parent.right=child;
                if(parent.left!=null&&parent.right!=null)available.remove(parent);available.add(child);
            }
            String before=encode(root,false);List<List<Integer>> expected=new ArrayList<>();paths(root,new ArrayList<>(),expected);check(TreeRelations.rootToLeafPaths(root).equals(expected));
            for(long target:new long[]{-5,0,5,Long.MIN_VALUE,Long.MAX_VALUE}) {
                List<List<Integer>> filtered=expected.stream().filter(path->path.stream().mapToLong(Integer::longValue).sum()==target).toList();
                check(TreeRelations.rootToLeafSum(root,target).equals(filtered));check(TreeRelations.countDownwardSum(root,target)==allStarts(root,target));
            }
            check(TreeRelations.symmetric(root)==encode(root.left,false).equals(encode(root.right,true)));TreeTraversals.Node duplicate=copy(root);check(TreeRelations.identical(root,duplicate));check(TreeRelations.identical(root,null)==false);
            TreeTraversals.Node candidate=trial%2==0?root.left:new TreeTraversals.Node(99);check(TreeRelations.containsSubtree(root,candidate)==contains(root,candidate));check(encode(root,false).equals(before));
            List<TreeTraversals.Node> nodes=new ArrayList<>();preorder(duplicate,nodes);TreeRelations.flatten(duplicate);TreeTraversals.Node current=duplicate;
            for(TreeTraversals.Node wanted:nodes){check(current==wanted);check(current.left==null);current=current.right;}check(current==null);
            String mirror=encode(root,true);check(TreeRelations.invert(root)==root);check(encode(root,false).equals(mirror));TreeRelations.invert(root);check(encode(root,false).equals(before));
        }
        TreeTraversals.Node zeros=new TreeTraversals.Node(0);zeros.left=new TreeTraversals.Node(0);zeros.left.left=new TreeTraversals.Node(0);check(TreeRelations.countDownwardSum(zeros,0)==6);
        TreeTraversals.Node deep=new TreeTraversals.Node(1),tail=deep;for(int i=1;i<20000;i++){tail.right=new TreeTraversals.Node(1);tail=tail.right;}check(TreeRelations.rootToLeafSum(deep,20000).get(0).size()==20000);check(TreeRelations.countDownwardSum(deep,1)==20000);TreeRelations.invert(deep);check(deep.left!=null&&deep.right==null);TreeRelations.flatten(deep);int count=0;for(TreeTraversals.Node p=deep;p!=null;p=p.right){check(p.left==null);count++;}check(count==20000);
        System.out.println("Tree path / pair relation / transform identity independent checks passed: "+checks);
    }
}
