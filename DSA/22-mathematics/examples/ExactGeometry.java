import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;

/** Exact long-coordinate predicates and extreme-vertex convex hull; generated, not executed. */
public final class ExactGeometry {
    private ExactGeometry() { }
    public record Point(long x,long y) { }
    private static BigInteger difference(long a,long b){return BigInteger.valueOf(a).subtract(BigInteger.valueOf(b));}
    public static BigInteger cross(Point a,Point b,Point c){return difference(b.x(),a.x()).multiply(difference(c.y(),a.y())).subtract(difference(b.y(),a.y()).multiply(difference(c.x(),a.x())));}
    public static int orientation(Point a,Point b,Point c){return cross(a,b,c).signum();}
    public static BigInteger squaredDistance(Point a,Point b){BigInteger dx=difference(a.x(),b.x()),dy=difference(a.y(),b.y());return dx.multiply(dx).add(dy.multiply(dy));}
    public static boolean onSegment(Point a,Point b,Point p){return orientation(a,b,p)==0&&p.x()>=Math.min(a.x(),b.x())&&p.x()<=Math.max(a.x(),b.x())&&p.y()>=Math.min(a.y(),b.y())&&p.y()<=Math.max(a.y(),b.y());}
    public static boolean intersect(Point a,Point b,Point c,Point d){int x=orientation(a,b,c),y=orientation(a,b,d),z=orientation(c,d,a),w=orientation(c,d,b);if(x==0&&onSegment(a,b,c)||y==0&&onSegment(a,b,d)||z==0&&onSegment(c,d,a)||w==0&&onSegment(c,d,b))return true;return x*y<0&&z*w<0;}
    /** Counterclockwise extreme vertices, no repeated first vertex, interior collinear points omitted. */
    public static List<Point> hull(List<Point> input){TreeSet<Point> unique=new TreeSet<>(Comparator.comparingLong(Point::x).thenComparingLong(Point::y));unique.addAll(input);List<Point> points=new ArrayList<>(unique);if(points.size()<2)return List.copyOf(points);List<Point> lower=new ArrayList<>(),upper=new ArrayList<>();for(Point p:points){while(lower.size()>1&&orientation(lower.get(lower.size()-2),lower.get(lower.size()-1),p)<=0)lower.remove(lower.size()-1);lower.add(p);}for(int i=points.size()-1;i>=0;i--){Point p=points.get(i);while(upper.size()>1&&orientation(upper.get(upper.size()-2),upper.get(upper.size()-1),p)<=0)upper.remove(upper.size()-1);upper.add(p);}lower.remove(lower.size()-1);upper.remove(upper.size()-1);lower.addAll(upper);return List.copyOf(lower);}
    public static void main(String[] args){Point a=new Point(0,0),b=new Point(2,0),c=new Point(1,1);System.out.println(orientation(a,b,c));System.out.println(intersect(a,new Point(2,2),new Point(0,2),b));System.out.println(hull(List.of(a,b,c,new Point(1,0))));}
}
