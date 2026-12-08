import java.util.List;
public final class EndpointChooserCheck {
    public static void main(String[] args) {
        check(EndpointChooser.choose(List.of("a", "b"), 0).equals("a"), "first endpoint");
        check(EndpointChooser.choose(List.of("a", "b"), 3).equals("b"), "wraparound");
        try { EndpointChooser.choose(List.of(), 0); throw new AssertionError("empty accepted"); }
        catch (IllegalArgumentException expected) { }
    }
    private static void check(boolean ok, String message) { if (!ok) throw new AssertionError(message); }
}
