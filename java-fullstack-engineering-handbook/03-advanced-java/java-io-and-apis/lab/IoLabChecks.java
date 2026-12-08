package lab;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public final class IoLabChecks {
    private IoLabChecks() {}
    public static void main(String[] args) throws IOException {
        byte[] text = "café".getBytes(StandardCharsets.UTF_8);
        assert IoLab.readUtf8(new ByteArrayInputStream(text), text.length).equals("café");
        assert IoLab.readUtf8(new ByteArrayInputStream(new byte[0]), 0).isEmpty();
        boolean overLimit = false;
        try { IoLab.readUtf8(new ByteArrayInputStream(text), text.length - 1); }
        catch (IOException expected) { overLimit = true; }
        assert overLimit;
        Path directory = Files.createTempDirectory("io-lab-");
        Path target = directory.resolve("result.txt");
        IoLab.atomicWrite(target, text);
        assert IoLab.readUtf8NoFollow(target, text.length).equals("café");
        IoLab.atomicWrite(target, "replaced".getBytes(StandardCharsets.UTF_8));
        assert IoLab.readUtf8NoFollow(target, 8).equals("replaced");
        Path outside = directory.resolve("outside.txt");
        Files.writeString(outside, "outside");
        Path link = directory.resolve("link.txt");
        Files.createSymbolicLink(link, outside.getFileName());
        boolean symlinkRejected = false;
        try { IoLab.readUtf8NoFollow(link, 100); }
        catch (IOException expected) { symlinkRejected = true; }
        assert symlinkRejected;
        try (var paths = Files.list(directory)) {
            assert paths.noneMatch(path -> path.getFileName().toString().endsWith(".tmp"));
        }
        Files.delete(link);
        Files.delete(outside);
        Files.delete(target);
        Files.delete(directory);
        System.out.println("I/O checks passed: 7");
    }
}
