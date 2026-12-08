package lab;

import java.util.HashSet;
import java.util.Set;

public final class CheckoutChecks {
    private CheckoutChecks() {}
    public static void main(String[] args) {
        Set<String> saved = new HashSet<>(); int[] commits={0}, rollbacks={0};
        CheckoutService svc = new CheckoutService(new CheckoutService.Orders(){
            public boolean exists(String id){return saved.contains(id);} public void save(CheckoutService.Order o){saved.add(o.id());}
        }, new CheckoutService.UnitOfWork(){public void commit(){commits[0]++;} public void rollback(){rollbacks[0]++;}});
        assert svc.checkout(new CheckoutService.Order("o1",500)).accepted();
        assert svc.checkout(new CheckoutService.Order("o1",500)).reason().equals("duplicate");
        assert commits[0]==1 && rollbacks[0]==0;
        System.out.println("enterprise app checks passed: 3");
    }
}
