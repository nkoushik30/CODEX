import java.util.*;
class Solution {
    public int[] xorQueries(int[] arr,int[][] queries) { int[] prefix=h_prefixXor(arr),result=new int[queries.length];for(int i=0;i<result.length;i++){int l=queries[i][0],r=queries[i][1];if(r<l)throw new IllegalArgumentException();result[i]=h_rangeXor(prefix,l,Math.addExact(r,1));}return result; }
    public static int[] h_prefixXor(int[] values) {
        int[] result = new int[Math.addExact(values.length, 1)];
        for (int i = 0; i < values.length; i++) result[i + 1] = result[i] ^ values[i];
        return result;
    }
    public static int h_rangeXor(int[] prefix, int left, int right) {
        java.util.Objects.checkFromToIndex(left, right, prefix.length - 1); return prefix[right] ^ prefix[left];
    }
}
