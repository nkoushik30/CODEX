import java.util.*;

/** Ordered multiset, augmented AVL interval tree and Bloom filter. Unexecuted generation. */
public final class OrderedProbabilistic {
    private OrderedProbabilistic() { }
    public static final class Multiset {
        private final TreeMap<Integer,Long> counts=new TreeMap<>();private long size;
        public void add(int x){long next=Math.incrementExact(size),count=Math.incrementExact(counts.getOrDefault(x,0L));counts.put(x,count);size=next;}
        public boolean removeOne(int x){Long c=counts.get(x);if(c==null)return false;if(c==1)counts.remove(x);else counts.put(x,c-1);size--;return true;}
        public long count(int x){return counts.getOrDefault(x,0L);}
        public long size(){return size;}
        public int distinct(){return counts.size();}
        public OptionalInt first(){return counts.isEmpty()?OptionalInt.empty():OptionalInt.of(counts.firstKey());}
        public OptionalInt ceiling(int x){Integer v=counts.ceilingKey(x);return v==null?OptionalInt.empty():OptionalInt.of(v);}
        public Map<Integer,Long> snapshot(){return Collections.unmodifiableMap(new TreeMap<>(counts));}
    }
    public record Interval(long lo,long hi) {
        public Interval {if(lo>hi)throw new IllegalArgumentException("closed interval");}
        boolean overlaps(Interval b){return lo<=b.hi&&b.lo<=hi;}
    }
    /** Insert-only set of closed intervals. AVL ordering by (lo,hi), max-high augmentation.
     * search returns one overlap, not all overlaps; duplicate insertions are ignored.
     */
    public static final class IntervalTree {
        private static final class Node {
            final Interval key;Node left,right;int height=1;long max;
            Node(Interval key){this.key=key;max=key.hi;}
        }
        private Node root;
        private static int height(Node v){return v==null?0:v.height;}
        private static long max(Node v){return v==null?Long.MIN_VALUE:v.max;}
        private static void pull(Node v){v.height=1+Math.max(height(v.left),height(v.right));v.max=Math.max(v.key.hi,Math.max(max(v.left),max(v.right)));}
        private static Node right(Node v){Node p=v.left;v.left=p.right;p.right=v;pull(v);pull(p);return p;}
        private static Node left(Node v){Node p=v.right;v.right=p.left;p.left=v;pull(v);pull(p);return p;}
        private static int compare(Interval a,Interval b){int c=Long.compare(a.lo,b.lo);return c!=0?c:Long.compare(a.hi,b.hi);}
        private static Node insert(Node v,Interval key){if(v==null)return new Node(key);int c=compare(key,v.key);if(c==0)return v;if(c<0)v.left=insert(v.left,key);else v.right=insert(v.right,key);pull(v);int b=height(v.left)-height(v.right);if(b>1){if(compare(key,v.left.key)>0)v.left=left(v.left);return right(v);}if(b< -1){if(compare(key,v.right.key)<0)v.right=right(v.right);return left(v);}return v;}
        public void add(Interval key){root=insert(root,Objects.requireNonNull(key));}
        public Optional<Interval> overlap(Interval query){Objects.requireNonNull(query);Node v=root;while(v!=null){if(v.key.overlaps(query))return Optional.of(v.key);if(v.left!=null&&v.left.max>=query.lo)v=v.left;else v=v.right;}return Optional.empty();}
    }
    /** Insert-only, no deletions. No false negatives for stable bytes and this instance.
     * Hash arithmetic intentionally wraps long. Fixed seeded mixing is educational,
     * not cryptographic and not an adversarial false-positive guarantee.
     */
    public static final class Bloom {
        private final BitSet bits;private final int m,k;
        public Bloom(int bitCount,int hashes){if(bitCount<1||bitCount>100_000_000||hashes<1||hashes>64)throw new IllegalArgumentException("resource domain");m=bitCount;k=hashes;bits=new BitSet(m);}
        private static long mix(long x){x^=x>>>30;x*=0xbf58476d1ce4e5b9L;x^=x>>>27;x*=0x94d049bb133111ebL;return x^(x>>>31);}
        private static long hash(byte[] bytes,long seed){long h=seed;for(byte b:bytes)h=mix(h^(b&255));return mix(h^bytes.length);}
        private int bit(long h){return (int)Math.floorMod(h,(long)m);}
        public void add(byte[] bytes){Objects.requireNonNull(bytes);long a=hash(bytes,0x9e3779b97f4a7c15L),b=hash(bytes,0xd1b54a32d192ed03L)|1;for(int i=0;i<k;i++)bits.set(bit(a+i*b));}
        public boolean mightContain(byte[] bytes){Objects.requireNonNull(bytes);long a=hash(bytes,0x9e3779b97f4a7c15L),b=hash(bytes,0xd1b54a32d192ed03L)|1;for(int i=0;i<k;i++)if(!bits.get(bit(a+i*b)))return false;return true;}
        public int setBits(){return bits.cardinality();}
    }
    public static void main(String[] args){Multiset bag=new Multiset();bag.add(4);bag.add(4);bag.add(1);bag.removeOne(4);System.out.println(bag.snapshot());IntervalTree tree=new IntervalTree();tree.add(new Interval(5,8));tree.add(new Interval(1,3));System.out.println(tree.overlap(new Interval(3,4)));Bloom filter=new Bloom(1000,5);byte[] key={1,2,3};filter.add(key);System.out.println(filter.mightContain(key));}
}
