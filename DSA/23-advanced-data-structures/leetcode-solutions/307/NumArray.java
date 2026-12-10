import java.util.*;
/** Standalone practice adapter, generated without execution checks. */
public final class NumArray {
private final RangeStructures.LazySegment tree;
public NumArray(int[] nums){long[] a=new long[nums.length];for(int i=0;i<a.length;i++)a[i]=nums[i];tree=new RangeStructures.LazySegment(a);}
public void update(int index,int value){tree.set(index,value);}
public int sumRange(int left,int right){return Math.toIntExact(tree.query(left,Math.addExact(right,1)).sum());}
}

/** Java 17 educational range structures. New code unexecuted at user request.
 * Index ranges are zero-based half-open [l,r). All stored values, updates,
 * subtree sums and intermediate arithmetic must fit signed long; overflow is
 * a precondition violation (ordinary Java arithmetic wraps). Not thread-safe.
 */
final class RangeStructures {
    private RangeStructures() { }
    private static void range(int n,int l,int r) {
        if(l<0||r<l||r>n)throw new IndexOutOfBoundsException("range");
    }
    private static void index(int n,int i) {
        if(i<0||i>=n)throw new IndexOutOfBoundsException("index");
    }
    /** Fenwick tree = binary indexed tree. Point increment / prefix or range sum. */
    public static final class Fenwick {
        private final long[] bit;
        public Fenwick(int n) {
            if(n<0||n>1_000_000)throw new IllegalArgumentException("size 0..1000000");
            bit=new long[n+1];
        }
        public Fenwick(long[] a) {
            this(a.length);
            for(int i=1;i<bit.length;i++) {
                bit[i]+=a[i-1];int p=i+(i&-i);
                if(p<bit.length)bit[p]+=bit[i];
            }
        }
        public int size(){return bit.length-1;}
        public void add(int i,long delta){index(size(),i);for(int p=i+1;p<bit.length;p+=p&-p)bit[p]+=delta;}
        public long prefix(int end){range(size(),0,end);long s=0;for(int p=end;p>0;p-=p&-p)s+=bit[p];return s;}
        public long sum(int l,int r){range(size(),l,r);return prefix(r)-prefix(l);}
    }
    public record Stats(long sum,long min,long max) { }
    private static final Stats EMPTY=new Stats(0,Long.MAX_VALUE,Long.MIN_VALUE);
    private static Stats merge(Stats a,Stats b){return new Stats(a.sum+b.sum,Math.min(a.min,b.min),Math.max(a.max,b.max));}
    /** Sum/min/max tree with range addition and lazy propagation. */
    public static final class LazySegment {
        private final int n;
        private final long[] sum,min,max,lazy;
        public LazySegment(long[] a) {
            n=a.length;if(n>1_000_000)throw new IllegalArgumentException("size cap");
            int capacity=Math.max(1,4*n);sum=new long[capacity];min=new long[capacity];max=new long[capacity];lazy=new long[capacity];
            if(n>0)build(1,0,n,a);
        }
        private void build(int v,int l,int r,long[] a) {
            if(r-l==1){sum[v]=min[v]=max[v]=a[l];return;}
            int m=(l+r)>>>1;build(2*v,l,m,a);build(2*v+1,m,r,a);pull(v);
        }
        private void pull(int v){sum[v]=sum[2*v]+sum[2*v+1];min[v]=Math.min(min[2*v],min[2*v+1]);max[v]=Math.max(max[2*v],max[2*v+1]);}
        private void apply(int v,int len,long delta){sum[v]+=delta*len;min[v]+=delta;max[v]+=delta;lazy[v]+=delta;}
        private void push(int v,int l,int r) {
            if(lazy[v]!=0&&r-l>1){int m=(l+r)>>>1;apply(2*v,m-l,lazy[v]);apply(2*v+1,r-m,lazy[v]);lazy[v]=0;}
        }
        public void add(int l,int r,long delta){range(n,l,r);if(l<r)add(1,0,n,l,r,delta);}
        private void add(int v,int l,int r,int ql,int qr,long delta) {
            if(qr<=l||r<=ql)return;
            if(ql<=l&&r<=qr){apply(v,r-l,delta);return;}
            push(v,l,r);int m=(l+r)>>>1;add(2*v,l,m,ql,qr,delta);add(2*v+1,m,r,ql,qr,delta);pull(v);
        }
        public Stats query(int l,int r){range(n,l,r);return l==r?EMPTY:query(1,0,n,l,r);}
        private Stats query(int v,int l,int r,int ql,int qr) {
            if(qr<=l||r<=ql)return EMPTY;
            if(ql<=l&&r<=qr)return new Stats(sum[v],min[v],max[v]);
            push(v,l,r);int m=(l+r)>>>1;
            return merge(query(2*v,l,m,ql,qr),query(2*v+1,m,r,ql,qr));
        }
        public void set(int i,long value){index(n,i);long old=query(i,i+1).sum;add(i,i+1,value-old);}
    }
    private record Node(Node left,Node right,long sum) { }
    /** Immutable path-copying sum tree. Each assignment returns an independent version. */
    public static final class PersistentSum {
        private final int n;private final Node root;
        public PersistentSum(long[] a){if(a.length>1_000_000)throw new IllegalArgumentException("size cap");n=a.length;root=n==0?null:build(a,0,n);}
        private PersistentSum(int n,Node root){this.n=n;this.root=root;}
        private static Node build(long[] a,int l,int r){if(r-l==1)return new Node(null,null,a[l]);int m=(l+r)>>>1;Node x=build(a,l,m),y=build(a,m,r);return new Node(x,y,x.sum+y.sum);}
        public PersistentSum set(int i,long value){index(n,i);return new PersistentSum(n,set(root,0,n,i,value));}
        private static Node set(Node v,int l,int r,int i,long value){if(r-l==1)return new Node(null,null,value);int m=(l+r)>>>1;Node x=v.left,y=v.right;if(i<m)x=set(x,l,m,i,value);else y=set(y,m,r,i,value);return new Node(x,y,x.sum+y.sum);}
        public long sum(int l,int r){range(n,l,r);return l==r?0:query(root,0,n,l,r);}
        private static long query(Node v,int l,int r,int ql,int qr){if(qr<=l||r<=ql)return 0;if(ql<=l&&r<=qr)return v.sum;int m=(l+r)>>>1;return query(v.left,l,m,ql,qr)+query(v.right,m,r,ql,qr);}
    }
    /** Static RMQ. Overlapping powers of two work because min is idempotent. */
    public static final class SparseMin {
        private final long[][] table;private final int[] logs;private final int n;
        public SparseMin(long[] a) {
            n=a.length;if(n>1_000_000)throw new IllegalArgumentException("size cap");logs=new int[n+1];for(int i=2;i<=n;i++)logs[i]=logs[i/2]+1;
            table=new long[n==0?0:logs[n]+1][];
            if(n>0){table[0]=a.clone();for(int k=1;k<table.length;k++){int len=1<<k,half=len>>>1;table[k]=new long[n-len+1];for(int i=0;i+len<=n;i++)table[k][i]=Math.min(table[k-1][i],table[k-1][i+half]);}}
        }
        public OptionalLong min(int l,int r){range(n,l,r);if(l==r)return OptionalLong.empty();int k=logs[r-l];return OptionalLong.of(Math.min(table[k][l],table[k][r-(1<<k)]));}
    }
    public static final class SqrtSum {
        private final long[] a,block;private final int width;
        public SqrtSum(long[] values){if(values.length>1_000_000)throw new IllegalArgumentException("size cap");a=values.clone();width=Math.max(1,(int)Math.sqrt(a.length));block=new long[(a.length+width-1)/width];for(int i=0;i<a.length;i++)block[i/width]+=a[i];}
        public void set(int i,long value){index(a.length,i);block[i/width]+=value-a[i];a[i]=value;}
        public long sum(int l,int r){range(a.length,l,r);long s=0;while(l<r&&l%width!=0)s+=a[l++];while(l+width<=r){s+=block[l/width];l+=width;}while(l<r)s+=a[l++];return s;}
    }
    /** Order-preserving distinct ranks. Original input is not modified. */
    public static int[] compress(int[] a) {
        int[] keys=Arrays.stream(a).sorted().distinct().toArray(),ranks=new int[a.length];
        for(int i=0;i<a.length;i++)ranks[i]=Arrays.binarySearch(keys,a[i]);return ranks;
    }
    public record Query(int l,int r) { }
    /** Offline count of distinct values in each half-open range, in original query order. */
    public static int[] moDistinct(int[] a,List<Query> queries) {
        if(a.length>1_000_000||queries.size()>1_000_000)throw new IllegalArgumentException("size cap");
        int n=a.length,width=Math.max(1,(int)Math.sqrt(n));int[] ranks=compress(a),freq=new int[n],answer=new int[queries.size()];
        Integer[] order=new Integer[queries.size()];
        for(int i=0;i<order.length;i++){Query q=queries.get(i);range(n,q.l,q.r);order[i]=i;}
        Arrays.sort(order,(x,y)->{Query p=queries.get(x),q=queries.get(y);int b=p.l/width,c=q.l/width;if(b!=c)return Integer.compare(b,c);return (b&1)==0?Integer.compare(p.r,q.r):Integer.compare(q.r,p.r);});
        int l=0,r=0,distinct=0;
        for(int id:order){Query q=queries.get(id);
            while(l>q.l)if(freq[ranks[--l]]++==0)distinct++;
            while(r<q.r)if(freq[ranks[r++]]++==0)distinct++;
            while(l<q.l)if(--freq[ranks[l++]]==0)distinct--;
            while(r>q.r)if(--freq[ranks[--r]]==0)distinct--;
            answer[id]=distinct;
        }
        return answer;
    }
    public static void main(String[] args) {
        long[] a={2,1,3,4};Fenwick bit=new Fenwick(a);System.out.println(bit.sum(1,4));
        LazySegment tree=new LazySegment(a);tree.add(1,3,2);System.out.println(tree.query(0,4));
        PersistentSum old=new PersistentSum(a),next=old.set(0,9);System.out.println(old.sum(0,4)+" "+next.sum(0,4));
        System.out.println(new SparseMin(a).min(1,4));System.out.println(new SqrtSum(a).sum(1,4));
        System.out.println(Arrays.toString(moDistinct(new int[]{1,2,1,3},List.of(new Query(0,3),new Query(1,4),new Query(2,2)))));
    }
}
