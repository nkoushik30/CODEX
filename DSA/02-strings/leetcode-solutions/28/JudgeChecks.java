public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        Solution s=new Solution();
        if(s.strStr("sadbutsad","sad")!=0 || s.strStr("leetcode","leeto")!=-1 || s.strStr("a","")!=0) throw new AssertionError();
        System.out.println("String adapter 28 interface checks passed");
    }
}
