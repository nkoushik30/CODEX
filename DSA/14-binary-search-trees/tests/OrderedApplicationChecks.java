import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.Random;

public final class OrderedApplicationChecks {
    private static int checks;
    private OrderedApplicationChecks() { }
    private static void check(boolean condition){checks++;if(!condition)throw new AssertionError("check "+checks);}
    private static void rejects(Runnable action){boolean failed=false;try{action.run();}catch(IllegalArgumentException e){failed=true;}check(failed);}
    public static void main(String[] args){
        Random random=new Random(1415);OrderedApplications.Calendar calendar=new OrderedApplications.Calendar();List<OrderedApplications.Interval> model=new ArrayList<>();
        for(int op=0;op<20000;op++){
            long start=random.nextInt(401)-200,end=start+1+random.nextInt(30);
            if(random.nextInt(3)==0){boolean removed=model.removeIf(interval->interval.start()==start);check(calendar.cancel(start)==removed);}
            else{boolean overlap=false;for(OrderedApplications.Interval interval:model)if(start<interval.end()&&interval.start()<end)overlap=true;check(calendar.book(start,end)==!overlap);if(!overlap)model.add(new OrderedApplications.Interval(start,end));}
            model.sort(Comparator.comparingLong(OrderedApplications.Interval::start));check(calendar.snapshot().equals(model));Optional<OrderedApplications.Interval> next=model.stream().filter(interval->interval.start()>=start).findFirst();check(calendar.nextAtOrAfter(start).equals(next));
        }
        OrderedApplications.Calendar extremes=new OrderedApplications.Calendar();check(extremes.book(Long.MIN_VALUE,0));check(extremes.book(0,Long.MAX_VALUE));check(!extremes.book(-1,1));rejects(()->extremes.book(1,1));rejects(()->extremes.book(2,1));
        for(int trial=0;trial<2000;trial++){
            int[] values=new int[1+random.nextInt(25)];for(int i=0;i<values.length;i++)values[i]=random.nextInt(11)-5;int query=random.nextInt(21)-10;
            for(int width=1;width<=values.length;width++){List<OptionalInt> expected=new ArrayList<>();for(int start=0;start+width<=values.length;start++){OptionalInt best=OptionalInt.empty();for(int i=start;i<start+width;i++)if(values[i]<=query&&(best.isEmpty()||values[i]>best.getAsInt()))best=OptionalInt.of(values[i]);expected.add(best);}check(OrderedApplications.windowFloors(values,width,query).equals(expected));}
        }
        check(OrderedApplications.windowFloors(new int[]{Integer.MIN_VALUE,Integer.MAX_VALUE},1,Integer.MIN_VALUE).equals(List.of(OptionalInt.of(Integer.MIN_VALUE),OptionalInt.empty())));rejects(()->OrderedApplications.windowFloors(new int[]{},1,0));rejects(()->OrderedApplications.windowFloors(new int[]{1},0,0));rejects(()->OrderedApplications.windowFloors(new int[]{1},2,0));
        System.out.println("Ordered calendar / independent overlap scan / counted-window floor checks passed: "+checks);
    }
}
