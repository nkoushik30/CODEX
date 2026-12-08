package lab;

public record TokenClaims(String issuer, String audience, String subject, long expiresAt, long notBefore) {
    public boolean acceptable(String expectedIssuer, String expectedAudience, long now, long skewSeconds) {
        return issuer != null && issuer.equals(expectedIssuer)
                && audience != null && audience.equals(expectedAudience)
                && subject != null && !subject.isBlank()
                && expiresAt > now - skewSeconds && notBefore <= now + skewSeconds;
    }
}
