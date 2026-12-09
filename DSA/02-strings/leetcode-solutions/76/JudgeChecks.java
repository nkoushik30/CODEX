public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        Solution s=new Solution();
        if(!s.minWindow("ADOBECODEBANC","ABC").equals("BANC") || !s.minWindow("a","aa").isEmpty()) throw new AssertionError();
        System.out.println("String adapter 76 interface checks passed");
    }
}
