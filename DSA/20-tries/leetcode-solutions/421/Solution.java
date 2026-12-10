import java.util.*;
/** Generated without execution checks at the user request. */
public final class Solution {
public int findMaximumXOR(int[] nums){for(int value:nums)if(value<0)throw new IllegalArgumentException("nonnegative practice domain");return Math.toIntExact(maximumPair(nums).orElse(0));}
    private static final class Node {final Node[] child=new Node[2];long count;}
    public static final class Multiset {
        private final Node root=new Node();
        public long size(){return root.count;}
        public void insert(int value){root.count=Math.addExact(root.count,1);Node node=root;for(int bit=31;bit>=0;bit--){int d=(value>>>bit)&1;if(node.child[d]==null)node.child[d]=new Node();node=node.child[d];node.count++;}}
        public boolean deleteOne(int value){Node[] path=new Node[33];int[] branch=new int[32];path[0]=root;for(int i=0,bit=31;bit>=0;i++,bit--){branch[i]=(value>>>bit)&1;path[i+1]=path[i].child[branch[i]];if(path[i+1]==null||path[i+1].count==0)return false;}for(Node n:path)n.count--;for(int i=31;i>=0;i--)if(path[i+1].count==0)path[i].child[branch[i]]=null;else break;return true;}
        public OptionalLong maxXor(int value){if(root.count==0)return OptionalLong.empty();Node node=root;long answer=0;for(int bit=31;bit>=0;bit--){int d=(value>>>bit)&1,opposite=d^1;if(node.child[opposite]!=null&&node.child[opposite].count>0){answer|=1L<<bit;node=node.child[opposite];}else node=node.child[d];}return OptionalLong.of(answer);}
        public long countXorLess(int value,long exclusive){if(exclusive<=0||root.count==0)return 0;if(exclusive>=(1L<<32))return root.count;long answer=0;Node node=root;for(int bit=31;bit>=0&&node!=null;bit--){int d=(value>>>bit)&1;if(((exclusive>>>bit)&1)!=0){if(node.child[d]!=null)answer=Math.addExact(answer,node.child[d].count);node=node.child[d^1];}else node=node.child[d];}return answer;}
    }

    public static OptionalLong maximumPair(int[] values){Multiset trie=new Multiset();OptionalLong best=OptionalLong.empty();for(int value:values){OptionalLong candidate=trie.maxXor(value);if(candidate.isPresent()&&(best.isEmpty()||candidate.getAsLong()>best.getAsLong()))best=candidate;trie.insert(value);}return best;}
}
