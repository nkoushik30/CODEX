public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        Solution s=new Solution();
        if(s.lengthOfLongestSubstring("abba")!=2 || s.lengthOfLongestSubstring("")!=0) throw new AssertionError();
        System.out.println("String adapter 3 interface checks passed");
    }
}
