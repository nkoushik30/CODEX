public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {MyLinkedList list=new MyLinkedList();list.addAtHead(1);list.addAtTail(3);list.addAtIndex(1,2);if(list.get(1)!=2)throw new AssertionError();list.deleteAtIndex(1);if(list.get(1)!=3||list.get(99)!=-1)throw new AssertionError();list.addAtIndex(99,7);list.deleteAtIndex(-1);if(list.get(2)!=-1)throw new AssertionError();System.out.println("List adapter 707 interface checks passed");}
}
