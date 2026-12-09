import java.util.ArrayDeque;
import java.util.Arrays;

public final class StackSimulations {
    private StackSimulations() { }
    /** Nonzero signed asteroids, equal speeds; survivors preserve encounter order. */
    public static int[] asteroids(int[] input) {
        for (int value : input) if (value == 0) throw new IllegalArgumentException("zero asteroid");
        int[] survivors = new int[input.length]; int size = 0;
        for (int value : input) {
            boolean alive = true;
            while (alive && value < 0 && size > 0 && survivors[size - 1] > 0) {
                long right = survivors[size - 1], left = -(long) value;
                if (right <= left) size--;
                if (right >= left) alive = false;
            }
            if (alive) survivors[size++] = value;
        }
        return Arrays.copyOf(survivors, size);
    }
    private record Frame(StringBuilder prefix, int repeats) { }
    /** Grammar: sequence of ASCII letters or positive-count[sequence]. Counts fit int.
     * Bounds EVERY materialized intermediate, not just the final output; no recursion. */
    public static String decode(String encoded, int budget) {
        if (budget < 0) throw new IllegalArgumentException("negative budget");
        ArrayDeque<Frame> frames = new ArrayDeque<>();
        StringBuilder current = new StringBuilder();
        for (int i = 0; i < encoded.length();) {
            char c = encoded.charAt(i);
            if (c >= '0' && c <= '9') {
                int count = 0;
                do {
                    count = Math.addExact(Math.multiplyExact(count, 10), encoded.charAt(i++) - '0');
                } while (i < encoded.length() && encoded.charAt(i) >= '0' && encoded.charAt(i) <= '9');
                if (count == 0 || i == encoded.length() || encoded.charAt(i) != '[') throw new IllegalArgumentException("expected positive count and bracket");
                frames.push(new Frame(current, count)); current = new StringBuilder(); i++;
            } else if (c == ']') {
                if (frames.isEmpty()) throw new IllegalArgumentException("unmatched close");
                Frame frame = frames.pop();
                long length = frame.prefix().length() + (long) frame.repeats() * current.length();
                if (length > budget) throw new IllegalArgumentException("decoded budget exceeded");
                String piece = current.toString(); current = frame.prefix();
                // Empty bodies must not trigger count iterations (count may be MAX_VALUE).
                if (!piece.isEmpty()) for (int repeat = 0; repeat < frame.repeats(); repeat++) current.append(piece);
                i++;
            } else if ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z')) {
                if (current.length() == budget) throw new IllegalArgumentException("decoded budget exceeded");
                current.append(c); i++;
            } else throw new IllegalArgumentException("invalid encoding character");
        }
        if (!frames.isEmpty()) throw new IllegalArgumentException("unclosed bracket");
        return current.toString();
    }
    public static void main(String[] args) {
        System.out.println(Arrays.toString(asteroids(new int[]{10,2,-5})));
        System.out.println(Arrays.toString(asteroids(new int[]{8,-8})));
        System.out.println(decode("3[a2[c]]", 9) + " " + decode("2147483647[]", 0));
    }
}
