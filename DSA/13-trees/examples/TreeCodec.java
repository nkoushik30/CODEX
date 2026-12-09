import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;

public final class TreeCodec {
    private TreeCodec() { }
    private record Slot(TreeTraversals.Node node) { }
    private record Attach(TreeTraversals.Node parent,boolean right) { }
    public static String serialize(TreeTraversals.Node root) {
        TreeMetrics.analyze(root);StringBuilder output=new StringBuilder();ArrayDeque<Slot> work=new ArrayDeque<>();work.push(new Slot(root));
        while(!work.isEmpty()){TreeTraversals.Node node=work.pop().node();if(output.length()!=0)output.append(',');if(node==null)output.append('#');else{output.append(node.value);work.push(new Slot(node.right));work.push(new Slot(node.left));}}
        return output.toString();
    }
    private static Integer value(String token) {
        if(token.equals("#"))return null;if(token.isEmpty())throw new IllegalArgumentException("empty token");
        int start=token.charAt(0)=='-'?1:0;if(start==token.length())throw new IllegalArgumentException("missing digits");for(int i=start;i<token.length();i++)if(token.charAt(i)<'0'||token.charAt(i)>'9')throw new IllegalArgumentException("invalid integer token");return Integer.valueOf(token);
    }
    /** Preorder grammar tree := # | int,tree,tree. Budget limits accepted nonnull nodes. */
    public static TreeTraversals.Node deserialize(String encoded,int maxNodes) {
        if(maxNodes<0)throw new IllegalArgumentException("negative budget");String[] tokens=encoded.split(",",-1);Integer first=value(tokens[0]);
        if(first==null){if(tokens.length!=1)throw new IllegalArgumentException("extra tokens");return null;}
        if(maxNodes==0)throw new IllegalArgumentException("node budget exceeded");TreeTraversals.Node root=new TreeTraversals.Node(first);int count=1;ArrayDeque<Attach> work=new ArrayDeque<>();work.push(new Attach(root,true));work.push(new Attach(root,false));
        for(int i=1;i<tokens.length;i++) {
            if(work.isEmpty())throw new IllegalArgumentException("extra tokens");Attach slot=work.pop();Integer parsed=value(tokens[i]);TreeTraversals.Node child=null;
            if(parsed!=null){if(count==maxNodes)throw new IllegalArgumentException("node budget exceeded");count++;child=new TreeTraversals.Node(parsed);}
            if(slot.right())slot.parent().right=child;else slot.parent().left=child;
            if(child!=null){work.push(new Attach(child,true));work.push(new Attach(child,false));}
        }
        if(!work.isEmpty())throw new IllegalArgumentException("missing child tokens");return root;
    }
    public static TreeTraversals.Node fromPreorderInorder(int[] preorder,int[] inorder){return reconstruct(preorder,inorder,false);}
    public static TreeTraversals.Node fromPostorderInorder(int[] postorder,int[] inorder){return reconstruct(postorder,inorder,true);}
    private static TreeTraversals.Node reconstruct(int[] traversal,int[] inorder,boolean postorder) {
        if(traversal.length!=inorder.length)throw new IllegalArgumentException("length mismatch");int n=inorder.length;if(n==0)return null;
        Map<Integer,Integer> positions=new HashMap<>();for(int i=0;i<n;i++)if(positions.put(inorder[i],i)!=null)throw new IllegalArgumentException("duplicate values");boolean[] seen=new boolean[n];
        for(int item:traversal){Integer position=positions.get(item);if(position==null||seen[position])throw new IllegalArgumentException("value mismatch/duplicate");seen[position]=true;}
        int cursor=postorder?n-1:0,step=postorder?-1:1;TreeTraversals.Node root=new TreeTraversals.Node(traversal[postorder?n-1:0]);ArrayDeque<TreeTraversals.Node> work=new ArrayDeque<>();work.push(root);
        for(int i=1;i<n;i++) {
            if(cursor<0||cursor>=n||work.isEmpty())throw new IllegalArgumentException("inconsistent traversals");TreeTraversals.Node parent=work.peek(),node=new TreeTraversals.Node(traversal[postorder?n-1-i:i]);
            if(parent.value!=inorder[cursor]){if(postorder)parent.right=node;else parent.left=node;}
            else{while(!work.isEmpty()&&cursor>=0&&cursor<n&&work.peek().value==inorder[cursor]){parent=work.pop();cursor+=step;}if(postorder)parent.left=node;else parent.right=node;}
            work.push(node);
        }
        while(!work.isEmpty()&&cursor>=0&&cursor<n&&work.peek().value==inorder[cursor]){work.pop();cursor+=step;}
        if(!work.isEmpty()||cursor!=(postorder?-1:n))throw new IllegalArgumentException("inconsistent traversals");return root;
    }
    public static void main(String[] args) {
        String encoded=serialize(TreeTraversals.sample());System.out.println(encoded);System.out.println(serialize(deserialize(encoded,6)));
        System.out.println(serialize(fromPreorderInorder(new int[]{1,2,3},new int[]{2,1,3})));
    }
}
