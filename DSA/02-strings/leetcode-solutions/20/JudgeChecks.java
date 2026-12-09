public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        Solution s=new Solution();
        if(!s.isValid("([])") || s.isValid("([)]")) throw new AssertionError();
        System.out.println("String adapter 20 interface checks passed");
    }
}
