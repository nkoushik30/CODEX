public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        Solution s=new Solution();
        if(!s.rotateString("abcde","cdeab") || s.rotateString("abc","acb") || s.rotateString("ab","a")) throw new AssertionError();
        System.out.println("String adapter 796 interface checks passed");
    }
}
