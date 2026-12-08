package handbook.errors;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;

public final class ImportLab {
    private ImportLab() {}

    public static final class RowException extends Exception {
        private static final long serialVersionUID = 1L;
        private final int row;
        public RowException(int row, String message, Throwable cause) {
            super("row " + row + ": " + message, cause);
            this.row = row;
        }
        public int row() { return row; }
    }

    public static List<Integer> readValues(Reader source) throws IOException, RowException {
        List<Integer> values = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(source)) {
            String line;
            while ((line = reader.readLine()) != null) {
                int row = values.size() + 1;
                try {
                    int value = Integer.parseInt(line);
                    if (value < 0 || value > 1_000_000) throw new IllegalArgumentException("outside range");
                    values.add(value);
                } catch (IllegalArgumentException failure) {
                    throw new RowException(row, "invalid integer", failure);
                }
            }
        }
        return List.copyOf(values);
    }

    public static void main(String[] args) {
        try {
            System.out.println(readValues(new java.io.StringReader("12\n18\n")));
        } catch (IOException | RowException failure) {
            System.err.println(failure.getMessage());
        }
    }
}
