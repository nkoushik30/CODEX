import java.math.BigInteger;
import java.util.*;
import java.util.random.RandomGenerator;

/** Sweep, meet-in-middle, offline distinct queries and sampling. Unexecuted generation. */
public final class OfflineRandomAlgorithms {
    private OfflineRandomAlgorithms() { }
    public record Segment(long lo,long hi){public Segment{if(lo>hi)throw new IllegalArgumentException("half-open segment");}}
    /** Exact length of union of half-open intervals, including long-extreme coordinates. */
    public static BigInteger unionLength(List<Segment> intervals){TreeMap<Long,Integer> events=new TreeMap<>();for(Segment s:intervals){if(s.lo==s.hi)continue;events.merge(s.lo,1,Math::addExact);events.merge(s.hi,-1,Math::addExact);}BigInteger sum=BigInteger.ZERO;Long previous=null;long active=0;for(var event:events.entrySet()){long x=event.getKey();if(previous!=null&&active>0)sum=sum.add(BigInteger.valueOf(x).subtract(BigInteger.valueOf(previous)));active+=event.getValue();previous=x;}return sum;}
    /** Exact target subset count; indexed duplicates are distinct choices; empty subset included.
     * n<=40, |element|<=1e12, |target|<=1e14 keep all differences within long.
     */
    public static long subsetCount(long[] a,long target){if(a.length>40||target< -100_000_000_000_000L||target>100_000_000_000_000L)throw new IllegalArgumentException("domain");for(long x:a)if(x< -1_000_000_000_000L||x>1_000_000_000_000L)throw new IllegalArgumentException("element domain");int mid=a.length/2;long[] left=sums(a,0,mid),right=sums(a,mid,a.length);Arrays.sort(right);long count=0;for(long x:left){long need=target-x;count+=bound(right,need,true)-bound(right,need,false);}return count;}
    private static long[] sums(long[] a,int l,int r){long[] sums=new long[1<<(r-l)];for(int mask=1;mask<sums.length;mask++){int bit=Integer.numberOfTrailingZeros(mask);sums[mask]=sums[mask&(mask-1)]+a[l+bit];}return sums;}
    private static int bound(long[] a,long key,boolean upper){int l=0,r=a.length;while(l<r){int m=(l+r)>>>1;if(a[m]<key||(upper&&a[m]==key))l=m+1;else r=m;}return l;}
    public record Query(int l,int r) { }
    /** Sweep queries by right endpoint; a Fenwick mark tracks each value's last occurrence. */
    public static int[] distinct(int[] a,List<Query> queries){if(a.length>1_000_000||queries.size()>1_000_000)throw new IllegalArgumentException("cap");Integer[] order=new Integer[queries.size()];for(int i=0;i<order.length;i++){Query q=queries.get(i);if(q.l<0||q.r<q.l||q.r>a.length)throw new IndexOutOfBoundsException("range");order[i]=i;}Arrays.sort(order,Comparator.comparingInt(i->queries.get(i).r));int[] bit=new int[a.length+1],answer=new int[order.length];Map<Integer,Integer> last=new HashMap<>();int end=0;for(int id:order){Query q=queries.get(id);while(end<q.r){Integer old=last.put(a[end],end);if(old!=null)add(bit,old,-1);add(bit,end,1);end++;}answer[id]=prefix(bit,q.r)-prefix(bit,q.l);}return answer;}
    private static void add(int[] bit,int i,int delta){for(int p=i+1;p<bit.length;p+=p&-p)bit[p]+=delta;}
    private static int prefix(int[] bit,int end){int sum=0;for(int p=end;p>0;p-=p&-p)sum+=bit[p];return sum;}
    /** Uniform k-subset of stream positions; output remains a reservoir, not sorted positions.
     * Stream must have <=Long.MAX_VALUE items. null elements are allowed.
     */
    public static <T> List<T> reservoir(Iterator<T> stream,int k,RandomGenerator random){if(k<0||k>1_000_000)throw new IllegalArgumentException("sample cap");Objects.requireNonNull(stream);Objects.requireNonNull(random);List<T> result=new ArrayList<>();long seen=0;while(stream.hasNext()){T value=stream.next();seen=Math.incrementExact(seen);if(result.size()<k)result.add(value);else if(k>0){long at=random.nextLong(seen);if(at<k)result.set((int)at,value);}}return Collections.unmodifiableList(result);}
    public static void shuffle(int[] a,RandomGenerator random){Objects.requireNonNull(random);for(int i=a.length-1;i>0;i--){int j=random.nextInt(i+1),t=a[i];a[i]=a[j];a[j]=t;}}
    /** Iterative randomized three-way quickselect; mutates array; zero-based sorted rank. */
    public static int select(int[] a,int rank,RandomGenerator random){Objects.requireNonNull(random);if(rank<0||rank>=a.length)throw new IndexOutOfBoundsException("rank");int l=0,r=a.length;while(true){int pivot=a[l+random.nextInt(r-l)],lt=l,at=l,gt=r;while(at<gt){if(a[at]<pivot){int t=a[lt];a[lt++]=a[at];a[at++]=t;}else if(a[at]>pivot){int t=a[--gt];a[gt]=a[at];a[at]=t;}else at++;}if(rank<lt)r=lt;else if(rank>=gt)l=gt;else return pivot;}}
    public static void main(String[] args){System.out.println(unionLength(List.of(new Segment(1,4),new Segment(3,6))));System.out.println(subsetCount(new long[]{1,2,3},3));System.out.println(Arrays.toString(distinct(new int[]{1,2,1,3},List.of(new Query(0,3),new Query(1,4)))));System.out.println(reservoir(List.of(1,2,3,4).iterator(),2,new Random(7)));int[] a={1,2,3,4};shuffle(a,new Random(7));System.out.println(Arrays.toString(a));System.out.println(select(new int[]{4,1,3,3,2},2,new Random(7)));}
}
