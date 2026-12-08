package lab;

import java.util.ArrayList;
import java.util.List;

public final class GenericsLab {
    private GenericsLab() {}
    public record Box<T>(T value) {}

    public static <T> T first(List<T> values) {
        if (values.isEmpty()) throw new IllegalArgumentException("values must not be empty");
        return values.getFirst();
    }

    public static <T extends Number> double sum(List<T> values) {
        double total = 0;
        for (T value : values) total += value.doubleValue();
        return total;
    }

    public static <T> void copy(List<? extends T> source, List<? super T> target) {
        target.addAll(source);
    }

    public static <T> List<T> mutableCopy(List<? extends T> source) {
        return new ArrayList<>(source);
    }
}
