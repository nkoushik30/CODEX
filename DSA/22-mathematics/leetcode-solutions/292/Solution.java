import java.math.BigInteger;
import java.util.Arrays;
import java.util.Optional;
/** Standalone practice adapter, generated without execution checks. */
public final class Solution {
public boolean canWinNim(int n){return LinearGames.winOneToThree(n);}
}

/** Matrix powers, fast doubling and impartial games; generated without execution checks. */
final class LinearGames {
    private LinearGames() { }
    private static BigInteger[][] identity(int n){BigInteger[][] a=new BigInteger[n][n];for(int i=0;i<n;i++){Arrays.fill(a[i],BigInteger.ZERO);a[i][i]=BigInteger.ONE;}return a;}
    private static BigInteger[][] copy(BigInteger[][] input,BigInteger modulus){int n=input.length;if(n>50)throw new IllegalStateException("matrix dimension limit50");BigInteger[][] a=new BigInteger[n][n];for(int i=0;i<n;i++){if(input[i].length!=n)throw new IllegalArgumentException("square matrix");for(int j=0;j<n;j++)a[i][j]=modulus==null?input[i][j]:input[i][j].mod(modulus);}return a;}
    private static BigInteger[][] multiply(BigInteger[][] a,BigInteger[][] b,BigInteger modulus){int n=a.length;BigInteger[][] c=new BigInteger[n][n];for(int i=0;i<n;i++){Arrays.fill(c[i],BigInteger.ZERO);for(int k=0;k<n;k++)for(int j=0;j<n;j++){c[i][j]=c[i][j].add(a[i][k].multiply(b[k][j]));if(modulus!=null)c[i][j]=c[i][j].mod(modulus);}}return c;}
    public static BigInteger[][] matrixPower(BigInteger[][] matrix,long exponent,BigInteger modulus){if(exponent<0)throw new IllegalArgumentException("nonnegative exponent");if(modulus!=null&&modulus.signum()<=0)throw new IllegalArgumentException("positive modulus");if(modulus==null&&exponent>1_000_000)throw new IllegalStateException("exact exponent domain limit");BigInteger[][] base=copy(matrix,modulus),result=identity(base.length);if(modulus!=null)for(int i=0;i<result.length;i++)result[i][i]=BigInteger.ONE.mod(modulus);for(long e=exponent;e>0;e>>>=1){if((e&1)!=0)result=multiply(result,base,modulus);if(e>1)base=multiply(base,base,modulus);}return result;}
    public static BigInteger fibonacci(long n){if(n<0)throw new IllegalArgumentException("nonnegative n");if(n>1_000_000)throw new IllegalStateException("exact Fibonacci output-domain limit");BigInteger a=BigInteger.ZERO,b=BigInteger.ONE;for(int bit=63-Long.numberOfLeadingZeros(n);bit>=0;bit--){BigInteger c=a.multiply(b.shiftLeft(1).subtract(a)),d=a.multiply(a).add(b.multiply(b));if(((n>>>bit)&1)==0){a=c;b=d;}else{a=d;b=c.add(d);}}return a;}
    public record NimMove(int heap,int remove) { }
    public static Optional<NimMove> nim(int[] heaps){int xor=0;for(int heap:heaps){if(heap<0)throw new IllegalArgumentException("nonnegative heaps");xor^=heap;}if(xor==0)return Optional.empty();for(int i=0;i<heaps.length;i++){int target=heaps[i]^xor;if(target<heaps[i])return Optional.of(new NimMove(i,heaps[i]-target));}throw new AssertionError("Nim xor proof invariant");}
    public static int[] subtractionGrundy(int maximum,int[] allowed){if(maximum<0)throw new IllegalArgumentException("nonnegative state bound");for(int move:allowed)if(move<=0)throw new IllegalArgumentException("positive moves");int[] moves=Arrays.stream(allowed).distinct().filter(m->m<=maximum).sorted().toArray();if((maximum+1L)*(moves.length+1L)>2_000_000)throw new IllegalStateException("Grundy work-domain limit");int[] grundy=new int[Math.addExact(maximum,1)],marked=new int[moves.length+1];for(int pile=1;pile<=maximum;pile++){for(int move:moves){if(move>pile)break;marked[grundy[pile-move]]=pile;}int mex=0;while(mex<marked.length&&marked[mex]==pile)mex++;grundy[pile]=mex;}return grundy;}
    public static boolean winOneToThree(int stones){if(stones<0)throw new IllegalArgumentException("nonnegative stones");return (stones&3)!=0;}
    public static void main(String[] args){BigInteger z=BigInteger.ZERO,o=BigInteger.ONE;System.out.println(Arrays.deepToString(matrixPower(new BigInteger[][]{{o,o},{o,z}},5,null)));System.out.println(fibonacci(10));System.out.println(nim(new int[]{3,4,5}));System.out.println(Arrays.toString(subtractionGrundy(5,new int[]{1,3})));}
}
