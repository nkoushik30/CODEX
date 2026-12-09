public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        Solution s=new Solution();
        if(s.countSubstrings("aaa")!=6 || s.countSubstrings("abc")!=3) throw new AssertionError();
        System.out.println("String adapter 647 interface checks passed");
    }
}
