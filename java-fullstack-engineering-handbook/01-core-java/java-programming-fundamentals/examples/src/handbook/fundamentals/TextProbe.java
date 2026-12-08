package handbook.fundamentals;

import java.text.Normalizer;
import java.util.Locale;
import java.util.Scanner;

public final class TextProbe {
    private TextProbe() {}

    public static void main(String[] args) {
        String label = new StringBuilder("A").appendCodePoint(0x1F680).toString();
        System.out.println("utf16=" + label.length() + " codepoints=" + label.codePointCount(0, label.length()));
        String decomposed = "Cafe\u0301";
        String composed = "Caf\u00e9";
        System.out.println("same=" + composed.equals(decomposed) + " nfc="
                + composed.equals(Normalizer.normalize(decomposed, Normalizer.Form.NFC)));
        var log = new StringBuffer().append("qty=");
        try (var fields = new Scanner("17 note").useLocale(Locale.ROOT)) {
            log.append(fields.nextInt()).append(" tag=").append(fields.next());
        }
        System.out.println(log);
    }
}
