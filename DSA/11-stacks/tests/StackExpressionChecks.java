import java.math.BigInteger;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

public final class StackExpressionChecks {
    private static int checks;
    private StackExpressionChecks() { }
    private record Expression(String infix, List<String> postfix, List<String> prefix, BigInteger value) { }
    private static void check(boolean condition) { checks++; if (!condition) throw new AssertionError("check " + checks); }
    private static void rejects(Runnable action) {
        boolean failed = false; try { action.run(); } catch (IllegalArgumentException | ArithmeticException e) { failed = true; } check(failed);
    }
    private static Expression generated(Random random, int depth) {
        if (depth == 0 || random.nextInt(3) == 0) { int value = random.nextInt(10); String s = Integer.toString(value); return new Expression(s, List.of(s), List.of(s), BigInteger.valueOf(value)); }
        Expression left = generated(random, depth - 1), right = generated(random, depth - 1); String op = List.of("+","-","*","/").get(random.nextInt(4));
        if (op.equals("/") && right.value().signum() == 0) op = "+";
        BigInteger value = switch (op) { case "+" -> left.value().add(right.value()); case "-" -> left.value().subtract(right.value()); case "*" -> left.value().multiply(right.value()); default -> left.value().divide(right.value()); };
        List<String> post = new ArrayList<>(left.postfix()); post.addAll(right.postfix()); post.add(op);
        List<String> pre = new ArrayList<>(); pre.add(op); pre.addAll(left.prefix()); pre.addAll(right.prefix());
        return new Expression("(" + left.infix() + " " + op + " " + right.infix() + ")", List.copyOf(post), List.copyOf(pre), value);
    }
    private record Encoding(String source, String decoded) { }
    private static Encoding encoding(Random random, int depth) {
        StringBuilder source = new StringBuilder(), decoded = new StringBuilder();
        int pieces = random.nextInt(4);
        for (int i = 0; i < pieces; i++) {
            if (depth == 0 || random.nextBoolean()) { char letter = (char) ('a' + random.nextInt(3)); source.append(letter); decoded.append(letter); }
            else { Encoding child = encoding(random, depth - 1); int repeat = 1 + random.nextInt(3); source.append(repeat).append('[').append(child.source()).append(']'); decoded.append(child.decoded().repeat(repeat)); }
        }
        return new Encoding(source.toString(), decoded.toString());
    }
    public static void main(String[] args) {
        Random random = new Random(1102);
        for (int trial = 0; trial < 3000; trial++) {
            Expression e = generated(random, 4); long expected = e.value().longValueExact();
            check(StackExpressions.toPostfix(e.infix()).equals(e.postfix())); check(StackExpressions.toPrefix(e.infix()).equals(e.prefix()));
            check(StackExpressions.evaluateInfix(e.infix()) == expected); check(StackExpressions.evaluatePrefix(e.prefix()) == expected); check(StackExpressions.evaluatePostfix(e.postfix()) == expected);
            check(StackExpressions.postfixToPrefix(e.postfix()).equals(e.prefix())); check(StackExpressions.prefixToPostfix(e.prefix()).equals(e.postfix()));
            check(StackExpressions.toPostfix(StackExpressions.postfixToInfix(e.postfix())).equals(e.postfix())); check(StackExpressions.toPrefix(StackExpressions.prefixToInfix(e.prefix())).equals(e.prefix()));
        }
        check(StackExpressions.evaluateInfix("2^3^2") == 512); check(StackExpressions.evaluateInfix("8-3-2") == 3); check(StackExpressions.evaluateInfix("8/(3-5)") == -4); check(StackExpressions.evaluateInfix("0^0") == 1);
        check(StackExpressions.evaluatePostfix(new LinkedList<>(List.of("12","3","-"))) == 9);
        check(StackExpressions.prefixToPostfix(new LinkedList<>(List.of("-","12","3"))).equals(List.of("12","3","-")));
        for (String invalid : List.of("", "()", "1+", "-1", "1 2", "2(3)", "(1", "1)", "1/**2", "a+1", "1+()", "(1)2", "1.2", "2^^3")) rejects(() -> StackExpressions.toPostfix(invalid));
        for (List<String> invalid : List.of(List.<String>of(), List.of("1","2"), List.of("+","1"), List.of("-1"), List.of("x"))) { rejects(() -> StackExpressions.evaluatePostfix(invalid)); rejects(() -> StackExpressions.postfixToInfix(invalid)); }
        for (String invalid : List.of("9223372036854775807+1", "9223372036854775807*2", "1/0", "2^63", "2^(0-1)", "(0-9223372036854775807-1)/(0-1)", "9223372036854775808")) rejects(() -> StackExpressions.evaluateInfix(invalid));
        String deep = "1" + "+1".repeat(20000); check(StackExpressions.evaluateInfix(deep) == 20001);
        check(StackExpressions.evaluateInfix(StackExpressions.postfixToInfix(StackExpressions.toPostfix(deep))) == 20001);
        for (int trial = 0; trial < 3000; trial++) {
            Encoding e = encoding(random, 4); check(StackSimulations.decode(e.source(), e.decoded().length()).equals(e.decoded()));
            if (!e.decoded().isEmpty()) rejects(() -> StackSimulations.decode(e.source(), e.decoded().length() - 1));
        }
        check(StackSimulations.decode("3[a2[c]]", 9).equals("accaccacc")); check(StackSimulations.decode("2147483647[]", 0).isEmpty()); check(StackSimulations.decode("1[".repeat(20000) + "a" + "]".repeat(20000), 1).equals("a"));
        for (String invalid : List.of("[a]", "0[a]", "3a", "2[a", "a]", "2[a]]", "2[a]$", "2147483648[a]", "2")) rejects(() -> StackSimulations.decode(invalid, 100));
        rejects(() -> StackSimulations.decode("", -1));
        System.out.println("Expression tree / BigInteger / conversion / budgeted decoding independent checks passed: " + checks);
    }
}
