package handbook.design.reservation;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;

/** Capacity assumptions with explicit units. Results are estimates rather than load measurements. */
public final class TrafficEnvelope {
    private static final BigDecimal SECONDS_PER_DAY = BigDecimal.valueOf(86_400);

    private TrafficEnvelope() {
    }

    public static Envelope estimate(long requestsPerDay, int peakFactor, long confirmationsPerDay,
                                    int bytesPerConfirmation, int retentionDays, int copies) {
        if (requestsPerDay < 0 || confirmationsPerDay < 0 || confirmationsPerDay > requestsPerDay
                || peakFactor < 1 || bytesPerConfirmation < 1 || retentionDays < 1 || copies < 1) {
            throw new IllegalArgumentException("invalid capacity assumptions");
        }
        BigDecimal requests = BigDecimal.valueOf(requestsPerDay);
        BigDecimal average = requests.divide(SECONDS_PER_DAY, MathContext.DECIMAL128);
        BigDecimal peak = requests.multiply(BigDecimal.valueOf(peakFactor))
                .divide(SECONDS_PER_DAY, MathContext.DECIMAL128);
        BigInteger retained = BigInteger.valueOf(confirmationsPerDay)
                .multiply(BigInteger.valueOf(bytesPerConfirmation))
                .multiply(BigInteger.valueOf(retentionDays))
                .multiply(BigInteger.valueOf(copies));
        return new Envelope(average, peak, retained);
    }

    public record Envelope(BigDecimal averageRequestsPerSecond, BigDecimal peakRequestsPerSecond,
                           BigInteger retainedConfirmationBytes) {
    }
}
