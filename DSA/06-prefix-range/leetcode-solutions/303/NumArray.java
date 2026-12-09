public final class NumArray {
    private final long[] prefix;
    public NumArray(int[] nums) {prefix=new long[Math.addExact(nums.length,1)];for(int i=0;i<nums.length;i++)prefix[i+1]=prefix[i]+nums[i];}
    public int sumRange(int left,int right) {if(left<0||right<left||right>=prefix.length-1)throw new IndexOutOfBoundsException();return Math.toIntExact(prefix[right+1]-prefix[left]);}
}
