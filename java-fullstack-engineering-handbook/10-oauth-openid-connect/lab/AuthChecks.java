package lab;

import java.util.Set;

public final class AuthChecks {
    private AuthChecks() {}
    public static void main(String[] args) {
        var guard=new AuthRequestGuard(Set.of("https://client.example/callback"));
        assert guard.begin("https://client.example/callback","0123456789abcdef").contains("callback");
        assert guard.consume("0123456789abcdef"); assert !guard.consume("0123456789abcdef");
        boolean rejected=false; try { guard.begin("https://evil.example","0123456789abcdef"); } catch (IllegalArgumentException expected) { rejected=true; }
        assert rejected; System.out.println("OAuth request guard checks passed: 4");
    }
}
