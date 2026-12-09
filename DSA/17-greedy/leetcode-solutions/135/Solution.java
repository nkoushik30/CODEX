import java.util.*;
public final class Solution {
public int candy(int[] ratings){return Math.toIntExact(candyTotal(ratings));}

    public static long[] candyAssignment(int[] ratings){long[] answer=new long[ratings.length];Arrays.fill(answer,1);for(int i=1;i<ratings.length;i++)if(ratings[i]>ratings[i-1])answer[i]=answer[i-1]+1;for(int i=ratings.length-2;i>=0;i--)if(ratings[i]>ratings[i+1])answer[i]=Math.max(answer[i],answer[i+1]+1);return answer;}
    public static long candyTotal(int[] ratings){long total=0;for(long count:candyAssignment(ratings))total=Math.addExact(total,count);return total;}
}
