public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        Solution s=new Solution();
        if(!s.longestCommonPrefix(new String[]{"flower","flow","flight"}).equals("fl") || !s.longestCommonPrefix(new String[]{"a",""}).isEmpty()) throw new AssertionError();
        System.out.println("String adapter 14 interface checks passed");
    }
}
