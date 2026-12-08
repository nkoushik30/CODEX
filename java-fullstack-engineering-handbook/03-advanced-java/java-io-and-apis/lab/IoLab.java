package lab;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.charset.StandardCharsets;
import java.util.Set;

public final class IoLab {
    private IoLab() {}

    public static String readUtf8(InputStream input, int maxBytes) throws IOException {
        if (input == null || maxBytes < 0) throw new IllegalArgumentException("input required and limit non-negative");
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        byte[] buffer = new byte[128];
        int count;
        while ((count = input.read(buffer)) != -1) {
            if (output.size() + count > maxBytes) throw new IOException("input exceeds byte limit");
            output.write(buffer, 0, count);
        }
        return output.toString(StandardCharsets.UTF_8);
    }

    public static String readUtf8NoFollow(Path path, int maxBytes) throws IOException {
        if (path == null) throw new IllegalArgumentException("path required");
        try (InputStream input = Channels.newInputStream(FileChannel.open(
                path, Set.of(StandardOpenOption.READ, LinkOption.NOFOLLOW_LINKS)))) {
            return readUtf8(input, maxBytes);
        }
    }

    public static void atomicWrite(Path target, byte[] content) throws IOException {
        if (target == null || content == null || target.getParent() == null) {
            throw new IllegalArgumentException("target with parent and content required");
        }
        Path temporary = Files.createTempFile(target.getParent(), "." + target.getFileName(), ".tmp");
        try {
            try (FileChannel channel = FileChannel.open(temporary, StandardOpenOption.WRITE,
                    StandardOpenOption.TRUNCATE_EXISTING)) {
                ByteBuffer buffer = ByteBuffer.wrap(content);
                while (buffer.hasRemaining()) channel.write(buffer);
                channel.force(true);
            }
            Files.move(temporary, target, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } finally {
            Files.deleteIfExists(temporary);
        }
    }
}
