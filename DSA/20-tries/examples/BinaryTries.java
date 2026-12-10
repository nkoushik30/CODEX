import java.util.OptionalLong;

/** Full32-bit unsigned XOR ordering; generated without further tests at user request. */
public final class BinaryTries {
    private BinaryTries() { }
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
    public static long pairsInXorRange(int[] values,long low,long high){if(low<0||low>high||high>0xffff_ffffL)throw new IllegalArgumentException("unsigned32 range");Multiset trie=new Multiset();long answer=0;for(int value:values){answer=Math.addExact(answer,trie.countXorLess(value,high+1)-trie.countXorLess(value,low));trie.insert(value);}return answer;}
    private static final class PersistentNode {final PersistentNode zero,one;final int count;PersistentNode(PersistentNode zero,PersistentNode one,int count){this.zero=zero;this.one=one;this.count=count;}}
    private static int count(PersistentNode node){return node==null?0:node.count;}
    private static PersistentNode child(PersistentNode node,int bit){return node==null?null:bit==0?node.zero:node.one;}
    private static PersistentNode insert(PersistentNode previous,int value,int bit){if(bit<0)return new PersistentNode(null,null,count(previous)+1);PersistentNode zero=child(previous,0),one=child(previous,1);if(((value>>>bit)&1)==0)zero=insert(zero,value,bit-1);else one=insert(one,value,bit-1);return new PersistentNode(zero,one,count(previous)+1);}
    public static final class RangeIndex {
        private final PersistentNode[] prefix;
        public RangeIndex(int[] values){prefix=new PersistentNode[Math.addExact(values.length,1)];for(int i=0;i<values.length;i++)prefix[i+1]=insert(prefix[i],values[i],31);}
        public OptionalLong maxXor(int from,int to,int value){if(from<0||from>to||to>=prefix.length)throw new IllegalArgumentException("half-open index range");if(from==to)return OptionalLong.empty();PersistentNode a=prefix[from],b=prefix[to];long answer=0;for(int bit=31;bit>=0;bit--){int d=(value>>>bit)&1,preferred=d^1;if(count(child(b,preferred))-count(child(a,preferred))>0){answer|=1L<<bit;a=child(a,preferred);b=child(b,preferred);}else{a=child(a,d);b=child(b,d);}}return OptionalLong.of(answer);}
    }
    private abstract static class CritNode { }
    private static final class Leaf extends CritNode {final int key;Leaf(int key){this.key=key;}}
    private static final class Branch extends CritNode {final int bit;CritNode zero,one;Branch(int bit,CritNode zero,CritNode one){this.bit=bit;this.zero=zero;this.one=one;}}
    /** Crit-bit Patricia SET: only discriminating bit positions are stored, unlike fixed-depth multiset. */
    public static final class PatriciaSet {
        private CritNode root;private long size;
        public long size(){return size;}
        private static int direction(int value,int bit){return (value>>>bit)&1;}
        public boolean contains(int value){CritNode node=root;while(node instanceof Branch branch)node=direction(value,branch.bit)==0?branch.zero:branch.one;return node instanceof Leaf leaf&&leaf.key==value;}
        public boolean add(int value){if(root==null){root=new Leaf(value);size=1;return true;}CritNode node=root;while(node instanceof Branch branch)node=direction(value,branch.bit)==0?branch.zero:branch.one;int old=((Leaf)node).key;if(old==value)return false;int differing=31-Integer.numberOfLeadingZeros(value^old);Branch parent=null;int side=0;node=root;while(node instanceof Branch branch&&branch.bit>differing){parent=branch;side=direction(value,branch.bit);node=side==0?branch.zero:branch.one;}Leaf leaf=new Leaf(value);Branch added=direction(value,differing)==0?new Branch(differing,leaf,node):new Branch(differing,node,leaf);if(parent==null)root=added;else if(side==0)parent.zero=added;else parent.one=added;size++;return true;}
        public boolean remove(int value){CritNode node=root;Branch parent=null,grand=null;int side=0,grandSide=0;while(node instanceof Branch branch){grand=parent;grandSide=side;parent=branch;side=direction(value,branch.bit);node=side==0?branch.zero:branch.one;}if(!(node instanceof Leaf leaf)||leaf.key!=value)return false;if(parent==null)root=null;else{CritNode sibling=side==0?parent.one:parent.zero;if(grand==null)root=sibling;else if(grandSide==0)grand.zero=sibling;else grand.one=sibling;}size--;return true;}
        public OptionalLong maxXor(int value){CritNode node=root;if(node==null)return OptionalLong.empty();while(node instanceof Branch branch)node=direction(value,branch.bit)==0?branch.one:branch.zero;return OptionalLong.of(Integer.toUnsignedLong(value^((Leaf)node).key));}
    }
    public static void main(String[] args){System.out.println(maximumPair(new int[]{3,10,5,25,2,8}));System.out.println(pairsInXorRange(new int[]{1,4,2,7},2,6));RangeIndex range=new RangeIndex(new int[]{3,10,5,25});System.out.println(range.maxXor(1,3,7));PatriciaSet set=new PatriciaSet();set.add(3);set.add(10);set.add(25);System.out.println(set.maxXor(5));}
}
