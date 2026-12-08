package lab;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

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
}
