import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
/** Standalone practice adapter, generated without execution checks. */
public final class Solution {
public int trailingZeroes(int n){return Math.toIntExact(NumberTheory.trailingZerosFactorial(n));}
}

/** Exact number theory; generated without execution checks at user request. */
final class NumberTheory {
    private NumberTheory() { }
    public record Bezout(BigInteger gcd,BigInteger x,BigInteger y) { }
    public static BigInteger gcd(BigInteger a,BigInteger b){a=a.abs();b=b.abs();while(b.signum()!=0){BigInteger r=a.mod(b);a=b;b=r;}return a;}
    public static BigInteger gcd(long a,long b){return gcd(BigInteger.valueOf(a),BigInteger.valueOf(b));}
    public static Bezout extended(BigInteger a,BigInteger b){BigInteger r0=a.abs(),r1=b.abs(),s0=BigInteger.ONE,s1=BigInteger.ZERO,t0=BigInteger.ZERO,t1=BigInteger.ONE;while(r1.signum()!=0){BigInteger q=r0.divide(r1),r=r0.subtract(q.multiply(r1)),s=s0.subtract(q.multiply(s1)),t=t0.subtract(q.multiply(t1));r0=r1;r1=r;s0=s1;s1=s;t0=t1;t1=t;}if(a.signum()<0)s0=s0.negate();if(b.signum()<0)t0=t0.negate();return new Bezout(r0,s0,t0);}
    public static BigInteger lcm(BigInteger a,BigInteger b){return a.signum()==0||b.signum()==0?BigInteger.ZERO:a.divide(gcd(a,b)).multiply(b).abs();}
    public static boolean primeTrial(long n){if(n<2)return false;if((n&1)==0)return n==2;for(long d=3;d<=n/d;d+=2)if(n%d==0)return false;return true;}
    /** Deterministic Miller-Rabin base set for the positive signed64-bit subset of the64-bit domain. */
    public static boolean prime64(long n){if(n<2)return false;for(int p:new int[]{2,3,5,7,11,13,17,19,23,29,31,37})if(n%p==0)return n==p;long d=n-1;int shifts=Long.numberOfTrailingZeros(d);d>>>=shifts;BigInteger modulus=BigInteger.valueOf(n),minusOne=modulus.subtract(BigInteger.ONE);for(long base:new long[]{2,325,9375,28178,450775,9780504,1795265022}){long a=base%n;if(a==0)continue;BigInteger x=BigInteger.valueOf(a).modPow(BigInteger.valueOf(d),modulus);if(x.equals(BigInteger.ONE)||x.equals(minusOne))continue;boolean passed=false;for(int r=1;r<shifts;r++){x=x.multiply(x).mod(modulus);if(x.equals(minusOne)){passed=true;break;}}if(!passed)return false;}return true;}
    public static List<Integer> sieve(int limit){if(limit<0)throw new IllegalArgumentException("nonnegative limit");if(limit>10_000_000)throw new IllegalStateException("sieve domain limit");boolean[] composite=new boolean[limit+1];List<Integer> primes=new ArrayList<>();for(int p=2;p<=limit;p++)if(!composite[p]){primes.add(p);if((long)p*p<=limit)for(long m=(long)p*p;m<=limit;m+=p)composite[(int)m]=true;}return List.copyOf(primes);}
    private static long sqrt(long n){long r=(long)Math.sqrt(n);while(r+1<=n/(r+1))r++;while(r>0&&r>n/r)r--;return r;}
    public static List<Long> segmented(long low,long high){if(low<0||low>high)throw new IllegalArgumentException("ordered nonnegative interval");if(high>1_000_000_000_000L||high-low+1>1_000_000)throw new IllegalStateException("segmented sieve domain limit");int size=(int)(high-low+1);boolean[] composite=new boolean[size];for(int p:sieve((int)sqrt(high))){long first=Math.max((long)p*p,(low/p+(low%p==0?0:1))*p);for(long m=first;m<=high;m+=p)composite[(int)(m-low)]=true;}for(long n=low;n<=Math.min(high,1);n++)composite[(int)(n-low)]=true;List<Long> primes=new ArrayList<>();for(int i=0;i<size;i++)if(!composite[i])primes.add(low+i);return List.copyOf(primes);}
    public static Map<Long,Integer> factors(long n){if(n<1)throw new IllegalArgumentException("positive n");Map<Long,Integer> factors=new TreeMap<>();long value=n;if(value>1&&prime64(value)){factors.put(value,1);return java.util.Collections.unmodifiableMap(factors);}for(long p=2;p<=value/p;p=p==2?3:p+2)if(value%p==0){int count=0;do{value/=p;count++;}while(value%p==0);factors.put(p,count);if(value>1&&prime64(value))break;}if(value>1)factors.put(value,1);return java.util.Collections.unmodifiableMap(factors);}
    public static List<Long> divisors(long n){if(n<1)throw new IllegalArgumentException("positive n");List<Long> result=new ArrayList<>();for(long d=1;d<=n/d;d++)if(n%d==0){result.add(d);if(d!=n/d)result.add(n/d);}result.sort(Long::compare);return List.copyOf(result);}
    public static long totient(long n){if(n<1)throw new IllegalArgumentException("positive n");long answer=n;for(long p:factors(n).keySet())answer=(answer/p)*(p-1);return answer;}
    private static void modulus(BigInteger m){if(m.signum()<=0)throw new IllegalArgumentException("positive modulus");}
    public static BigInteger normalize(BigInteger a,BigInteger m){modulus(m);return a.mod(m);}
    public static BigInteger power(BigInteger base,long exponent){if(exponent<0)throw new IllegalArgumentException("nonnegative exponent");if(exponent>1_000_000)throw new IllegalStateException("exact exponent domain limit");BigInteger result=BigInteger.ONE;for(long e=exponent;e>0;e>>>=1){if((e&1)!=0)result=result.multiply(base);if(e>1)base=base.multiply(base);}return result;}
    public static BigInteger modPower(BigInteger base,BigInteger exponent,BigInteger m){modulus(m);if(exponent.signum()<0)throw new IllegalArgumentException("nonnegative exponent");BigInteger result=BigInteger.ONE.mod(m);base=base.mod(m);for(BigInteger e=exponent;e.signum()!=0;e=e.shiftRight(1)){if(e.testBit(0))result=result.multiply(base).mod(m);base=base.multiply(base).mod(m);}return result;}
    public static Optional<BigInteger> inverse(BigInteger a,BigInteger m){if(m.compareTo(BigInteger.TWO)<0)throw new IllegalArgumentException("inverse modulus>=2");Bezout result=extended(a,m);return result.gcd().equals(BigInteger.ONE)?Optional.of(result.x().mod(m)):Optional.empty();}
    public static Optional<BigInteger> inverseFermat(BigInteger a,long prime){if(!prime64(prime))throw new IllegalArgumentException("prime modulus required");BigInteger m=BigInteger.valueOf(prime);if(a.mod(m).signum()==0)return Optional.empty();return Optional.of(modPower(a,BigInteger.valueOf(prime-2),m));}
    public record Congruence(BigInteger residue,BigInteger modulus){public Congruence {if(modulus.signum()<=0)throw new IllegalArgumentException("positive modulus");residue=residue.mod(modulus);}}
    public static Optional<Congruence> crt(List<Congruence> equations){BigInteger a=BigInteger.ZERO,m=BigInteger.ONE;for(Congruence equation:equations){BigInteger b=equation.residue(),n=equation.modulus(),g=gcd(m,n),difference=b.subtract(a);if(difference.mod(g).signum()!=0)return Optional.empty();BigInteger reduced=n.divide(g),k=reduced.equals(BigInteger.ONE)?BigInteger.ZERO:difference.divide(g).multiply(inverse(m.divide(g),reduced).orElseThrow()).mod(reduced);a=a.add(m.multiply(k));m=m.multiply(reduced);a=a.mod(m);}return Optional.of(new Congruence(a,m));}
    public static long trailingZerosFactorial(long n){if(n<0)throw new IllegalArgumentException("nonnegative n");long count=0;for(long value=n;value>0;){value/=5;count=Math.addExact(count,value);}return count;}
    public static void main(String[] args){System.out.println(gcd(48,18));System.out.println(extended(BigInteger.valueOf(30),BigInteger.valueOf(18)));System.out.println(segmented(10,20));System.out.println(factors(360));System.out.println(totient(36));System.out.println(inverse(BigInteger.valueOf(3),BigInteger.valueOf(7)));System.out.println(crt(List.of(new Congruence(BigInteger.valueOf(2),BigInteger.valueOf(6)),new Congruence(BigInteger.valueOf(5),BigInteger.valueOf(9)))));}
}
