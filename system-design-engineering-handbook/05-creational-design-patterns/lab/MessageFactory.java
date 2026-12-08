package lab;

public final class MessageFactory {
    public enum Channel { EMAIL, SMS }
    public interface Formatter { String format(String recipient, String body); }

    public static Formatter forChannel(Channel channel) {
        return switch (channel) {
            case EMAIL -> (recipient, body) -> "email:" + recipient + ":" + body;
            case SMS -> (recipient, body) -> "sms:" + recipient + ":" + body;
        };
    }

    public record RetryOptions(int attempts, long delayMillis) {
        public RetryOptions {
            if (attempts < 1 || delayMillis < 0) throw new IllegalArgumentException("invalid retry options");
        }
        public static final class Builder {
            private int attempts = 1;
            private long delayMillis;
            public Builder attempts(int value) { attempts = value; return this; }
            public Builder delayMillis(long value) { delayMillis = value; return this; }
            public RetryOptions build() { return new RetryOptions(attempts, delayMillis); }
        }
    }
}
