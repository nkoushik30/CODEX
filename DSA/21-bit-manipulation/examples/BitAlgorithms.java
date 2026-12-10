import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.OptionalLong;
import java.util.Set;

/** Java32-bit words; generated without execution testing after the user's waiver. */
public final class BitAlgorithms {
    private BitAlgorithms() { }
    private static void bit(int position){if(position<0||position>=32)throw new IllegalArgumentException("bit position0..31");}
    public static String binary32(int value){String text=Integer.toBinaryString(value);return "0".repeat(32-text.length())+text;}
    public static int set(int value,int position){bit(position);return value|(1<<position);}
    public static int clear(int value,int position){bit(position);return value&~(1<<position);}
    public static int toggle(int value,int position){bit(position);return value^(1<<position);}
    public static boolean isSet(int value,int position){bit(position);return (value&(1<<position))!=0;}
    public static int leftShift(int value,int distance){bit(distance);return value<<distance;}
    public static int signedRight(int value,int distance){bit(distance);return value>>distance;}
    public static int unsignedRight(int value,int distance){bit(distance);return value>>>distance;}
    public static boolean powerOfTwo(int value){return value>0&&(value&(value-1))==0;}
    public static int countOnes(int value){int count=0;while(value!=0){value&=value-1;count++;}return count;}
    public static int hammingDistance(int a,int b){return countOnes(a^b);}
    public static int[] bitCounts(int n){if(n<0)throw new IllegalArgumentException("nonnegative n");if(n>1_000_000)throw new IllegalStateException("count-table limit");int[] counts=new int[n+1];for(int i=1;i<=n;i++)counts[i]=counts[i>>>1]+(i&1);return counts;}
    /** Preconditions: one value once, every other indexed value exactly twice. */
    public static int singlePairs(int[] values){if(values.length==0)throw new IllegalArgumentException("nonempty occurrence model");int answer=0;for(int value:values)answer^=value;return answer;}
    /** Preconditions: one value once, all others exactly three times; handles every signed int bit. */
    public static int singleTriples(int[] values){if(values.length==0)throw new IllegalArgumentException("nonempty occurrence model");int ones=0,twos=0;for(int value:values){ones=(ones^value)&~twos;twos=(twos^value)&~ones;}return ones;}
    public static int singleAmongK(int[] values,int k){if(k<2||values.length==0)throw new IllegalArgumentException("k>=2/nonempty");int answer=0;for(int bit=0;bit<32;bit++){int residue=0;for(int value:values)residue=(residue+((value>>>bit)&1))%k;if(residue!=0)answer|=1<<bit;}return answer;}
    /** Preconditions: two distinct singles, every other value occurs twice; ascending numeric result. */
    public static int[] twoSingles(int[] values){int all=0;for(int value:values)all^=value;if(all==0)throw new IllegalArgumentException("distinct exceptional XOR required");int low=all&-all,a=0,b=0;for(int value:values)if((value&low)==0)a^=value;else b^=value;return new int[]{Math.min(a,b),Math.max(a,b)};}
    /** Distinctness is a precondition; range checked, no auxiliary duplicate set. */
    public static int missing(int[] values){int n=values.length,answer=n;for(int i=0;i<n;i++){if(values[i]<0||values[i]>n)throw new IllegalArgumentException("values0..n");answer^=i^values[i];}return answer;}
    public static int addWrap(int a,int b){while(b!=0){int carry=(a&b)<<1;a^=b;b=carry;}return a;}
    public static int addChecked(int a,int b){int sum=addWrap(a,b);if(((a^sum)&(b^sum))<0)throw new ArithmeticException("int sum overflow");return sum;}
    /** Truncate toward zero, throw on zero divisor or MIN/-1; no multiply/divide/modulo operator. */
    public static int divideChecked(int dividend,int divisor){if(divisor==0)throw new ArithmeticException("division by zero");long a=Math.abs((long)dividend),b=Math.abs((long)divisor),quotient=0;for(int bit=31;bit>=0;bit--)if(a>=(b<<bit)){a-=b<<bit;quotient|=1L<<bit;}if((dividend<0)^(divisor<0))quotient=-quotient;if(quotient<Integer.MIN_VALUE||quotient>Integer.MAX_VALUE)throw new ArithmeticException("quotient overflow");return (int)quotient;}
    public static int divideClamped(int dividend,int divisor){return dividend==Integer.MIN_VALUE&&divisor==-1?Integer.MAX_VALUE:divideChecked(dividend,divisor);}
    public static List<List<Integer>> subsets(int[] values,int maxResults){if(maxResults<0)throw new IllegalArgumentException("nonnegative budget");if(values.length>20)throw new IllegalStateException("subset teaching limit20");long count=1L<<values.length;if(count>maxResults)throw new IllegalStateException("result budget exceeded");List<List<Integer>> output=new ArrayList<>();for(int mask=0;mask<count;mask++){List<Integer> chosen=new ArrayList<>();for(int i=0;i<values.length;i++)if((mask&(1<<i))!=0)chosen.add(values[i]);output.add(List.copyOf(chosen));}return List.copyOf(output);}
    public static List<Integer> submasks(int mask,int maxResults){if(maxResults<0)throw new IllegalArgumentException("nonnegative budget");long count=1L<<Integer.bitCount(mask);if(count>maxResults)throw new IllegalStateException("result budget exceeded");List<Integer> output=new ArrayList<>();for(int sub=mask;;sub=(sub-1)&mask){output.add(sub);if(sub==0)break;}return List.copyOf(output);}
    public static int binaryToGray(int value){return value^(value>>>1);}
    public static int grayToBinary(int gray){int value=0;for(int bits=gray;bits!=0;bits>>>=1)value^=bits;return value;}
    public static int[] graySequence(int bits){if(bits<0)throw new IllegalArgumentException("nonnegative width");if(bits>20)throw new IllegalStateException("Gray output limit20bits");int[] output=new int[1<<bits];for(int i=0;i<output.length;i++)output[i]=binaryToGray(i);return output;}
    public static int reverseBits(int value){int answer=0;for(int i=0;i<32;i++){answer=(answer<<1)|(value&1);value>>>=1;}return answer;}
    private static void word(long value){if(value<0||value>0xffff_ffffL)throw new IllegalArgumentException("unsigned32 domain");}
    public static long xorZeroTo(long n){word(n);return switch((int)(n&3)){case 0->n;case 1->1;case 2->n+1;default->0;};}
    public static long xorRange(long low,long high){word(low);word(high);if(low>high)throw new IllegalArgumentException("ordered range");return xorZeroTo(high)^(low==0?0:xorZeroTo(low-1));}
    public static long rangeAnd(long low,long high){word(low);word(high);if(low>high)throw new IllegalArgumentException("ordered range");int shifts=0;while(low<high){low>>>=1;high>>>=1;shifts++;}return low<<shifts;}
    /** Distinct input indices, full unsigned XOR objective; expected hash performance. */
    public static OptionalLong maximumXorByPrefixes(int[] values){if(values.length<2)return OptionalLong.empty();int mask=0,answer=0;for(int bit=31;bit>=0;bit--){mask|=1<<bit;Set<Integer> prefixes=new HashSet<>();for(int value:values)prefixes.add(value&mask);int candidate=answer|(1<<bit);for(int prefix:prefixes)if(prefixes.contains(prefix^candidate)){answer=candidate;break;}}return OptionalLong.of(Integer.toUnsignedLong(answer));}
    public static void main(String[] args){System.out.println(binary32(-8));System.out.println(signedRight(-8,1)+" "+unsignedRight(-8,1));System.out.println(countOnes(-1));System.out.println(singleTriples(new int[]{2,2,3,2}));System.out.println(divideChecked(-7,3));System.out.println(submasks(0b101,4));System.out.println(java.util.Arrays.toString(graySequence(2)));System.out.println(maximumXorByPrefixes(new int[]{3,10,5,25,2,8}));}
}
