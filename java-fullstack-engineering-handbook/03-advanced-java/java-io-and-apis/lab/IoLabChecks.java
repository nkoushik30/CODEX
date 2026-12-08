package lab;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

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
        System.out.println("I/O checks passed: 3");
    }
}
