public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        RandomizedSet s=new RandomizedSet();if(!s.insert(7)||!s.insert(9)||s.insert(7)||!s.remove(7)||s.getRandom()!=9)throw new AssertionError();
        s.remove(9);try{s.getRandom();throw new AssertionError();}catch(java.util.NoSuchElementException expected){}
        System.out.println("Hash adapter 380 interface checks passed");
    }
}
