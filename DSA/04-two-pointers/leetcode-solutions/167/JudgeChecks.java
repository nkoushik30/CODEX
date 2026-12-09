public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        if(!java.util.Arrays.equals(new Solution().twoSum(new int[]{2,7,11,15},9),new int[]{1,2}))throw new AssertionError();
        if(!java.util.Arrays.equals(new Solution().twoSum(new int[]{3,3},6),new int[]{1,2}))throw new AssertionError();
        System.out.println("Pointer adapter 167 interface checks passed");
    }
}
