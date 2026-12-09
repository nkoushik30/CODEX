import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public final class JavaSortLab {
    private JavaSortLab() { }
    public record Entry(int key, int originalOrder) { }
    public static void main(String[] args) {
        Comparator<Entry> byKey = Comparator.comparingInt(Entry::key);
        Entry[] values = {new Entry(2, 0), new Entry(1, 1), new Entry(2, 2), new Entry(1, 3)};
        Arrays.sort(values, byKey); System.out.println(Arrays.toString(values));
        List<Entry> list = new ArrayList<>(List.of(new Entry(Integer.MAX_VALUE, 0), new Entry(Integer.MIN_VALUE, 1)));
        Collections.sort(list, byKey); System.out.println(list);
        list.sort(byKey.reversed().thenComparingInt(Entry::originalOrder)); System.out.println(list);
        Entry[] nullable = {new Entry(1, 0), null}; Arrays.sort(nullable, Comparator.nullsFirst(byKey)); System.out.println(Arrays.toString(nullable));
        List<Integer> fixedSize = Arrays.asList(3, 1, 2); Collections.sort(fixedSize); System.out.println(fixedSize);
    }
}
