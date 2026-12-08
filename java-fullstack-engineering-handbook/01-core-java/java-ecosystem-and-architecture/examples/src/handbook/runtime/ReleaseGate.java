package handbook.runtime;

import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;

public final class ReleaseGate {
    private static final int CLASS_MAGIC = 0xCAFEBABE;
    private static final int PREVIEW_MINOR = 0xffff;

    private ReleaseGate() {
    }

    public static void main(String[] args) {
        System.exit(run(args, System.out, System.err));
    }

    static int run(String[] args, PrintStream out, PrintStream err) {
        if (args.length != 2 || (!args[0].equals("17") && !args[0].equals("21"))) {
            err.println("Usage: ReleaseGate <17|21> <class-file>");
            return 2;
        }
        int maxMajor = Integer.parseInt(args[0]) + 44;
        try (DataInputStream source = new DataInputStream(Files.newInputStream(Path.of(args[1])))) {
            if (source.readInt() != CLASS_MAGIC) {
                err.println("Rejected: invalid class magic");
                return 1;
            }
            int minor = source.readUnsignedShort();
            int major = source.readUnsignedShort();
            if (minor == PREVIEW_MINOR || major < 45 || major > maxMajor) {
                err.printf("Rejected: class version %d.%d for Java %s%n", major, minor, args[0]);
                return 1;
            }
            if (major >= 56 && minor != 0) {
                err.printf("Rejected: invalid minor version %d for class major %d%n", minor, major);
                return 1;
            }
            out.printf("Accepted header: class version %d.%d for Java %s%n", major, minor, args[0]);
            return 0;
        } catch (EOFException failure) {
            err.println("Rejected: truncated class header");
            return 1;
        } catch (IOException | InvalidPathException failure) {
            err.println("Rejected: unable to read class file");
            return 1;
        }
    }
}
