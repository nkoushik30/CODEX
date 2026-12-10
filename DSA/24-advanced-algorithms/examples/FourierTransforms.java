import java.util.Arrays;

/** Iterative radix-two FFT and fixed-prime NTT. Generated without execution checks.
 * FFT convolution is approximate double arithmetic, never promised exact integers.
 * NTT convolution is exact modulo 998244353, not arbitrary-integer convolution.
 */
public final class FourierTransforms {
    private FourierTransforms() { }
    public static final int MOD=998244353;
    private static final int ROOT=3,CAP=1<<20;
    private static int size(int a,int b){int needed=Math.addExact(a,b)-1;if(needed>CAP)throw new IllegalArgumentException("transform work cap");int n=1;while(n<needed)n<<=1;return n;}
    private static void fft(double[] real,double[] imag,boolean inverse) {
        int n=real.length;
        for(int i=1,j=0;i<n;i++){int bit=n>>>1;for(;(j&bit)!=0;bit>>>=1)j^=bit;j^=bit;if(i<j){double t=real[i];real[i]=real[j];real[j]=t;t=imag[i];imag[i]=imag[j];imag[j]=t;}}
        for(int len=2;len<=n;len<<=1){double angle=(inverse?2:-2)*Math.PI/len,wr=Math.cos(angle),wi=Math.sin(angle);int half=len>>>1;
            for(int start=0;start<n;start+=len){double xr=1,xi=0;for(int j=0;j<half;j++){int u=start+j,v=u+half;double vr=real[v]*xr-imag[v]*xi,vi=real[v]*xi+imag[v]*xr;real[v]=real[u]-vr;imag[v]=imag[u]-vi;real[u]+=vr;imag[u]+=vi;double next=xr*wr-xi*wi;xi=xr*wi+xi*wr;xr=next;}}
        }
        if(inverse)for(int i=0;i<n;i++){real[i]/=n;imag[i]/=n;}
    }
    public static double[] convolution(double[] a,double[] b) {
        for(double x:a)if(!Double.isFinite(x))throw new IllegalArgumentException("finite coefficients");for(double x:b)if(!Double.isFinite(x))throw new IllegalArgumentException("finite coefficients");
        if(a.length==0||b.length==0)return new double[0];int n=size(a.length,b.length);double[] ar=Arrays.copyOf(a,n),ai=new double[n],br=Arrays.copyOf(b,n),bi=new double[n];fft(ar,ai,false);fft(br,bi,false);
        for(int i=0;i<n;i++){double real=ar[i]*br[i]-ai[i]*bi[i],imag=ar[i]*bi[i]+ai[i]*br[i];ar[i]=real;ai[i]=imag;}fft(ar,ai,true);
        // Finite inputs can still overflow intermediate arithmetic; reject visible nonfinite results.
        for(double x:ar)if(!Double.isFinite(x))throw new ArithmeticException("nonfinite FFT result");return Arrays.copyOf(ar,a.length+b.length-1);
    }
    private static long power(long a,long e){long result=1;while(e>0){if((e&1)!=0)result=result*a%MOD;a=a*a%MOD;e>>>=1;}return result;}
    private static void ntt(long[] a,boolean inverse) {
        int n=a.length;
        for(int i=1,j=0;i<n;i++){int bit=n>>>1;for(;(j&bit)!=0;bit>>>=1)j^=bit;j^=bit;if(i<j){long t=a[i];a[i]=a[j];a[j]=t;}}
        for(int len=2;len<=n;len<<=1){long root=power(ROOT,(MOD-1)/len);if(inverse)root=power(root,MOD-2);int half=len>>>1;
            for(int start=0;start<n;start+=len){long w=1;for(int j=0;j<half;j++){int u=start+j,v=u+half;long x=a[u],y=a[v]*w%MOD;a[u]=(x+y)%MOD;a[v]=(x-y+MOD)%MOD;w=w*root%MOD;}}
        }
        if(inverse){long inv=power(n,MOD-2);for(int i=0;i<n;i++)a[i]=a[i]*inv%MOD;}
    }
    public static int[] modularConvolution(int[] a,int[] b) {
        if(a.length==0||b.length==0)return new int[0];int n=size(a.length,b.length);long[] x=new long[n],y=new long[n];for(int i=0;i<a.length;i++)x[i]=Math.floorMod(a[i],MOD);for(int i=0;i<b.length;i++)y[i]=Math.floorMod(b[i],MOD);ntt(x,false);ntt(y,false);for(int i=0;i<n;i++)x[i]=x[i]*y[i]%MOD;ntt(x,true);int[] result=new int[a.length+b.length-1];for(int i=0;i<result.length;i++)result[i]=(int)x[i];return result;
    }
    public static void main(String[] args){System.out.println(Arrays.toString(convolution(new double[]{1,2},new double[]{3,4})));System.out.println(Arrays.toString(modularConvolution(new int[]{1,2},new int[]{3,4})));System.out.println(Arrays.toString(modularConvolution(new int[]{-1,1},new int[]{1,1})));}
}
