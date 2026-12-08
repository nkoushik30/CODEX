package handbook.fundamentals;

import java.util.Objects;

public final class TypeProbe {
    private TypeProbe() {}

    public static void main(String[] args) {
        int maximum = Integer.MAX_VALUE;
        byte narrowed = (byte) 130;
        Integer optional = null;
        String name = new String("book");
        System.out.println("int sum wraps=" + (maximum + 1));
        System.out.println("widen before sum=" + ((long) maximum + 1));
        System.out.println("narrowed byte=" + narrowed);
        System.out.println("fallback=" + (optional == null ? 0 : optional));
        System.out.println("same identity=" + (name == "book"));
        System.out.println("same value=" + Objects.equals(name, "book"));
        System.out.println("short circuit=" + (optional != null && optional > 0));
        System.out.println("unsigned shift=" + (-1 >>> 30));
    }
}
