public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {MyCircularDeque q=new MyCircularDeque(2);if(!q.insertFront(1)||!q.insertLast(2)||q.insertFront(3)||q.getFront()!=1||q.getRear()!=2||!q.deleteLast()||!q.insertFront(3)||q.getFront()!=3||!q.isFull())throw new AssertionError();q.deleteFront();q.deleteFront();if(!q.isEmpty()||q.deleteLast())throw new AssertionError();System.out.println("Queue adapter 641 interface checks passed");}
}
