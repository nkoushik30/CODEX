package handbook.errors;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.List;

public final class ImportLabChecks {
    private ImportLabChecks() {}
    public static void main(String[] args) throws Exception {
        if (!ImportLab.readValues(new StringReader("12\n18\n")).equals(List.of(12,18))) throw new AssertionError();
        try { ImportLab.readValues(new StringReader("12\nbad\n")); throw new AssertionError(); }
        catch (ImportLab.RowException e) {
            if (e.row() != 2 || !(e.getCause() instanceof IllegalArgumentException)) throw new AssertionError();
        }
        Reader broken = new Reader() {
            public int read(char[] c, int off, int len) throws IOException { throw new IOException("fixture"); }
            public void close() {}
        };
        try { ImportLab.readValues(broken); throw new AssertionError(); }
        catch (IOException expected) { }
        Reader brokenClose = new Reader() {
            private boolean read;
            public int read(char[] c, int off, int len) {
                if (read) return -1;
                read = true;
                c[off] = 'x';
                return 1;
            }
            public void close() throws IOException { throw new IOException("close fixture"); }
        };
        try { ImportLab.readValues(brokenClose); throw new AssertionError(); }
        catch (ImportLab.RowException primary) {
            if (primary.getSuppressed().length != 1
                    || !(primary.getSuppressed()[0] instanceof IOException)) throw new AssertionError();
        }
        System.out.println("4 exception propagation and resource checks passed.");
    }
}
