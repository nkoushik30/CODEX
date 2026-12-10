import java.util.*;

/** Compact Java17 templates; generated without new compilation or tests. */
public final class RevisionTemplates {
    private RevisionTemplates() { }
    /** First index with a[i]>=target; sorted ascending input, no mutation. */
    public static int lowerBound(int[] a,int target){int l=0,r=a.length;while(l<r){int m=l+(r-l)/2;if(a[m]<target)l=m+1;else r=m;}return l;}
    /** Nonempty shortest range of nonnegative ints with sum>=positive target; 0 if absent. */
    public static int shortestWindow(int[] a,long target){if(target<=0)throw new IllegalArgumentException("positive target");for(int x:a)if(x<0)throw new IllegalArgumentException("nonnegative values");int left=0,best=Integer.MAX_VALUE;long sum=0;for(int right=0;right<a.length;right++){sum+=a[right];while(left<=right&&sum>=target){best=Math.min(best,right-left+1);sum-=a[left++];}}return best==Integer.MAX_VALUE?0:best;}
    public static final class Node {public final int value;public Node left,right;public Node(int value){this.value=value;}}
    /** Proper finite binary tree required: no cycles or shared children. */
    public static List<Integer> preorder(Node root){List<Integer> result=new ArrayList<>();if(root==null)return result;ArrayDeque<Node> stack=new ArrayDeque<>();stack.push(root);while(!stack.isEmpty()){Node v=stack.pop();result.add(v.value);if(v.right!=null)stack.push(v.right);if(v.left!=null)stack.push(v.left);}return result;}
    public static List<Integer> inorder(Node root){List<Integer> result=new ArrayList<>();ArrayDeque<Node> stack=new ArrayDeque<>();Node v=root;while(v!=null||!stack.isEmpty()){while(v!=null){stack.push(v);v=v.left;}v=stack.pop();result.add(v.value);v=v.right;}return result;}
    public static List<Integer> postorder(Node root){List<Integer> result=new ArrayList<>();if(root==null)return result;ArrayDeque<Node> stack=new ArrayDeque<>();stack.push(root);while(!stack.isEmpty()){Node v=stack.pop();result.add(v.value);if(v.left!=null)stack.push(v.left);if(v.right!=null)stack.push(v.right);}Collections.reverse(result);return result;}
    /** Indexed subsets, including empty; duplicate values can produce equal lists. */
    public static List<List<Integer>> subsets(int[] a){if(a.length>20)throw new IllegalArgumentException("exponential output cap");List<List<Integer>> result=new ArrayList<>();choose(a,0,new ArrayList<>(),result);return result;}
    private static void choose(int[] a,int at,List<Integer> path,List<List<Integer>> result){if(at==a.length){result.add(List.copyOf(path));return;}choose(a,at+1,path,result);path.add(a[at]);choose(a,at+1,path,result);path.remove(path.size()-1);}
    /** Lowercase ASCII word-count trie; duplicate inserts supported; no deletion. */
    public static final class Trie {
        private static final class T {final T[] next=new T[26];int terminal,passing;}
        private final T root=new T();
        private static void word(String s){Objects.requireNonNull(s);for(int i=0;i<s.length();i++)if(s.charAt(i)<'a'||s.charAt(i)>'z')throw new IllegalArgumentException("lowercase ASCII");}
        public void add(String s){word(s);if(root.passing==Integer.MAX_VALUE)throw new ArithmeticException("word-count limit");T v=root;v.passing++;for(int i=0;i<s.length();i++){int c=s.charAt(i)-'a';if(v.next[c]==null)v.next[c]=new T();v=v.next[c];v.passing++;}v.terminal++;}
        private T find(String s){word(s);T v=root;for(int i=0;i<s.length();i++){v=v.next[s.charAt(i)-'a'];if(v==null)return null;}return v;}
        public int count(String s){T v=find(s);return v==null?0:v.terminal;}
        public int prefixCount(String s){T v=find(s);return v==null?0:v.passing;}
    }
    public static void main(String[] args){System.out.println(lowerBound(new int[]{1,2,2,4},2));System.out.println(shortestWindow(new int[]{2,3,1,2,4,3},7));Node root=new Node(2);root.left=new Node(1);root.right=new Node(3);System.out.println(preorder(root));System.out.println(inorder(root));System.out.println(postorder(root));System.out.println(subsets(new int[]{1,2}));Trie trie=new Trie();trie.add("a");trie.add("ab");System.out.println(trie.count("a")+" "+trie.prefixCount("a"));}
}
