package example;

public final class Greeting {
    private Greeting() {}
    public static String message(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("name required");
        return "Hello, " + name.strip();
    }
    public static void main(String[] args) {
        String name = args.length == 0 ? "Maven" : args[0];
        System.out.println(message(name));
    }
}
