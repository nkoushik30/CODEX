public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {
        LRUCache c=new LRUCache(2);c.put(1,10);c.put(2,20);if(c.get(1)!=10)throw new AssertionError();
        c.put(3,30);if(c.get(2)!=-1 || c.get(3)!=30)throw new AssertionError();
        LRUCache zero=new LRUCache(0);zero.put(1,1);if(zero.get(1)!=-1)throw new AssertionError();
        System.out.println("Hash adapter 146 interface checks passed");
    }
}
