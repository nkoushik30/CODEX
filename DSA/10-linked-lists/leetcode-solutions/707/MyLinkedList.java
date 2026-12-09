import java.util.*;
public final class MyLinkedList {
    private final Singly data=new Singly();
    public MyLinkedList() { }
    public int get(int index) {return data.get(index).orElse(-1);}
    public void addAtHead(int val) {data.insert(0,val);}
    public void addAtTail(int val) {data.append(val);}
    public void addAtIndex(int index,int val) {if(index<=data.size())data.insert(Math.max(index,0),val);}
    public void deleteAtIndex(int index) {if(index>=0&&index<data.size())data.remove(index);}
    private static final class SinglyNode {
        private final int value; private SinglyNode next;
        private SinglyNode(int value) { this.value = value; }
    }
    public static final class Singly {
        private final SinglyNode dummy = new SinglyNode(0); private SinglyNode tail = dummy; private int size;
        public int size() { return size; }
        public OptionalInt get(int index) {
            if (index < 0 || index >= size) return OptionalInt.empty(); SinglyNode node = dummy.next;
            for (int i = 0; i < index; i++) node = node.next; return OptionalInt.of(node.value);
        }
        public void append(int value) { insert(size, value); }
        public void insert(int index, int value) {
            if (index < 0 || index > size) throw new IndexOutOfBoundsException(); int nextSize = Math.addExact(size, 1);
            SinglyNode previous = index == size ? tail : dummy;
            if (index != size) for (int i = 0; i < index; i++) previous = previous.next;
            SinglyNode node = new SinglyNode(value); node.next = previous.next; previous.next = node; if (previous == tail) tail = node; size = nextSize;
        }
        public int remove(int index) {
            java.util.Objects.checkIndex(index, size); SinglyNode previous = dummy;
            for (int i = 0; i < index; i++) previous = previous.next;
            SinglyNode removed = previous.next; previous.next = removed.next; if (removed == tail) tail = previous; removed.next = null; size--; return removed.value;
        }
        public List<Integer> values() {
            List<Integer> result = new ArrayList<>(); SinglyNode node = dummy.next, last = dummy;
            for (int i = 0; i < size; i++) { if (node == null) throw new IllegalStateException("short chain"); result.add(node.value); last = node; node = node.next; }
            if (node != null || last != tail || tail.next != null) throw new IllegalStateException("invalid size/tail"); return List.copyOf(result);
        }
    }
}
