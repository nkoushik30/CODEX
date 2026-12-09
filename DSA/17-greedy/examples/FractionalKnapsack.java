import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

/** Divisible items, integral positive weights, nonnegative values/capacity, exact rational result. */
public final class FractionalKnapsack {
    private FractionalKnapsack() { }
    public record Item(int id,long weight,long value){public Item {if(weight<=0||value<0)throw new IllegalArgumentException("positive weight, nonnegative value");}}
    public record Rational(BigInteger numerator,BigInteger denominator){public Rational {if(denominator.signum()<=0)throw new IllegalArgumentException("positive denominator");BigInteger gcd=numerator.gcd(denominator);numerator=numerator.divide(gcd);denominator=denominator.divide(gcd);}public Rational add(Rational other){return new Rational(numerator.multiply(other.denominator).add(other.numerator.multiply(denominator)),denominator.multiply(other.denominator));}}
    public record Take(int input,Item item,long weightTaken) { }
    public record Plan(Rational value,List<Take> takes){public Plan {takes=List.copyOf(takes);}}
    private record Indexed(int input,Item item) { }
    public static Plan maximize(List<Item> items,long capacity){if(capacity<0)throw new IllegalArgumentException("nonnegative capacity");List<Indexed> sorted=new ArrayList<>();for(int i=0;i<items.size();i++)sorted.add(new Indexed(i,items.get(i)));sorted.sort((a,b)->{Item x=a.item(),y=b.item();int cmp=BigInteger.valueOf(y.value()).multiply(BigInteger.valueOf(x.weight())).compareTo(BigInteger.valueOf(x.value()).multiply(BigInteger.valueOf(y.weight())));return cmp!=0?cmp:Integer.compare(a.input(),b.input());});List<Take> takes=new ArrayList<>();Rational value=new Rational(BigInteger.ZERO,BigInteger.ONE);long remaining=capacity;for(Indexed x:sorted){if(remaining==0)break;Item item=x.item();if(item.value()==0)break;long weight=Math.min(remaining,item.weight());takes.add(new Take(x.input(),item,weight));value=value.add(new Rational(BigInteger.valueOf(weight).multiply(BigInteger.valueOf(item.value())),BigInteger.valueOf(item.weight())));remaining-=weight;}return new Plan(value,takes);}
    public static void main(String[] args){System.out.println(maximize(List.of(new Item(0,10,60),new Item(1,20,100),new Item(2,30,120)),50));System.out.println(maximize(List.of(new Item(0,3,2)),1));}
}
