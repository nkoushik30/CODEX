public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        Solution s=new Solution();
        if(!s.isAnagram("anagram","nagaram") || s.isAnagram("aab","abb")) throw new AssertionError();
        System.out.println("String adapter 242 interface checks passed");
    }
}
