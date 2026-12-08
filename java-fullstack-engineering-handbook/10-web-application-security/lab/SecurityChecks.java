package lab;

import java.util.Set;

public final class SecurityChecks {
    private SecurityChecks() {}
    public static void main(String[] args) {
        var guard=new ReturnUrl(Set.of("app.example"));
        assert guard.isAllowed("https://app.example/profile");
        assert !guard.isAllowed("http://app.example/profile");
        assert !guard.isAllowed("https://evil.example");
        assert !guard.isAllowed("https://user@app.example");
        System.out.println("return URL checks passed: 4");
    }
}
