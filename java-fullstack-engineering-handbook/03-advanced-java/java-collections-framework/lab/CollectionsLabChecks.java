package lab;
import java.util.List;
import java.util.Map;
public final class CollectionsLabChecks {
    private CollectionsLabChecks() {}
    public static void main(String[] args) {
        if (!CollectionsLab.stableDistinct(List.of("A", "B", "A")).equals(List.of("A", "B"))) throw new AssertionError();
        if (!CollectionsLab.counts(List.of("A", "B", "A")).equals(Map.of("A", 2, "B", 1))) throw new AssertionError();
        if (!CollectionsLab.byPriority(List.of(new CollectionsLab.Job("z", 2), new CollectionsLab.Job("a", 1)))
                .equals(List.of(new CollectionsLab.Job("a", 1), new CollectionsLab.Job("z", 2)))) throw new AssertionError();
        System.out.println("3 collection checks passed.");
    }
}
