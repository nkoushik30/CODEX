import java.math.BigInteger;
import java.util.Arrays;
import java.util.Random;

public final class ProductExceptSelfChecks {
    private static int checks;
    private ProductExceptSelfChecks() { }
    private static void check(boolean ok){checks++;if(!ok)throw new AssertionError("product boundary check "+checks);}
    private static void compare(int[] values){
        BigInteger[] expected=new BigInteger[values.length];boolean fits=true;
        for(int skip=0;skip<values.length;skip++){
            BigInteger product=BigInteger.ONE;
            for(int i=0;i<values.length;i++)if(i!=skip)product=product.multiply(BigInteger.valueOf(values[i]));
            expected[skip]=product;
            if(product.compareTo(BigInteger.valueOf(Long.MIN_VALUE))<0||product.compareTo(BigInteger.valueOf(Long.MAX_VALUE))>0)fits=false;
        }
        long[] actual;
        try{actual=ArrayAlgorithms.productExceptSelf(values);}catch(ArithmeticException overflow){check(!fits);return;}
        check(fits);long[] wanted=new long[values.length];for(int i=0;i<wanted.length;i++)wanted[i]=expected[i].longValueExact();check(Arrays.equals(actual,wanted));
    }
    public static void main(String[] args){
        Random random=new Random(908172L);int[] choices={0,1,-1,2,-2,Integer.MIN_VALUE,Integer.MAX_VALUE};
        for(int trial=0;trial<2000;trial++){
            int[] values=new int[random.nextInt(10)];for(int i=0;i<values.length;i++)values[i]=choices[random.nextInt(choices.length)];compare(values);
        }
        compare(new int[]{Integer.MIN_VALUE,Integer.MIN_VALUE,2,-1,-1});
        compare(new int[]{Integer.MIN_VALUE,Integer.MIN_VALUE,2,-1,0});
        compare(new int[]{Integer.MIN_VALUE,Integer.MIN_VALUE,2,1,0});
        compare(new int[]{Integer.MAX_VALUE,Integer.MAX_VALUE,Integer.MAX_VALUE});
        System.out.println("Product exact-or-overflow assertions: "+checks+"; BigInteger oracle cases: 2004");
    }
}
