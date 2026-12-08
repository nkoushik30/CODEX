package handbook.objects;

public final class InitializationTrace {
    private InitializationTrace() {}

    public static void main(String[] args) {
        System.out.println("first construction");
        new Child();
        System.out.println("second construction");
        new Child("second");
    }

    private static int mark(String event) {
        System.out.println(event);
        return 0;
    }

    private static class Base {
        private static final int STATIC_FIELD = mark("base.static.field");
        static { mark("base.static.block"); }
        private final int instanceField = mark("base.instance.field");
        { mark("base.instance.block"); }

        Base() { mark("base.constructor"); }
    }

    private static final class Child extends Base {
        private static final int STATIC_FIELD = mark("child.static.field");
        static { mark("child.static.block"); }
        private final int instanceField = mark("child.instance.field");
        { mark("child.instance.block"); }

        Child() {
            this("first");
            mark("child.delegating.body");
        }

        Child(String label) {
            super();
            mark("child.constructor." + label);
        }
    }
}
