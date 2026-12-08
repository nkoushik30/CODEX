package handbook.fundamentals;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.regex.Pattern;

/** Reads an intentionally small TSV contract, not a general CSV or TSV format. */
public final class ShipmentReader {
    static final int MAX_LINE_UNITS = 128;
    private static final Pattern SKU = Pattern.compile("[A-Z][A-Z0-9-]{0,11}");
    private static final Pattern QUANTITY = Pattern.compile("[0-9]{1,6}");

    private ShipmentReader() {}

    public record Summary(long shipments, long units, long skipped) {}

    /** Reads to end of input. The caller owns the supplied reader. */
    public static Summary summarize(BufferedReader reader) throws IOException {
        long row = 0;
        long shipments = 0;
        long units = 0;
        long skipped = 0;
        String line;
        while ((line = readBoundedLine(reader, row + 1)) != null) {
            row++;
            if (line.isEmpty()) {
                skipped++;
                continue;
            }
            units = Math.addExact(units, quantity(line, row));
            shipments++;
        }
        return new Summary(shipments, units, skipped);
    }

    private static int quantity(String line, long row) {
        String[] fields = line.split("\t", -1);
        if (fields.length != 3 || !SKU.matcher(fields[0]).matches() || !validLabel(fields[1])
                || !QUANTITY.matcher(fields[2]).matches()) {
            throw new InvalidRecord(row, "invalid field count or value");
        }
        int quantity = Integer.parseInt(fields[2]);
        if (quantity == 0) throw new InvalidRecord(row, "quantity must be positive");
        return quantity;
    }

    private static boolean validLabel(String label) {
        return !label.isBlank() && label.equals(label.strip()) && label.codePointCount(0, label.length()) <= 32
                && label.codePoints().noneMatch(cp -> Character.isISOControl(cp)
                || (cp >= Character.MIN_SURROGATE && cp <= Character.MAX_SURROGATE));
    }

    private static String readBoundedLine(BufferedReader input, long row) throws IOException {
        StringBuilder line = new StringBuilder(32);
        int character;
        while ((character = input.read()) != -1) {
            if (character == '\n') return line.toString();
            if (character == '\r') {
                input.mark(1);
                if (input.read() != '\n') input.reset();
                return line.toString();
            }
            if (line.length() == MAX_LINE_UNITS) throw new InvalidRecord(row, "line exceeds character limit");
            line.append((char) character);
        }
        return line.isEmpty() ? null : line.toString();
    }

    public static final class InvalidRecord extends IllegalArgumentException {
        private static final long serialVersionUID = 1L;

        private InvalidRecord(long row, String message) {
            super("row " + row + ": " + message);
        }
    }
}
