public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {Solution s=new Solution();Node a=new Node(7),b=new Node(7);a.next=b;a.random=b;b.random=a;Node c=s.copyRandomList(a);if(c==a||c.next==b||c.random!=c.next||c.next.random!=c||a.next!=b)throw new AssertionError();System.out.println("List adapter 138 interface checks passed");}
}
