import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/** Binary +,-,*,/,^; nonnegative long literals; no unary signs, identifiers or implicit multiplication. */
public final class StackExpressions {
    private StackExpressions() { }
    private static boolean operator(String token) { return token.length() == 1 && "+-*/^".indexOf(token.charAt(0)) >= 0; }
    private static int precedence(String op) { return op.equals("^") ? 3 : op.equals("*") || op.equals("/") ? 2 : 1; }
    private static long literal(String token) {
        if (token.isEmpty()) throw new IllegalArgumentException("empty literal");
        for (int i = 0; i < token.length(); i++) if (token.charAt(i) < '0' || token.charAt(i) > '9') throw new IllegalArgumentException("invalid literal");
        return Long.parseLong(token);
    }
    public static List<String> toPostfix(String infix) {
        List<String> output = new ArrayList<>(); ArrayDeque<String> operators = new ArrayDeque<>();
        boolean operandExpected = true;
        for (int i = 0; i < infix.length();) {
            char c = infix.charAt(i);
            if (Character.isWhitespace(c)) { i++; continue; }
            if (c >= '0' && c <= '9') {
                if (!operandExpected) throw new IllegalArgumentException("missing operator");
                int start = i++;
                while (i < infix.length() && infix.charAt(i) >= '0' && infix.charAt(i) <= '9') i++;
                String token = infix.substring(start, i); literal(token); output.add(token); operandExpected = false;
            } else if (c == '(') {
                if (!operandExpected) throw new IllegalArgumentException("implicit multiplication");
                operators.push("("); i++;
            } else if (c == ')') {
                if (operandExpected) throw new IllegalArgumentException("empty or incomplete parentheses");
                while (!operators.isEmpty() && !operators.peek().equals("(")) output.add(operators.pop());
                if (operators.isEmpty()) throw new IllegalArgumentException("unmatched close");
                operators.pop(); operandExpected = false; i++;
            } else {
                String token = Character.toString(c);
                if (!operator(token) || operandExpected) throw new IllegalArgumentException("expected operand/binary operator");
                while (!operators.isEmpty() && !operators.peek().equals("(") &&
                        (precedence(operators.peek()) > precedence(token) ||
                         (precedence(operators.peek()) == precedence(token) && !token.equals("^")))) output.add(operators.pop());
                operators.push(token); operandExpected = true; i++;
            }
        }
        if (operandExpected) throw new IllegalArgumentException("empty or incomplete expression");
        while (!operators.isEmpty()) {
            String op = operators.pop(); if (op.equals("(")) throw new IllegalArgumentException("unclosed parenthesis"); output.add(op);
        }
        return List.copyOf(output);
    }
    private static long apply(String op, long left, long right) {
        return switch (op) {
            case "+" -> Math.addExact(left, right);
            case "-" -> Math.subtractExact(left, right);
            case "*" -> Math.multiplyExact(left, right);
            case "/" -> {
                if (left == Long.MIN_VALUE && right == -1) throw new ArithmeticException("division overflow");
                yield left / right; // Java truncation toward zero; zero divisor throws.
            }
            case "^" -> power(left, right);
            default -> throw new IllegalArgumentException("invalid operator");
        };
    }
    private static long power(long base, long exponent) {
        if (exponent < 0) throw new ArithmeticException("negative integer exponent");
        long result = 1;
        while (exponent != 0) {
            if ((exponent & 1) != 0) result = Math.multiplyExact(result, base);
            exponent >>>= 1;
            if (exponent != 0) base = Math.multiplyExact(base, base);
        }
        return result; // including 0^0=1 by this API's convention.
    }
    public static long evaluatePostfix(List<String> tokens) { return evaluate(tokens, false); }
    public static long evaluatePrefix(List<String> tokens) { return evaluate(tokens, true); }
    private static long evaluate(List<String> tokens, boolean prefix) {
        tokens = List.copyOf(tokens);
        ArrayDeque<Long> values = new ArrayDeque<>();
        for (int step = 0; step < tokens.size(); step++) {
            String token = tokens.get(prefix ? tokens.size() - 1 - step : step);
            if (operator(token)) {
                if (values.size() < 2) throw new IllegalArgumentException("missing operand");
                long first = values.pop(), second = values.pop();
                values.push(prefix ? apply(token, first, second) : apply(token, second, first));
            } else values.push(literal(token));
        }
        if (values.size() != 1) throw new IllegalArgumentException("extra/missing operands");
        return values.pop();
    }
    public static long evaluateInfix(String infix) { return evaluatePostfix(toPostfix(infix)); }
    private record Node(String token, Node left, Node right) { }
    private static Node tree(List<String> tokens, boolean prefix) {
        tokens = List.copyOf(tokens);
        ArrayDeque<Node> values = new ArrayDeque<>();
        for (int step = 0; step < tokens.size(); step++) {
            String token = tokens.get(prefix ? tokens.size() - 1 - step : step);
            if (operator(token)) {
                if (values.size() < 2) throw new IllegalArgumentException("missing operand");
                Node first = values.pop(), second = values.pop();
                values.push(new Node(token, prefix ? first : second, prefix ? second : first));
            } else { literal(token); values.push(new Node(token, null, null)); }
        }
        if (values.size() != 1) throw new IllegalArgumentException("extra/missing operands");
        return values.pop();
    }
    private record Visit(Node node, int phase) { }
    private static List<String> notation(Node root, boolean prefix) {
        List<String> output = new ArrayList<>(); ArrayDeque<Visit> work = new ArrayDeque<>(); work.push(new Visit(root, 0));
        while (!work.isEmpty()) {
            Visit visit = work.pop(); Node node = visit.node();
            if (node.left() == null) output.add(node.token());
            else if (visit.phase() == 1) output.add(node.token());
            else {
                if (prefix) output.add(node.token()); else work.push(new Visit(node, 1));
                work.push(new Visit(node.right(), 0)); work.push(new Visit(node.left(), 0));
            }
        }
        return List.copyOf(output);
    }
    private static String infix(Node root) {
        StringBuilder output = new StringBuilder(); ArrayDeque<Visit> work = new ArrayDeque<>(); work.push(new Visit(root, 0));
        while (!work.isEmpty()) {
            Visit visit = work.pop(); Node node = visit.node();
            if (node.left() == null) output.append(node.token());
            else if (visit.phase() == 0) {
                output.append('('); work.push(new Visit(node, 1)); work.push(new Visit(node.left(), 0));
            } else if (visit.phase() == 1) {
                output.append(' ').append(node.token()).append(' '); work.push(new Visit(node, 2)); work.push(new Visit(node.right(), 0));
            } else output.append(')');
        }
        return output.toString();
    }
    public static List<String> toPrefix(String infix) { return notation(tree(toPostfix(infix), false), true); }
    public static List<String> prefixToPostfix(List<String> prefix) { return notation(tree(prefix, true), false); }
    public static List<String> postfixToPrefix(List<String> postfix) { return notation(tree(postfix, false), true); }
    public static String postfixToInfix(List<String> postfix) { return infix(tree(postfix, false)); }
    public static String prefixToInfix(List<String> prefix) { return infix(tree(prefix, true)); }
    public static void main(String[] args) {
        for (String expression : List.of("12 - 3 * (2 + 1)", "2^3^2", "8-3-2")) {
            System.out.println(expression + " => " + toPostfix(expression) + " / " + toPrefix(expression) + " = " + evaluateInfix(expression));
        }
    }
}
