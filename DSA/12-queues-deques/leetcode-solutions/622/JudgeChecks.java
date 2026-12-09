public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {MyCircularQueue q=new MyCircularQueue(2);if(!q.enQueue(1)||!q.enQueue(2)||q.enQueue(3)||!q.isFull()||!q.deQueue()||!q.enQueue(3)||q.Front()!=2||q.Rear()!=3)throw new AssertionError();q.deQueue();q.deQueue();if(!q.isEmpty()||q.deQueue()||q.Front()!=-1)throw new AssertionError();System.out.println("Queue adapter 622 interface checks passed");}
}
