import java.net.URLClassLoader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import javax.tools.ToolProvider;

/** Source-launcher alternative when javac is not available as a shell command. */
public final class RunBookingChecks {
    public static void main(String[] args) throws Exception {
        if (args.length != 2) throw new IllegalArgumentException("pass BookingService.java and BookingServiceCheck.java");
        var compiler = ToolProvider.getSystemJavaCompiler();
        if (compiler == null) throw new IllegalStateException("Java compiler module is unavailable");
        Path output = Files.createTempDirectory("booking-capstone-classes-");
        var command = new ArrayList<String>();
        command.add("-d");
        command.add(output.toString());
        command.add(args[0]);
        command.add(args[1]);
        int result = compiler.run(null, System.out, System.err, command.toArray(String[]::new));
        if (result != 0) throw new IllegalStateException("booking source compilation failed: " + result);
        try (var loader = new URLClassLoader(new java.net.URL[] { output.toUri().toURL() })) {
            loader.loadClass("capstone.booking.BookingServiceCheck")
                    .getMethod("main", String[].class)
                    .invoke(null, (Object) new String[0]);
        }
    }
}
