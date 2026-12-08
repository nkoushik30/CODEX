package lab;

import java.util.concurrent.atomic.AtomicInteger;

public final class NotifierPatterns {
    private NotifierPatterns() {}
    public interface Notifier { String send(String recipient, String body); }
    public static final class LegacySmsClient {
        public String deliverText(String phoneNumber, String text) { return phoneNumber + ":" + text; }
    }
    public static final class SmsAdapter implements Notifier {
        private final LegacySmsClient client;
        public SmsAdapter(LegacySmsClient client) { this.client = client; }
        @Override public String send(String recipient, String body) { return client.deliverText(recipient, body); }
    }
    public static final class CountingDecorator implements Notifier {
        private final Notifier delegate;
        private final AtomicInteger calls = new AtomicInteger();
        public CountingDecorator(Notifier delegate) { this.delegate = delegate; }
        @Override public String send(String recipient, String body) {
            calls.incrementAndGet();
            return delegate.send(recipient, body);
        }
        public int calls() { return calls.get(); }
    }
}
