import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
/** Standalone practice adapter, generated without execution checks. */
public final class Solution {
public java.util.List<java.util.List<Integer>> generate(int n){java.util.List<java.util.List<Integer>> result=new java.util.ArrayList<>();for(var row:CombinatorialMath.pascal(n)){java.util.List<Integer> next=new java.util.ArrayList<>();for(var value:row)next.add(value.intValueExact());result.add(next);}return result;}
}

/** Exact combinatorial counts/probabilities; generated, not executed. */
final class CombinatorialMath {
    private CombinatorialMath() { }
    public static BigInteger factorial(int n){if(n<0)throw new IllegalArgumentException("nonnegative n");if(n>20000)throw new IllegalStateException("factorial domain limit");BigInteger answer=BigInteger.ONE;for(int i=2;i<=n;i++)answer=answer.multiply(BigInteger.valueOf(i));return answer;}
    public static BigInteger choose(int n,int k){if(n<0)throw new IllegalArgumentException("nonnegative n");if(k<0||k>n)return BigInteger.ZERO;k=Math.min(k,n-k);if(k>100000)throw new IllegalStateException("combination work limit");BigInteger answer=BigInteger.ONE;for(int i=1;i<=k;i++)answer=answer.multiply(BigInteger.valueOf((long)n-k+i)).divide(BigInteger.valueOf(i));return answer;}
    public static BigInteger permutations(int n,int k){if(n<0)throw new IllegalArgumentException("nonnegative n");if(k<0||k>n)return BigInteger.ZERO;if(k>100000)throw new IllegalStateException("permutation work limit");BigInteger answer=BigInteger.ONE;for(int i=0;i<k;i++)answer=answer.multiply(BigInteger.valueOf(n-i));return answer;}
    public static List<List<BigInteger>> pascal(int rows){if(rows<0)throw new IllegalArgumentException("nonnegative rows");if(rows>500)throw new IllegalStateException("Pascal output limit");List<List<BigInteger>> result=new ArrayList<>();for(int r=0;r<rows;r++){List<BigInteger> row=new ArrayList<>();for(int c=0;c<=r;c++)row.add(c==0||c==r?BigInteger.ONE:result.get(r-1).get(c-1).add(result.get(r-1).get(c)));result.add(List.copyOf(row));}return List.copyOf(result);}
    public static BigInteger catalan(int n){if(n<0)throw new IllegalArgumentException("nonnegative n");if(n>50000)throw new IllegalStateException("Catalan work limit");return choose(2*n,n).divide(BigInteger.valueOf((long)n+1));}
    private static long gcd(long a,long b){while(b!=0){long r=a%b;a=b;b=r;}return a;}
    /** Count1..limit divisible by at least one positive divisor; no zero/negative events. */
    public static BigInteger divisibleByAny(long limit,long[] input){if(limit<0)throw new IllegalArgumentException("nonnegative bound");for(long d:input)if(d<=0)throw new IllegalArgumentException("positive divisors");long[] divisors=Arrays.stream(input).distinct().filter(d->d<=limit).toArray();if(divisors.length>20)throw new IllegalStateException("inclusion-exclusion event limit20");BigInteger answer=BigInteger.ZERO;for(int mask=1;mask<(1<<divisors.length);mask++){long lcm=1;boolean exceeds=false;for(int i=0;i<divisors.length;i++)if((mask&(1<<i))!=0){long reduced=lcm/gcd(lcm,divisors[i]);if(reduced>limit/divisors[i]){exceeds=true;break;}lcm=reduced*divisors[i];}if(!exceeds){BigInteger count=BigInteger.valueOf(limit/lcm);answer=(Integer.bitCount(mask)&1)==1?answer.add(count):answer.subtract(count);}}return answer;}
    public record Pair(int first,int second) { }
    public static Optional<Pair> sameRemainder(long[] values,int modulus){if(modulus<=0)throw new IllegalArgumentException("positive modulus");Map<Integer,Integer> seen=new HashMap<>();for(int i=0;i<values.length;i++){int remainder=(int)Math.floorMod(values[i],(long)modulus);Integer previous=seen.putIfAbsent(remainder,i);if(previous!=null)return Optional.of(new Pair(previous,i));}return Optional.empty();}
    public record Probability(BigInteger numerator,BigInteger denominator){public Probability {if(denominator.signum()<=0||numerator.signum()<0||numerator.compareTo(denominator)>0)throw new IllegalArgumentException("probability0..1");BigInteger g=numerator.gcd(denominator);numerator=numerator.divide(g);denominator=denominator.divide(g);}}
    public static Probability hypergeometric(int population,int successes,int draws,int wanted){if(population<0||successes<0||successes>population||draws<0||draws>population)throw new IllegalArgumentException("valid population/draws");if(wanted<0||wanted>successes||wanted>draws||draws-wanted>population-successes)return new Probability(BigInteger.ZERO,BigInteger.ONE);BigInteger favorable=choose(successes,wanted).multiply(choose(population-successes,draws-wanted));return new Probability(favorable,choose(population,draws));}
    public static void main(String[] args){System.out.println(choose(5,2));System.out.println(catalan(3));System.out.println(divisibleByAny(10,new long[]{2,3}));System.out.println(sameRemainder(new long[]{8,1,5},3));System.out.println(hypergeometric(5,2,2,1));}
}
