package example;

// API-shaped teaching example; requires a Jakarta Servlet container to compile/run.
public final class ProfileServlet {
    public record ProfileView(String displayName) {}

    public ProfileView viewFor(String displayName) {
        if (displayName == null || displayName.isBlank()) throw new IllegalArgumentException("display name required");
        return new ProfileView(displayName.strip());
    }
}
