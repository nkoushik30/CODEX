package lab;

public final class BatchChecks {
    private BatchChecks() {}
    public static void main(String[] args) {
        assert BatchPlan.batches(0,100)==0; assert BatchPlan.batches(201,100)==3;
        assert BatchPlan.flushEvery(100,100)==1; assert BatchPlan.flushEvery(101,100)==0;
        boolean invalid=false; try { BatchPlan.batches(1,0); } catch (IllegalArgumentException expected) { invalid=true; }
        assert invalid; System.out.println("persistence batch checks passed: 5");
    }
}
