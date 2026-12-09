public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        Solution s=new Solution();
        if(!s.reverseWords("  the sky is blue ").equals("blue is sky the") || !s.reverseWords(" ").isEmpty()) throw new AssertionError();
        System.out.println("String adapter 151 interface checks passed");
    }
}
