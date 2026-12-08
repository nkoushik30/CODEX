package lab;

import java.net.URI;
import java.util.Set;

public final class ReturnUrl {
    private final Set<String> allowedHosts;
    public ReturnUrl(Set<String> allowedHosts) { this.allowedHosts=Set.copyOf(allowedHosts); }
    public boolean isAllowed(String value) {
        try {
            URI uri=URI.create(value);
            return "https".equalsIgnoreCase(uri.getScheme()) && uri.getHost()!=null
                    && allowedHosts.contains(uri.getHost().toLowerCase()) && uri.getUserInfo()==null;
        } catch (IllegalArgumentException invalid) { return false; }
    }
}
