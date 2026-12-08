package lab;

import java.util.ArrayList;
import java.util.List;

public final class GenericsLabChecks {
    private GenericsLabChecks() {}
    public static void main(String[] args) {
        assert new GenericsLab.Box<>("typed").value().equals("typed");
        assert GenericsLab.first(List.of(3, 4)) == 3;
        assert GenericsLab.sum(List.of(1, 2.5)) == 3.5;
        List<Integer> source = List.of(2, 5);
        List<Number> target = new ArrayList<>();
        GenericsLab.copy(source, target);
        assert target.equals(List.of(2, 5));
        assert GenericsLab.mutableCopy(source).equals(source);
        boolean emptyRejected = false;
        try { GenericsLab.first(List.of()); } catch (IllegalArgumentException expected) { emptyRejected = true; }
        assert emptyRejected;
        System.out.println("generics checks passed: 6");
    }
}
