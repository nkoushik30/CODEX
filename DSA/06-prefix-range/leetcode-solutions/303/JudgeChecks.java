public final class JudgeChecks {
    private JudgeChecks() { }
    public static void main(String[] args) {NumArray a=new NumArray(new int[]{-2,0,3,-5,2,-1});if(a.sumRange(0,2)!=1||a.sumRange(2,5)!=-1||a.sumRange(0,5)!=-3)throw new AssertionError();System.out.println("Prefix adapter 303 interface checks passed");}
}
