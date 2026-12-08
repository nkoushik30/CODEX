package handbook.fundamentals;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Objects;

public final class ShipmentChecks {
    private ShipmentChecks() {}

    public static void main(String[] args) throws Exception {
        valid("BK-1\tCafé\t2\r\n\rBK-2\tA🚀\t3", "shipments=2 units=5 skipped=1");
        valid("", "shipments=0 units=0 skipped=0");
        valid("\n", "shipments=0 units=0 skipped=1");
        valid("B\t" + "🚀".repeat(32) + "\t1\n", "shipments=1 units=1 skipped=0");
        valid("B\tLabel\t999999\rC\tLabel\t1", "shipments=2 units=1000000 skipped=0");
        invalid("B\tName\t0", 2, "row 1: quantity must be positive");
        invalid("B\t" + "🚀".repeat(33) + "\t1", 2, "row 1: invalid field count or value");
        invalid("B\tName\t1\nC\tLabel\t", 2, "row 2: invalid field count or value");
        invalid("B\t Bad \t1", 2, "row 1: invalid field count or value");
        invalid(" ", 2, "row 1: invalid field count or value");
        invalid("B\tName\t٣", 2, "row 1: invalid field count or value");
        invalid("B\tName\t1\r" + "X".repeat(129), 2, "row 2: line exceeds character limit");
        check(new String[]{"-"}, new byte[]{(byte) 0xC3, (byte) 0x28}, 1, "", "Unable to read UTF-8 input");
        check(new String[]{}, new byte[]{}, 2, "", "Usage: ShipmentCli <file|->");
        var file = Files.createTempFile("shipments", ".tsv");
        try {
            Files.writeString(file, "B\tCafé\t9", StandardCharsets.UTF_8);
            check(new String[]{file.toString()}, new byte[]{}, 0, "shipments=1 units=9 skipped=0", "");
        } finally {
            Files.delete(file);
        }
        check(new String[]{file.toString()}, new byte[]{}, 1, "", "Unable to read UTF-8 input");
        System.out.println("16 shipment checks passed.");
    }

    private static void valid(String input, String output) {
        check(new String[]{"-"}, input.getBytes(StandardCharsets.UTF_8), 0, output, "");
    }

    private static void invalid(String input, int status, String error) {
        check(new String[]{"-"}, input.getBytes(StandardCharsets.UTF_8), status, "", error);
    }

    private static void check(String[] args, byte[] bytes, int code, String stdout, String stderr) {
        var out = new ByteArrayOutputStream();
        var err = new ByteArrayOutputStream();
        equal(code, ShipmentCli.run(args, new ByteArrayInputStream(bytes), new PrintStream(out, true, StandardCharsets.UTF_8),
                new PrintStream(err, true, StandardCharsets.UTF_8)));
        equal(stdout, out.toString(StandardCharsets.UTF_8).strip());
        equal(stderr, err.toString(StandardCharsets.UTF_8).strip());
    }

    private static void equal(Object expected, Object actual) {
        if (!Objects.equals(expected, actual)) throw new AssertionError("Expected " + expected + " but got " + actual);
    }
}
