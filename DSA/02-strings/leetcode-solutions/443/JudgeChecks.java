public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        Solution s=new Solution();
        char[] a="aaabbc".toCharArray(); int n=s.compress(a); if(n!=5 || !new String(a,0,n).equals("a3b2c")) throw new AssertionError();
        System.out.println("String adapter 443 interface checks passed");
    }
}
