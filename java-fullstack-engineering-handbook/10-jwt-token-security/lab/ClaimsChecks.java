package lab;

public final class ClaimsChecks {
    private ClaimsChecks() {}
    public static void main(String[] args) {
        var valid=new TokenClaims("issuer","api","user-1",200,90);
        assert valid.acceptable("issuer","api",100,5);
        assert !valid.acceptable("issuer","other",100,5);
        assert !new TokenClaims("issuer","api"," ",200,90).acceptable("issuer","api",100,5);
        assert !new TokenClaims("issuer","api","u",90,90).acceptable("issuer","api",100,0);
        System.out.println("JWT claim checks passed: 4 (signature not tested)");
    }
}
