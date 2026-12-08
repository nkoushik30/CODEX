package lab;

import java.util.Set;

public final class MvcChecks {
    private MvcChecks() {}
    public static void main(String[] args) {
        var dto = RequestContract.bind(" Ada ", " UTC ", Set.of("displayName", "timezone"));
        assert dto.displayName().equals("Ada") && dto.timezone().equals("UTC");
        assert RequestContract.statusFor(false) == 404;
        boolean rejected = false;
        try { RequestContract.bind("Ada", "UTC", Set.of("role")); } catch (IllegalArgumentException expected) { rejected = true; }
        assert rejected;
        System.out.println("MVC contract checks passed: 3");
    }
}
