package example;

public final class BuildGreeting {
    private BuildGreeting() {}
    public static void main(String[] args) {
        String target = args.length == 0 ? "Gradle" : args[0].strip();
        if (target.isEmpty()) throw new IllegalArgumentException("target required");
        System.out.println("Built for " + target);
    }
}
