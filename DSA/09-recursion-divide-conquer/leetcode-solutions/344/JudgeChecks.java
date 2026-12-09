public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {Solution s=new Solution();char[] a={'a','b','c'};s.reverseString(a);if(!java.util.Arrays.equals(a,new char[]{'c','b','a'}))throw new AssertionError();char[] deep=new char[20001];java.util.Arrays.fill(deep,'a');deep[20000]='b';s.reverseString(deep);if(deep[0]!='b'||deep[20000]!='a')throw new AssertionError();System.out.println("Recursion adapter 344 interface checks passed");}
}
