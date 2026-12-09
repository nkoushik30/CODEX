public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        Solution s=new Solution();
        if(s.myAtoi("  -42tail")!=-42 || s.myAtoi("2147483648")!=Integer.MAX_VALUE) throw new AssertionError();
        System.out.println("String adapter 8 interface checks passed");
    }
}
