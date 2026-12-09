import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public final class TreeCodecChecks {
    private static int checks;
    private TreeCodecChecks() { }
    private static void check(boolean condition){checks++;if(!condition)throw new AssertionError("check "+checks);}
    private static void rejects(Runnable action){boolean failed=false;try{action.run();}catch(IllegalArgumentException e){failed=true;}check(failed);}
    private static String reference(TreeTraversals.Node node){return node==null?"#":node.value+","+reference(node.left)+","+reference(node.right);}
    private static int[] array(List<Integer> values){return values.stream().mapToInt(Integer::intValue).toArray();}
    public static void main(String[] args) {
        check(TreeCodec.serialize(null).equals("#"));check(TreeCodec.deserialize("#",0)==null);check(TreeCodec.fromPreorderInorder(new int[]{},new int[]{})==null);check(TreeCodec.fromPostorderInorder(new int[]{},new int[]{})==null);Random random=new Random(1308);
        for(int trial=0;trial<3000;trial++) {
            TreeTraversals.Node root=new TreeTraversals.Node(0);List<TreeTraversals.Node> available=new ArrayList<>();available.add(root);int n=1+random.nextInt(40);
            for(int i=1;i<n;i++) {
                TreeTraversals.Node parent=available.get(random.nextInt(available.size())),child=new TreeTraversals.Node(i%2==0?i:-i);
                if(parent.left==null&&parent.right==null){if(random.nextBoolean())parent.left=child;else parent.right=child;}
                else if(parent.left==null)parent.left=child;else parent.right=child;
                if(parent.left!=null&&parent.right!=null)available.remove(parent);available.add(child);
            }
            String expected=reference(root),encoded=TreeCodec.serialize(root);check(encoded.equals(expected));TreeTraversals.Node decoded=TreeCodec.deserialize(encoded,n);check(reference(decoded).equals(expected));check(decoded!=root);rejects(()->TreeCodec.deserialize(encoded,n-1));
            int[] pre=array(TreeTraversals.preorderIterative(root)),in=array(TreeTraversals.inorderIterative(root)),post=array(TreeTraversals.postorderIterative(root));int[] savedPre=pre.clone(),savedIn=in.clone(),savedPost=post.clone();
            check(reference(TreeCodec.fromPreorderInorder(pre,in)).equals(expected));check(reference(TreeCodec.fromPostorderInorder(post,in)).equals(expected));check(Arrays.equals(pre,savedPre));check(Arrays.equals(in,savedIn));check(Arrays.equals(post,savedPost));check(reference(root).equals(expected));
        }
        for(String invalid:List.of("","#,#","1,#","1,#,#,#","1,,#","+,#,#","-,#,#","1, #,#","2147483648,#,#","1,#,#,"))rejects(()->TreeCodec.deserialize(invalid,100));
        rejects(()->TreeCodec.deserialize("#",-1));rejects(()->TreeCodec.fromPreorderInorder(new int[]{1,2,3},new int[]{3,1,2}));rejects(()->TreeCodec.fromPostorderInorder(new int[]{2,3,1},new int[]{3,1,2}));rejects(()->TreeCodec.fromPreorderInorder(new int[]{1,1},new int[]{1,2}));rejects(()->TreeCodec.fromPostorderInorder(new int[]{1},new int[]{}));rejects(()->TreeCodec.fromPreorderInorder(new int[]{1,2},new int[]{1,1}));
        TreeTraversals.Node duplicate=new TreeTraversals.Node(7);duplicate.left=new TreeTraversals.Node(7);check(reference(TreeCodec.deserialize(TreeCodec.serialize(duplicate),2)).equals(reference(duplicate)));
        TreeTraversals.Node extreme=new TreeTraversals.Node(Integer.MIN_VALUE);extreme.right=new TreeTraversals.Node(Integer.MAX_VALUE);check(reference(TreeCodec.deserialize(TreeCodec.serialize(extreme),2)).equals(reference(extreme)));
        int n=20000;int[] pre=new int[n],in=new int[n],post=new int[n];for(int i=0;i<n;i++){pre[i]=i;in[i]=i;post[i]=n-1-i;}
        TreeTraversals.Node deep=TreeCodec.fromPreorderInorder(pre,in);String encoded=TreeCodec.serialize(deep);check(TreeCodec.serialize(TreeCodec.fromPostorderInorder(post,in)).equals(encoded));check(TreeCodec.serialize(TreeCodec.deserialize(encoded,n)).equals(encoded));check(TreeMetrics.analyze(deep).maximumDepth()==n);
        System.out.println("Tree codec grammar / traversal reconstruction / immutable-input independent checks passed: "+checks);
    }
}
