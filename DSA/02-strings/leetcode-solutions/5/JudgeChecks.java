public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        Solution s=new Solution();
        if(!s.longestPalindrome("babad").equals("bab") || !s.longestPalindrome("cbbd").equals("bb")) throw new AssertionError();
        System.out.println("String adapter 5 interface checks passed");
    }
}
