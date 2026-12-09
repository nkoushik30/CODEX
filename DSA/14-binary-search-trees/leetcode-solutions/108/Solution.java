import java.util.*;
public final class Solution {
public TreeNode sortedArrayToBST(int[] nums){return fromSorted(nums);}
    public static TreeNode fromSorted(int[] values){for(int i=1;i<values.length;i++)if(values[i-1]>=values[i])throw new IllegalArgumentException("not strictly increasing");return balanced(values,0,values.length);}
    private static TreeNode balanced(int[] values,int start,int end){if(start==end)return null;int middle=start+(end-start)/2;TreeNode node=new TreeNode(values[middle]);node.left=balanced(values,start,middle);node.right=balanced(values,middle+1,end);return node;}
}
