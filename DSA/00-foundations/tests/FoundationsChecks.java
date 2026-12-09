import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Random;

public final class FoundationsChecks {
    private static int checks;
    private FoundationsChecks() { }
    private static void check(boolean ok){checks++;if(!ok)throw new AssertionError("foundation check "+checks);}
    private static FastIO.Reader reader(String text){return new FastIO.Reader(new ByteArrayInputStream(text.getBytes(StandardCharsets.US_ASCII)));}
    private static void rejects(String text) throws Exception {
        boolean rejected=false;try{reader(text).nextLong();}catch(NumberFormatException|EOFException expected){rejected=true;}check(rejected);
    }
    public static void main(String[] args) throws Exception {
        FoundationsLab.DynamicIntArray array=new FoundationsLab.DynamicIntArray();
        for(int i=0;i<10000;i++){
            array.append(i);check(array.get(i)==i);check(array.size()==i+1);
            check(array.copiedElements()<2L*(i+1));check(array.capacity()>=array.size());
        }
        check(FoundationsLab.binarySearchComparisons(new int[]{2,5,7,11,14,18,22},11)==1);
        check(FoundationsLab.binarySearchComparisons(new int[]{2,5,7,11,14,18,22},23)==3);
        check(FoundationsLab.binarySearchComparisons(new int[]{},23)==0);
        boolean bad=false;try{array.get(-1);}catch(IndexOutOfBoundsException expected){bad=true;}check(bad);
        var low=new FoundationsLab.Job(Integer.MIN_VALUE,"a");var high=new FoundationsLab.Job(Integer.MAX_VALUE,"z");
        check(low.compareTo(high)<0);check(high.compareTo(low)>0);
        check(FoundationsLab.sortJobs(List.of(high,low)).equals(List.of(low,high)));
        check(new FoundationsLab.Pair<>("x",1).equals(new FoundationsLab.Pair<>("x",1)));
        check(reader(Long.toString(Long.MIN_VALUE)).nextLong()==Long.MIN_VALUE);check(reader(Long.toString(Long.MAX_VALUE)).nextLong()==Long.MAX_VALUE);
        check(reader(" \t\r\n+0 -0").nextLong()==0);
        for(String text:List.of("","   ","+","-","12a","9223372036854775808","-9223372036854775809","--1"))rejects(text);
        FastIO.Reader ints=reader("-2147483648 2147483647");check(ints.nextInt()==Integer.MIN_VALUE);check(ints.nextInt()==Integer.MAX_VALUE);
        bad=false;try{reader("2147483648").nextInt();}catch(NumberFormatException expected){bad=true;}check(bad);
        FastIO.Reader eof=reader("42");check(eof.nextLong()==42);
        for(int i=0;i<2;i++){bad=false;try{eof.nextLong();}catch(EOFException expected){bad=true;}check(bad);}
        Random random=new Random(120120L);StringBuilder text=new StringBuilder();long[] values=new long[1000];
        for(int i=0;i<values.length;i++){values[i]=random.nextLong();text.append(values[i]).append(i%2==0?'\n':' ');}
        FastIO.Reader generated=reader(text.toString());for(long value:values)check(generated.nextLong()==value);
        int[] counts={1,2,3,8,9,16};long[] expectedCopies={0,1,3,7,15,15};
        for(int i=0;i<counts.length;i++)check(FoundationsExercises.doublingCopies(counts[i])==expectedCopies[i]);
        for(int count=0;count<300;count++)for(int step=1;step<=10;step++)check(FoundationsExercises.fixedIncrementCopies(count,step)==FoundationsExercises.simulateFixedIncrement(count,step));
        check(FoundationsExercises.sumInput("3 \t+0\r\n-0 7")==7);
        check(FoundationsExercises.allValuePairs(new int[]{3,3,2,4,4,2},6).equals(List.of(new FoundationsExercises.IntPair(2,4),new FoundationsExercises.IntPair(3,3))));
        check(FoundationsExercises.allValuePairs(new int[]{3},6).isEmpty());
        check(FoundationsLab.sortJobs(List.of(new FoundationsLab.Job(4,"c"),new FoundationsLab.Job(4,"a"),new FoundationsLab.Job(4,"b"))).stream().map(FoundationsLab.Job::name).toList().equals(List.of("a","b","c")));
        check((long)50000*50000==2500000000L);
        bad=false;try{Math.addExact(Long.MAX_VALUE,1);}catch(ArithmeticException expected){bad=true;}check(bad);
        System.out.println("Foundations assertions: "+checks+"; 10000 appends, 1000 numeric round trips");
    }
}
