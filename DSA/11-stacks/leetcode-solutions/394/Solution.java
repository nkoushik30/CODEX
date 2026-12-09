import java.util.*;
class Solution {
    public String decodeString(String s) {return decode(s,100000);}
    private record Frame(StringBuilder prefix,int repeats) { }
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
}
