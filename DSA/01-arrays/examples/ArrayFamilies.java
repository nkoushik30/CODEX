import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.OptionalInt;

/** Additional array families. Every mutation and numeric precondition is explicit. */
public final class ArrayFamilies {
    private ArrayFamilies() { }
    /** Return an element occurring more than n/2 times, if one exists. */
    public static OptionalInt majority(int[] values){
        int candidate=0,balance=0;
        for(int value:values){if(balance==0)candidate=value;balance+=value==candidate?1:-1;}
        int count=0;for(int value:values)if(value==candidate)count++;
        return count>values.length/2?OptionalInt.of(candidate):OptionalInt.empty();
    }
    /** Misra-Gries candidates plus exact verification; output sorted for determinism. */
    public static List<Integer> frequentOverNByK(int[] values,int k){
        if(k<2)throw new IllegalArgumentException();Map<Integer,Integer> candidates=new HashMap<>();
        for(int value:values){
            if(candidates.containsKey(value))candidates.put(value,candidates.get(value)+1);
            else if(candidates.size()<k-1)candidates.put(value,1);
            else {
                var iterator=candidates.entrySet().iterator();
                while(iterator.hasNext()){var entry=iterator.next();if(entry.getValue()==1)iterator.remove();else entry.setValue(entry.getValue()-1);}
            }
        }
        candidates.replaceAll((value,count)->0);
        for(int value:values)if(candidates.containsKey(value))candidates.put(value,candidates.get(value)+1);
        List<Integer> result=new ArrayList<>();for(var entry:candidates.entrySet())if(entry.getValue()>values.length/k)result.add(entry.getKey());
        result.sort(Integer::compare);return List.copyOf(result);
    }
    /** Mutates the input by placing in-range positive values at their home indices. */
    public static int firstMissingPositive(int[] values){
        for(int i=0;i<values.length;i++)while(values[i]>0&&values[i]<=values.length&&values[values[i]-1]!=values[i])swap(values,i,values[i]-1);
        for(int i=0;i<values.length;i++)if(values[i]!=i+1)return i+1;
        return values.length+1;
    }
    /** Sorts a permutation of 1..n. Invalid duplicates may leave a partly reordered array. */
    public static void cyclicSortPermutation(int[] values){
        for(int value:values)if(value<1||value>values.length)throw new IllegalArgumentException("requires values 1..n");
        for(int i=0;i<values.length;i++)while(values[i]!=i+1){
            int home=values[i]-1;
            if(values[home]==values[i])throw new IllegalArgumentException("duplicate value");
            swap(values,i,home);
        }
    }
    /** All missing members of 1..n; arbitrary integers/duplicates are allowed, input is mutated. */
    public static List<Integer> missingInRange(int[] values){
        for(int i=0;i<values.length;i++)while(values[i]>0&&values[i]<=values.length&&values[values[i]-1]!=values[i])swap(values,i,values[i]-1);
        List<Integer> missing=new ArrayList<>();for(int i=0;i<values.length;i++)if(values[i]!=i+1)missing.add(i+1);
        return List.copyOf(missing);
    }
    /** Enumerates distinct permutations; factorial output means caller must bound input size. */
    public static List<int[]> allDistinctPermutations(int[] values){
        int[] current=values.clone();Arrays.sort(current);List<int[]> result=new ArrayList<>();
        do{result.add(current.clone());}while(nextPermutation(current));
        return List.copyOf(result);
    }
    /** Mutates into the next lexicographic permutation; false means wrapped to ascending. */
    public static boolean nextPermutation(int[] values){
        int pivot=values.length-2;while(pivot>=0&&values[pivot]>=values[pivot+1])pivot--;
        if(pivot>=0){int successor=values.length-1;while(values[successor]<=values[pivot])successor--;swap(values,pivot,successor);}
        for(int l=pivot+1,r=values.length-1;l<r;l++,r--)swap(values,l,r);
        return pivot>=0;
    }
    public record Segment(int start,int endExclusive,long sum) { }
    /** Maximum nonempty sum; ties choose shorter segment, then earliest start. */
    public static Segment maxSumSegment(int[] values){
        if(values.length==0)throw new IllegalArgumentException();
        long ending=values[0],best=ending;int start=0,bestStart=0,bestEnd=1;
        for(int i=1;i<values.length;i++){
            long extended=ending+values[i];
            if(values[i]>=extended){ending=values[i];start=i;}else ending=extended;
            int length=i+1-start,bestLength=bestEnd-bestStart;
            if(ending>best||(ending==best&&(length<bestLength||(length==bestLength&&start<bestStart)))){
                best=ending;bestStart=start;bestEnd=i+1;
            }
        }
        return new Segment(bestStart,bestEnd,best);
    }
    public static long maxProductSubarray(int[] values){
        if(values.length==0)throw new IllegalArgumentException();long maximum=values[0],minimum=values[0],best=values[0];
        for(int i=1;i<values.length;i++){
            long a=Math.multiplyExact(maximum,values[i]),b=Math.multiplyExact(minimum,values[i]);
            maximum=Math.max(values[i],Math.max(a,b));minimum=Math.min(values[i],Math.min(a,b));best=Math.max(best,maximum);
        }
        return best;
    }
    private static void validateIntervals(int[][] intervals,boolean disjoint){
        for(int i=0;i<intervals.length;i++){
            int[] interval=intervals[i];if(interval==null||interval.length!=2||interval[0]>interval[1])throw new IllegalArgumentException();
            if(disjoint&&i>0&&intervals[i-1][1]>=interval[0])throw new IllegalArgumentException("requires sorted disjoint closed intervals");
        }
    }
    public static int[][] mergeIntervals(int[][] input){
        validateIntervals(input,false);int[][] sorted=new int[input.length][];
        for(int i=0;i<input.length;i++)sorted[i]=input[i].clone();Arrays.sort(sorted,Comparator.comparingInt(a->a[0]));
        List<int[]> result=new ArrayList<>();
        for(int[] interval:sorted){
            if(result.isEmpty()||result.get(result.size()-1)[1]<interval[0])result.add(interval);
            else result.get(result.size()-1)[1]=Math.max(result.get(result.size()-1)[1],interval[1]);
        }
        return result.toArray(int[][]::new);
    }
    public static int[][] insertInterval(int[][] sortedDisjoint,int[] inserted){
        validateIntervals(sortedDisjoint,true);validateIntervals(new int[][]{inserted},false);
        List<int[]> result=new ArrayList<>();int i=0,start=inserted[0],end=inserted[1];
        while(i<sortedDisjoint.length&&sortedDisjoint[i][1]<start)result.add(sortedDisjoint[i++].clone());
        while(i<sortedDisjoint.length&&sortedDisjoint[i][0]<=end){start=Math.min(start,sortedDisjoint[i][0]);end=Math.max(end,sortedDisjoint[i][1]);i++;}
        result.add(new int[]{start,end});while(i<sortedDisjoint.length)result.add(sortedDisjoint[i++].clone());
        return result.toArray(int[][]::new);
    }
    public static int[][] intersectIntervals(int[][] a,int[][] b){
        validateIntervals(a,true);validateIntervals(b,true);List<int[]> out=new ArrayList<>();int i=0,j=0;
        while(i<a.length&&j<b.length){int start=Math.max(a[i][0],b[j][0]),end=Math.min(a[i][1],b[j][1]);
            if(start<=end)out.add(new int[]{start,end});if(a[i][1]<b[j][1])i++;else j++;
        }return out.toArray(int[][]::new);
    }
    public static long trappedWater(int[] heights){
        for(int height:heights)if(height<0)throw new IllegalArgumentException("negative height");
        int left=0,right=heights.length-1,leftMax=0,rightMax=0;long water=0;
        while(left<=right){
            if(leftMax<=rightMax){leftMax=Math.max(leftMax,heights[left]);water+=(long)leftMax-heights[left++];}
            else {rightMax=Math.max(rightMax,heights[right]);water+=(long)rightMax-heights[right--];}
        }return water;
    }
    public static long trappedWaterPrefix(int[] heights){
        int n=heights.length;if(n==0)return 0;int[] left=new int[n],right=new int[n];
        for(int i=0;i<n;i++){
            if(heights[i]<0)throw new IllegalArgumentException("negative height");
            left[i]=i==0?heights[i]:Math.max(left[i-1],heights[i]);
        }
        for(int i=n-1;i>=0;i--)right[i]=i==n-1?heights[i]:Math.max(right[i+1],heights[i]);
        long water=0;for(int i=0;i<n;i++)water+=(long)Math.min(left[i],right[i])-heights[i];return water;
    }
    private static int columns(int[][] matrix){
        if(matrix.length==0)return 0;if(matrix[0]==null)throw new IllegalArgumentException();int columns=matrix[0].length;
        for(int[] row:matrix)if(row==null||row.length!=columns)throw new IllegalArgumentException("ragged matrix");return columns;
    }
    public record Cell(int row,int column) { }
    @FunctionalInterface
    private interface CellVisitor { void accept(int row,int column); }
    private static void visitSpiral(int rows,int cols,CellVisitor visitor){
        int top=0,bottom=rows-1,left=0,right=cols-1;
        while(top<=bottom&&left<=right){
            for(int c=left;c<=right;c++)visitor.accept(top,c);top++;
            for(int r=top;r<=bottom;r++)visitor.accept(r,right);right--;
            if(top<=bottom){for(int c=right;c>=left;c--)visitor.accept(bottom,c);bottom--;}
            if(left<=right){for(int r=bottom;r>=top;r--)visitor.accept(r,left);left++;}
        }
    }
    public static List<Integer> spiral(int[][] matrix){
        int cols=columns(matrix);List<Integer> result=new ArrayList<>();
        visitSpiral(matrix.length,cols,(row,column)->result.add(matrix[row][column]));return result;
    }
    public static List<Cell> spiralCoordinates(int rows,int cols){
        if(rows<0||cols<0)throw new IllegalArgumentException();List<Cell> result=new ArrayList<>();
        visitSpiral(rows,cols,(row,column)->result.add(new Cell(row,column)));return List.copyOf(result);
    }
    public static void rotateClockwise(int[][] matrix){
        int n=matrix.length;if(columns(matrix)!=n)throw new IllegalArgumentException("square matrix required");
        for(int r=0;r<n;r++)for(int c=r+1;c<n;c++){int t=matrix[r][c];matrix[r][c]=matrix[c][r];matrix[c][r]=t;}
        for(int[] row:matrix)for(int l=0,r=n-1;l<r;l++,r--)swap(row,l,r);
    }
    /** Requires global row-major ascending order; order itself is a caller precondition. */
    public static boolean searchRowMajor(int[][] matrix,int target){
        int cols=columns(matrix);if(cols==0)return false;long lo=0,hi=(long)matrix.length*cols;
        while(lo<hi){long mid=lo+(hi-lo)/2;int value=matrix[(int)(mid/cols)][(int)(mid%cols)];if(value<target)lo=mid+1;else hi=mid;}
        return lo<(long)matrix.length*cols&&matrix[(int)(lo/cols)][(int)(lo%cols)]==target;
    }
    /** Requires every row and column ascending; this does not require row-major global order. */
    public static boolean searchRowsAndColumns(int[][] matrix,int target){
        int cols=columns(matrix),row=0,col=cols-1;
        while(row<matrix.length&&col>=0){
            int value=matrix[row][col];if(value==target)return true;if(value>target)col--;else row++;
        }
        return false;
    }
    public static int[][] rotateClockwiseCopy(int[][] matrix){
        int cols=columns(matrix),rows=matrix.length;int[][] result=new int[cols][rows];
        for(int r=0;r<rows;r++)for(int c=0;c<cols;c++)result[c][rows-1-r]=matrix[r][c];return result;
    }
    public static long[][] prefix2D(int[][] matrix){
        int cols=columns(matrix);long[][] prefix=new long[matrix.length+1][cols+1];
        for(int r=0;r<matrix.length;r++){long rowSum=0;for(int c=0;c<cols;c++){rowSum=Math.addExact(rowSum,matrix[r][c]);prefix[r+1][c+1]=Math.addExact(prefix[r][c+1],rowSum);}}
        return prefix;
    }
    /** Half-open rectangle [r1,r2) x [c1,c2); expects an unmodified prefix2D result. */
    public static long rectangleSum(long[][] prefix,int r1,int c1,int r2,int c2){
        if(r1<0||r2<r1||r2>=prefix.length||c1<0||c2<c1||c2>=prefix[0].length)throw new IndexOutOfBoundsException();
        return Math.addExact(Math.subtractExact(Math.subtractExact(prefix[r2][c2],prefix[r1][c2]),prefix[r2][c1]),prefix[r1][c1]);
    }
    private static void swap(int[] values,int a,int b){int temp=values[a];values[a]=values[b];values[b]=temp;}
    public static void main(String[] args){
        System.out.println(majority(new int[]{2,2,1,2}));System.out.println(frequentOverNByK(new int[]{1,2,1,3,2,1},3));
        System.out.println(firstMissingPositive(new int[]{3,4,-1,1}));int[] permutation={1,3,2};nextPermutation(permutation);System.out.println(Arrays.toString(permutation));
        System.out.println(maxProductSubarray(new int[]{-2,3,-4}));System.out.println(trappedWater(new int[]{3,0,2,0,4}));
        System.out.println(spiral(new int[][]{{1,2,3},{4,5,6},{7,8,9}}));
    }
}
