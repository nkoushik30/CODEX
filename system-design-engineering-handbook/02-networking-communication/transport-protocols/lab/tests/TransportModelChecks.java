package lab;
public final class TransportModelChecks {
    private TransportModelChecks() {}
    private static void eq(int a,int b) { if(a!=b) throw new AssertionError(a+" != "+b); }
    public static void main(String[] args) {
        if (!"SYN,SYN-ACK,ACK".equals(TransportModel.handshake())) throw new AssertionError();
        eq(500,TransportModel.timeoutMillis(0,500,4000));
        eq(2000,TransportModel.timeoutMillis(2,500,4000));
        eq(4000,TransportModel.timeoutMillis(5,500,4000));
        eq(48000,TransportModel.inFlight(64000,48000));
        System.out.println("5 transport model checks passed.");
    }
}
