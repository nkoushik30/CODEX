package lab;

public final class PatternChecks {
    private PatternChecks() {}
    public static void main(String[] args) {
        var adapter = new NotifierPatterns.SmsAdapter(new NotifierPatterns.LegacySmsClient());
        var counted = new NotifierPatterns.CountingDecorator(adapter);
        assert counted.send("+100", "hello").equals("+100:hello");
        assert counted.calls() == 1;
        counted.send("+200", "again");
        assert counted.calls() == 2;
        System.out.println("structural-pattern checks passed: 3");
    }
}
