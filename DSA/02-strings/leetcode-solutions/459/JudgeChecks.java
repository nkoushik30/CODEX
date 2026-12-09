public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        Solution s=new Solution();
        if(!s.repeatedSubstringPattern("abab") || s.repeatedSubstringPattern("ababa") || s.repeatedSubstringPattern("a")) throw new AssertionError();
        System.out.println("String adapter 459 interface checks passed");
    }
}
