package lab;

import java.util.Set;

public final class AuthRequestGuard {
    private final Set<String> redirects; private String pendingState;
    public AuthRequestGuard(Set<String> redirects) { this.redirects=Set.copyOf(redirects); }
    public String begin(String redirect, String state) {
        if (!redirects.contains(redirect)) throw new IllegalArgumentException("redirect not registered");
        if (state==null || state.length()<16) throw new IllegalArgumentException("state too short");
        pendingState=state; return redirect;
    }
    public boolean consume(String returnedState) {
        boolean valid=pendingState!=null && pendingState.equals(returnedState);
        pendingState=null; return valid;
    }
}
