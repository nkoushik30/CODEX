public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        Solution s=new Solution();
        if(!s.isSubsequence("ace","abcde") || s.isSubsequence("aec","abcde") || !s.isSubsequence("","")) throw new AssertionError();
        System.out.println("String adapter 392 interface checks passed");
    }
}
