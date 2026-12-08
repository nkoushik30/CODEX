package lab;

public final class PatternChecks {
    private PatternChecks() {}
    public static void main(String[] args) {
        assert MessageFactory.forChannel(MessageFactory.Channel.EMAIL).format("a", "hello").equals("email:a:hello");
        assert MessageFactory.forChannel(MessageFactory.Channel.SMS).format("b", "hi").equals("sms:b:hi");
        var options = new MessageFactory.RetryOptions.Builder().attempts(3).delayMillis(50).build();
        assert options.attempts() == 3 && options.delayMillis() == 50;
        boolean invalid = false;
        try { new MessageFactory.RetryOptions.Builder().attempts(0).build(); }
        catch (IllegalArgumentException expected) { invalid = true; }
        assert invalid;
        System.out.println("creational-pattern checks passed: 4");
    }
}
