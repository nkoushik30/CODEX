import java.math.BigInteger;
import java.util.*;

/** Concrete DP optimizations with proven restricted costs. New code unexecuted. */
public final class OptimizedDynamicPrograms {
    private OptimizedDynamicPrograms() { }
    private static final long INF=Long.MAX_VALUE/4;
    private static long[] prefix(long[] weights){long[] p=new long[weights.length+1];for(int i=0;i<weights.length;i++){if(weights[i]<0)throw new IllegalArgumentException("nonnegative weights required");p[i+1]=Math.addExact(p[i],weights[i]);if(p[i+1]>1_000_000_000L)throw new IllegalArgumentException("total <= 1e9");}return p;}
    /** Split into exactly groups nonempty contiguous segments; sum squared segment weights.
     * Nonnegative weights make this cost Monge and optimal split indices monotone.
     */
    public static long squaredPartition(long[] weights,int groups) {
        int n=weights.length;if(n==0&&groups==0)return 0;
        if(groups<1||groups>n||n>50_000||(long)n*groups>2_000_000)throw new IllegalArgumentException("partition domain/work cap");
        long[] p=prefix(weights),prev=new long[n+1];Arrays.fill(prev,INF);prev[0]=0;
        for(int layer=1;layer<=groups;layer++){long[] next=new long[n+1];Arrays.fill(next,INF);fill(layer,n,layer-1,n-1,p,prev,next);prev=next;}
        return prev[n];
    }
    private static void fill(int l,int r,int optL,int optR,long[] p,long[] prev,long[] next){
        if(l>r)return;int mid=(l+r)>>>1,best=optL;long value=INF;
        for(int j=optL;j<=Math.min(optR,mid-1);j++)if(prev[j]!=INF){long d=p[mid]-p[j],candidate=prev[j]+d*d;if(candidate<value){value=candidate;best=j;}}
        next[mid]=value;fill(l,mid-1,optL,best,p,prev,next);fill(mid+1,r,best,optR,p,prev,next);
    }
    /** Optimal adjacent merge / alphabetic binary tree cost, Knuth optimization.
     * dp[l][r]=sum(l..r)+min_k(dp[l][k]+dp[k+1][r]), singleton cost 0.
     */
    public static long adjacentMerge(long[] weights) {
        int n=weights.length;if(n>1000)throw new IllegalArgumentException("quadratic memory cap");long[] p=prefix(weights);if(n==0)return 0;
        long[][] dp=new long[n][n];int[][] opt=new int[n][n];for(int i=0;i<n;i++)opt[i][i]=i;
        for(int len=2;len<=n;len++)for(int l=0;l+len<=n;l++){int r=l+len-1,from=opt[l][r-1],to=Math.min(r-1,opt[l+1][r]);long best=Long.MAX_VALUE;
            for(int k=from;k<=to;k++){long candidate=dp[l][k]+dp[k+1][r];if(candidate<best){best=candidate;opt[l][r]=k;}}
            dp[l][r]=best+p[r+1]-p[l];
        }
        return dp[0][n-1];
    }
    public record Line(BigInteger slope,BigInteger intercept) {
        public Line {Objects.requireNonNull(slope);Objects.requireNonNull(intercept);}
        public Line(long slope,long intercept){this(BigInteger.valueOf(slope),BigInteger.valueOf(intercept));}
        public BigInteger at(long x){return slope.multiply(BigInteger.valueOf(x)).add(intercept);}
    }
    /** Min line envelope at fixed, known x coordinates: discrete Li Chao tree.
     * No monotone slope/query assumptions; exact BigInteger comparisons.
     */
    public static final class LiChao {
        private static final class Node{Line line;Node left,right;Node(Line line){this.line=line;}}
        private final long[] xs;private Node root;
        public LiChao(long[] coordinates){if(coordinates.length<1||coordinates.length>200_000)throw new IllegalArgumentException("coordinate domain");xs=Arrays.stream(coordinates).sorted().distinct().toArray();}
        public void add(Line line){root=add(root,0,xs.length-1,Objects.requireNonNull(line));}
        private Node add(Node v,int l,int r,Line line){if(v==null)return new Node(line);int m=(l+r)>>>1;boolean left=line.at(xs[l]).compareTo(v.line.at(xs[l]))<0,mid=line.at(xs[m]).compareTo(v.line.at(xs[m]))<0;if(mid){Line old=v.line;v.line=line;line=old;}if(l==r)return v;if(left!=mid)v.left=add(v.left,l,m,line);else v.right=add(v.right,m+1,r,line);return v;}
        public Optional<BigInteger> min(long x){int at=Arrays.binarySearch(xs,x);if(at<0)throw new IllegalArgumentException("unregistered x");BigInteger answer=null;Node v=root;int l=0,r=xs.length-1;while(v!=null){BigInteger value=v.line.at(x);if(answer==null||value.compareTo(answer)<0)answer=value;if(l==r)break;int m=(l+r)>>>1;if(at<=m){v=v.left;r=m;}else{v=v.right;l=m+1;}}return Optional.ofNullable(answer);}
    }
    public static void main(String[] args){System.out.println(squaredPartition(new long[]{1,2,3},2));System.out.println(adjacentMerge(new long[]{1,2,3}));LiChao hull=new LiChao(new long[]{0,1,2,3});hull.add(new Line(2,1));hull.add(new Line(-1,5));System.out.println(hull.min(3));}
}
