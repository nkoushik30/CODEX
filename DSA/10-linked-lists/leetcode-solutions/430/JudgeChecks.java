public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {Solution s=new Solution();Node a=new Node(1),b=new Node(2),c=new Node(3);a.next=b;b.prev=a;a.child=c;Node h=s.flatten(a);if(h!=a||a.next!=c||c.prev!=a||c.next!=b||b.prev!=c||b.next!=null||a.child!=null)throw new AssertionError();System.out.println("List adapter 430 interface checks passed");}
}
