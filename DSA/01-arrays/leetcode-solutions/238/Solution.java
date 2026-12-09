import java.util.*;

class Solution {
    public int[] productExceptSelf(int[] nums) { long[] values=computeProductExceptSelf(nums);int[] result=new int[values.length];for(int i=0;i<values.length;i++)result[i]=Math.toIntExact(values[i]);return result; }

    public static long[] computeProductExceptSelf(int[] values) {
        long[] result = new long[values.length];
        int zeros = 0, zeroIndex = -1;
        for (int i = 0; i < values.length; i++) if (values[i] == 0) { zeros++; zeroIndex = i; }
        if (zeros >= 2) return result;
        if (zeros == 1) {
            long magnitude = -1L;
            boolean negative = false;
            for (int value : values) if (value != 0) {
                magnitude = Math.multiplyExact(magnitude, Math.abs((long) value));
                negative ^= value < 0;
            }
            result[zeroIndex] = negative ? magnitude : Math.negateExact(magnitude);
            return result;
        }
        boolean totalNegative = false;
        long prefixMagnitude = -1L;
        for (int i = 0; i < values.length; i++) {
            result[i] = prefixMagnitude;
            totalNegative ^= values[i] < 0;
            // Negative magnitudes can represent absolute value 2^63, unlike positive long.
            if (i + 1 < values.length)
                prefixMagnitude = Math.multiplyExact(prefixMagnitude, Math.abs((long) values[i]));
        }
        long suffixMagnitude = -1L;
        for (int i = values.length - 1; i >= 0; i--) {
            long magnitude;
            if (suffixMagnitude == Long.MIN_VALUE) {
                if (result[i] != -1L) throw new ArithmeticException("output magnitude exceeds long");
                magnitude = Long.MIN_VALUE;
            } else {
                magnitude = Math.multiplyExact(result[i], -suffixMagnitude);
            }
            boolean negative = totalNegative ^ (values[i] < 0);
            result[i] = negative ? magnitude : Math.negateExact(magnitude);
            if (i > 0) suffixMagnitude = Math.multiplyExact(suffixMagnitude, Math.abs((long) values[i]));
        }
        return result;
    }
}
