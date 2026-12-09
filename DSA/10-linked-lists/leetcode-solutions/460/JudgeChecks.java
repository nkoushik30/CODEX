public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {LFUCache c=new LFUCache(2);c.put(1,1);c.put(2,2);if(c.get(1)!=1)throw new AssertionError();c.put(3,3);if(c.get(2)!=-1||c.get(3)!=3)throw new AssertionError();c.put(4,4);if(c.get(1)!=-1||c.get(4)!=4)throw new AssertionError();System.out.println("List adapter 460 interface checks passed");}
}
