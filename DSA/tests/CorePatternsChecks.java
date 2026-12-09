import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

/** Cross-check core optimized methods against direct, small-input oracles. */
public final class CorePatternsChecks {
    private static int checks;
    private CorePatternsChecks() { }
    private static void check(boolean ok){checks++;if(!ok)throw new AssertionError("core check "+checks);}
    private static long maxSubarray(int[] a){long best=Long.MIN_VALUE;for(int l=0;l<a.length;l++){long sum=0;for(int r=l;r<a.length;r++){sum+=a[r];best=Math.max(best,sum);}}return best;}
    private static long subarrayCount(int[] a,int target){long count=0;for(int l=0;l<a.length;l++){long sum=0;for(int r=l;r<a.length;r++){sum+=a[r];if(sum==target)count++;}}return count;}
    private static String longestPalindrome(String s){String best="";for(int l=0;l<s.length();l++)for(int r=l;r<s.length();r++){boolean ok=true;for(int i=l,j=r;i<j;i++,j--)if(s.charAt(i)!=s.charAt(j))ok=false;if(ok&&r-l+1>best.length())best=s.substring(l,r+1);}return best;}
    private static int atMostK(String s,int k){int best=0;for(int l=0;l<s.length();l++){Set<Character> seen=new HashSet<>();for(int r=l;r<s.length();r++){seen.add(s.charAt(r));if(seen.size()<=k)best=Math.max(best,r-l+1);}}return best;}
    private static List<Integer> matches(String s,String p){List<Integer> out=new ArrayList<>();for(int i=0;i<=s.length()-p.length();i++)if(s.startsWith(p,i))out.add(i);return out;}
    public static void main(String[] args){
        Random random=new Random(31415926L);
        for(int trial=0;trial<500;trial++){
            int n=random.nextInt(13);int[] a=new int[n];for(int i=0;i<n;i++)a[i]=random.nextInt(15)-7;
            int[] sorted=a.clone();Arrays.sort(sorted);
            check(Arrays.equals(SearchAlgorithms.mergeSort(a),sorted));
            for(int k=0;k<n;k++){
                check(ArrayAlgorithms.quickselect(a.clone(),k)==sorted[k]);
                check(ArrayAlgorithms.quickselectRandomized(a.clone(),k,trial*31L+k)==sorted[k]);
            }
            int[] reversed=a.clone(),reverseExpected=new int[n];for(int i=0;i<n;i++)reverseExpected[i]=a[n-1-i];
            ArrayAlgorithms.reverse(reversed);check(Arrays.equals(reversed,reverseExpected));ArrayAlgorithms.reverse(reversed);check(Arrays.equals(reversed,a));check(Arrays.equals(ArrayAlgorithms.reverseCopy(a),reverseExpected));
            int[] colors=Arrays.stream(a).map(v->Math.floorMod(v,3)).toArray(),sortedColors=colors.clone();Arrays.sort(sortedColors);ArrayAlgorithms.sortColors(colors);check(Arrays.equals(colors,sortedColors));int[] countingColors=Arrays.stream(a).map(v->Math.floorMod(v,3)).toArray();ArrayAlgorithms.sortColorsCounting(countingColors);check(Arrays.equals(countingColors,sortedColors));
            int shift=random.nextInt(41)-20;int[] rotated=a.clone(),expected=new int[n];
            if(n>0)for(int i=0;i<n;i++)expected[(i+Math.floorMod(shift,n))%n]=a[i];
            ArrayAlgorithms.rotateRight(rotated,shift);check(Arrays.equals(rotated,expected));
            int[] restored=rotated.clone();if(n>0){int normalized=Math.floorMod(shift,n);ArrayAlgorithms.rotateRight(restored,normalized==0?0:n-normalized);}check(Arrays.equals(restored,a));
            int[] repeated=a.clone(),buffered=a.clone();ArrayAlgorithms.rotateRightRepeated(repeated,shift);ArrayAlgorithms.rotateRightBuffered(buffered,shift);check(Arrays.equals(repeated,expected));check(Arrays.equals(buffered,expected));
            if(n>0){check(ArrayAlgorithms.maxSubarraySum(a)==maxSubarray(a));
                for(int k=1;k<=n;k++){long best=Long.MIN_VALUE;for(int l=0;l+k<=n;l++){long sum=0;for(int r=l;r<l+k;r++)sum+=a[r];best=Math.max(best,sum);}check(WindowPatterns.maxFixedWindowSum(a,k)==best);}}
            long[] products=ArrayAlgorithms.productExceptSelf(a);
            for(int skip=0;skip<n;skip++){long product=1;for(int i=0;i<n;i++)if(i!=skip)product*=a[i];check(products[skip]==product);}
            int target=random.nextInt(31)-15,lo=0,hi=0;
            while(lo<n&&sorted[lo]<target)lo++;while(hi<n&&sorted[hi]<=target)hi++;
            check(SearchAlgorithms.lowerBound(sorted,target)==lo);check(SearchAlgorithms.upperBound(sorted,target)==hi);
            boolean pair=false;for(int i=0;i<n;i++)for(int j=i+1;j<n;j++)if(a[i]+a[j]==target)pair=true;
            check(TwoPointerPatterns.hasPairSumSorted(sorted,target)==pair);
            int[] found=HashPatterns.twoSum(a,target);check((found.length==2)==pair);
            if(found.length==2)check(found[0]!=found[1]&&(long)a[found[0]]+a[found[1]]==target);
            check(PrefixPatterns.countSubarrays(a,target)==subarrayCount(a,target));
            long[] prefix=PrefixPatterns.prefix(a);
            for(int l=0;l<=n;l++)for(int r=l;r<=n;r++){long sum=0;for(int i=l;i<r;i++)sum+=a[i];check(PrefixPatterns.rangeSum(prefix,l,r)==sum);}
            StringBuilder builder=new StringBuilder();for(int i=0;i<n;i++)builder.append((char)('a'+random.nextInt(4)));String s=builder.toString();
            String pattern=trial%2==0?s.substring(0,random.nextInt(n+1)):"xx";
            check(StringAlgorithms.kmpSearch(s,pattern).equals(matches(s,pattern)));
            check(StringAlgorithms.longestPalindrome(s).equals(longestPalindrome(s)));
            for(int k=0;k<=4;k++)check(WindowPatterns.longestAtMostKDistinct(s,k)==atMostK(s,k));
        }
        check(ArrayAlgorithms.maxSubarraySum(new int[]{Integer.MAX_VALUE,Integer.MAX_VALUE})==4294967294L);
        check(TwoPointerPatterns.hasPairSumSorted(new int[]{Integer.MAX_VALUE,Integer.MAX_VALUE},4294967294L));
        check(HashPatterns.twoSum(new int[]{Integer.MAX_VALUE,Integer.MAX_VALUE},-2).length==0);
        long pairProduct=(long)Integer.MAX_VALUE*Integer.MAX_VALUE;
        check(Arrays.equals(ArrayAlgorithms.productExceptSelf(new int[]{Integer.MAX_VALUE,Integer.MAX_VALUE,Integer.MAX_VALUE}),new long[]{pairProduct,pairProduct,pairProduct}));
        check(Arrays.equals(ArrayAlgorithms.productExceptSelf(new int[]{Integer.MAX_VALUE,Integer.MAX_VALUE,Integer.MAX_VALUE,0,0}),new long[5]));
        check(Arrays.equals(ArrayAlgorithms.productExceptSelf(new int[]{0}),new long[]{1}));
        check(Arrays.equals(ArrayAlgorithms.productExceptSelf(new int[]{Integer.MIN_VALUE,Integer.MIN_VALUE,2,-1,0}),new long[]{0,0,0,0,Long.MIN_VALUE}));
        check(Arrays.equals(ArrayAlgorithms.productExceptSelf(new int[]{Integer.MIN_VALUE,Integer.MIN_VALUE,2,-1,-1}),new long[]{-4294967296L,-4294967296L,4611686018427387904L,Long.MIN_VALUE,Long.MIN_VALUE}));
        int[] invalidColors={2,0,3,1},beforeColors=invalidColors.clone();boolean rejected=false;
        try{ArrayAlgorithms.sortColors(invalidColors);}catch(IllegalArgumentException expected){rejected=true;}check(rejected);check(Arrays.equals(invalidColors,beforeColors));
        rejected=false;try{ArrayAlgorithms.quickselectRandomized(new int[]{},0,42);}catch(IllegalArgumentException expected){rejected=true;}check(rejected);
        rejected=false;try{ArrayAlgorithms.quickselect(new int[]{4,2},-1);}catch(IllegalArgumentException expected){rejected=true;}check(rejected);
        int[] extremeRotation={1,2,3,4,5};ArrayAlgorithms.rotateRight(extremeRotation,Integer.MIN_VALUE);check(Arrays.equals(extremeRotation,new int[]{4,5,1,2,3}));
        extremeRotation=new int[]{1,2,3,4,5};ArrayAlgorithms.rotateRightBuffered(extremeRotation,Integer.MAX_VALUE);check(Arrays.equals(extremeRotation,new int[]{4,5,1,2,3}));
        System.out.println("Core differential assertions: "+checks+"; seeded cases: 500");
    }
}
