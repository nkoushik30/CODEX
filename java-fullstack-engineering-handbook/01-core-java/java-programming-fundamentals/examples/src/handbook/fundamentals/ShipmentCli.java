package handbook.fundamentals;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;

public final class ShipmentCli {
    private ShipmentCli() {}

    public static void main(String[] args) {
        int status = run(args, System.in, System.out, System.err);
        if (status != 0) System.exit(status);
    }

    static int run(String[] args, InputStream stdin, PrintStream output, PrintStream errors) {
        if (args.length != 1 || args[0].isBlank()) {
            errors.println("Usage: ShipmentCli <file|->");
            return 2;
        }
        try {
            ShipmentReader.Summary summary;
            if (args[0].equals("-")) {
                summary = ShipmentReader.summarize(decode(stdin));
            } else {
                try (var file = Files.newInputStream(Path.of(args[0]))) {
                    summary = ShipmentReader.summarize(decode(file));
                }
            }
            output.println("shipments=" + summary.shipments() + " units=" + summary.units() + " skipped=" + summary.skipped());
            return 0;
        } catch (ShipmentReader.InvalidRecord invalid) {
            errors.println(invalid.getMessage());
            return 2;
        } catch (InvalidPathException | IOException failure) {
            errors.println("Unable to read UTF-8 input");
            return 1;
        } catch (ArithmeticException overflow) {
            errors.println("Shipment units exceed supported range");
            return 1;
        }
    }

    private static BufferedReader decode(InputStream input) {
        var utf8 = StandardCharsets.UTF_8.newDecoder().onMalformedInput(CodingErrorAction.REPORT)
                .onUnmappableCharacter(CodingErrorAction.REPORT);
        return new BufferedReader(new InputStreamReader(input, utf8));
    }
}
