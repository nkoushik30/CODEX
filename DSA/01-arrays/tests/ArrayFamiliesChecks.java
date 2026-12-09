import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;

public final class ArrayFamiliesChecks {
    private static int checks;
    private ArrayFamiliesChecks() { }
    private static void check(boolean ok){checks++;if(!ok)throw new AssertionError("array families "+checks);}
    private static boolean covers(int[][] intervals,int twiceX){for(int[] pair:intervals)if(2*pair[0]<=twiceX&&twiceX<=2*pair[1])return true;return false;}
    private static int[][] intervals(Random random){int[][] result=new int[random.nextInt(7)][2];for(int[] pair:result){int a=random.nextInt(11)-5,b=random.nextInt(11)-5;pair[0]=Math.min(a,b);pair[1]=Math.max(a,b);}return result;}
    private static List<Integer> spiralOracle(int[][] matrix){
        List<Integer> result=new ArrayList<>();if(matrix.length==0||matrix[0].length==0)return result;
        int rows=matrix.length,cols=matrix[0].length,r=0,c=0,dir=0;int[] dr={0,1,0,-1},dc={1,0,-1,0};boolean[][] seen=new boolean[rows][cols];
        for(int i=0;i<rows*cols;i++){
            result.add(matrix[r][c]);seen[r][c]=true;int nr=r+dr[dir],nc=c+dc[dir];
            if(nr<0||nr>=rows||nc<0||nc>=cols||seen[nr][nc]){dir=(dir+1)%4;nr=r+dr[dir];nc=c+dc[dir];}r=nr;c=nc;
        }return result;
    }
    private static void permutations(int[] values,int start,Set<List<Integer>> result){
        if(start==values.length){result.add(Arrays.stream(values).boxed().toList());return;}
        for(int i=start;i<values.length;i++){int t=values[start];values[start]=values[i];values[i]=t;permutations(values,start+1,result);t=values[start];values[start]=values[i];values[i]=t;}
    }
    public static void main(String[] args){
        Random random=new Random(102938L);
        for(int trial=0;trial<500;trial++){
            int n=random.nextInt(10);int[] values=new int[n];Map<Integer,Integer> counts=new HashMap<>();
            for(int i=0;i<n;i++){values[i]=random.nextInt(7)-3;counts.merge(values[i],1,Integer::sum);}
            var majority=ArrayFamilies.majority(values);List<Integer> expectedMajor=new ArrayList<>();for(var e:counts.entrySet())if(e.getValue()>n/2)expectedMajor.add(e.getKey());
            check(majority.isPresent()==!expectedMajor.isEmpty());if(majority.isPresent())check(majority.getAsInt()==expectedMajor.get(0));
            for(int k=2;k<=12;k++){
                List<Integer> expected=new ArrayList<>();for(var e:counts.entrySet())if(e.getValue()>n/k)expected.add(e.getKey());expected.sort(Integer::compare);
                check(ArrayFamilies.frequentOverNByK(values,k).equals(expected));
            }
            int missing=1;while(counts.containsKey(missing))missing++;check(ArrayFamilies.firstMissingPositive(values.clone())==missing);
            List<Integer> expectedMissing=new ArrayList<>();for(int i=1;i<=n;i++)if(!counts.containsKey(i))expectedMissing.add(i);
            check(ArrayFamilies.missingInRange(values.clone()).equals(expectedMissing));
            int[] permutation=new int[n];for(int i=0;i<n;i++)permutation[i]=i+1;
            for(int i=n-1;i>0;i--){int j=random.nextInt(i+1);int temp=permutation[i];permutation[i]=permutation[j];permutation[j]=temp;}
            ArrayFamilies.cyclicSortPermutation(permutation);for(int i=0;i<n;i++)check(permutation[i]==i+1);
            if(n>0){
                long best=Long.MIN_VALUE;int bestStart=0,bestEnd=0;
                for(int l=0;l<n;l++){long sum=0;for(int r=l;r<n;r++){sum+=values[r];
                    int length=r+1-l,bestLength=bestEnd-bestStart;
                    if(sum>best||(sum==best&&(length<bestLength||(length==bestLength&&l<bestStart)))){best=sum;bestStart=l;bestEnd=r+1;}
                }}
                check(ArrayFamilies.maxSumSegment(values).equals(new ArrayFamilies.Segment(bestStart,bestEnd,best)));
            }
            if(n>0){long productBest=Long.MIN_VALUE;for(int l=0;l<n;l++){long product=1;for(int r=l;r<n;r++){product*=values[r];productBest=Math.max(productBest,product);}}check(ArrayFamilies.maxProductSubarray(values)==productBest);}
            int[] heights=Arrays.stream(values).map(Math::abs).toArray();long water=0;
            for(int i=0;i<n;i++){int left=0,right=0;for(int j=0;j<=i;j++)left=Math.max(left,heights[j]);for(int j=i;j<n;j++)right=Math.max(right,heights[j]);water+=Math.min(left,right)-heights[i];}
            check(ArrayFamilies.trappedWater(heights)==water);check(ArrayFamilies.trappedWaterPrefix(heights)==water);
            int[][] a=intervals(random),b=intervals(random),merged=ArrayFamilies.mergeIntervals(a),other=ArrayFamilies.mergeIntervals(b);
            int[][] intersection=ArrayFamilies.intersectIntervals(merged,other);
            for(int x=-11;x<=11;x++){check(covers(a,x)==covers(merged,x));check(covers(intersection,x)==(covers(a,x)&&covers(b,x)));}
            for(int i=1;i<merged.length;i++)check(merged[i-1][1]<merged[i][0]);
            int[] inserted={-2,2};int[][] combined=Arrays.copyOf(merged,merged.length+1);combined[merged.length]=inserted;
            check(Arrays.deepEquals(ArrayFamilies.insertInterval(merged,inserted),ArrayFamilies.mergeIntervals(combined)));
        }
        for(int n=0;n<=6;n++){
            int[] distinct=new int[n];for(int i=0;i<n;i++)distinct[i]=i;
            Set<List<Integer>> all=new TreeSet<>((a,b)->{for(int i=0;i<a.size();i++){int cmp=Integer.compare(a.get(i),b.get(i));if(cmp!=0)return cmp;}return 0;});
            permutations(distinct,0,all);List<List<Integer>> ordered=new ArrayList<>(all);
            for(int i=0;i<ordered.size();i++){
                int[] cyclic=ordered.get(i).stream().mapToInt(value->value+1).toArray();
                ArrayFamilies.cyclicSortPermutation(cyclic);check(Arrays.equals(cyclic,java.util.stream.IntStream.rangeClosed(1,n).toArray()));
                int[] current=ordered.get(i).stream().mapToInt(Integer::intValue).toArray();boolean advanced=ArrayFamilies.nextPermutation(current);
                check(Arrays.stream(current).boxed().toList().equals(ordered.get((i+1)%ordered.size())));check(advanced==(i+1<ordered.size()));
            }
        }
        List<int[]> sequence=ArrayFamilies.allDistinctPermutations(new int[]{1,1,2});
        check(sequence.size()==3);check(Arrays.equals(sequence.get(0),new int[]{1,1,2}));check(Arrays.equals(sequence.get(1),new int[]{1,2,1}));check(Arrays.equals(sequence.get(2),new int[]{2,1,1}));
        check(ArrayFamilies.allDistinctPermutations(new int[]{}).size()==1);
        boolean rejected=false;try{ArrayFamilies.cyclicSortPermutation(new int[]{1,1});}catch(IllegalArgumentException expected){rejected=true;}check(rejected);
        int[] partialDuplicate={2,3,2};rejected=false;
        try{ArrayFamilies.cyclicSortPermutation(partialDuplicate);}catch(IllegalArgumentException expected){rejected=true;}
        check(rejected);check(Arrays.equals(partialDuplicate,new int[]{2,2,3}));
        int[] outsideDomain={2,0};rejected=false;
        try{ArrayFamilies.cyclicSortPermutation(outsideDomain);}catch(IllegalArgumentException expected){rejected=true;}
        check(rejected);check(Arrays.equals(outsideDomain,new int[]{2,0}));
        int[] duplicates={1,1,2};check(ArrayFamilies.nextPermutation(duplicates)&&Arrays.equals(duplicates,new int[]{1,2,1}));
        check(ArrayFamilies.nextPermutation(duplicates)&&Arrays.equals(duplicates,new int[]{2,1,1}));check(!ArrayFamilies.nextPermutation(duplicates)&&Arrays.equals(duplicates,new int[]{1,1,2}));
        for(int trial=0;trial<100;trial++){
            int rows=random.nextInt(6),cols=rows==0?0:random.nextInt(6);int[][] matrix=new int[rows][cols];
            for(int r=0;r<rows;r++)for(int c=0;c<cols;c++)matrix[r][c]=random.nextInt(21)-10;
            List<ArrayFamilies.Cell> positions=ArrayFamilies.spiralCoordinates(rows,cols);
            check(positions.size()==rows*cols);Set<ArrayFamilies.Cell> visitedPositions=new HashSet<>(positions);check(visitedPositions.size()==positions.size());
            List<Integer> valuesFromPositions=new ArrayList<>();for(var cell:positions){check(cell.row()>=0&&cell.row()<rows&&cell.column()>=0&&cell.column()<cols);valuesFromPositions.add(matrix[cell.row()][cell.column()]);}
            check(valuesFromPositions.equals(spiralOracle(matrix)));
            check(ArrayFamilies.spiral(matrix).equals(spiralOracle(matrix)));long[][] prefix=ArrayFamilies.prefix2D(matrix);
            for(int r1=0;r1<=rows;r1++)for(int r2=r1;r2<=rows;r2++)for(int c1=0;c1<=cols;c1++)for(int c2=c1;c2<=cols;c2++){
                long sum=0;for(int r=r1;r<r2;r++)for(int c=c1;c<c2;c++)sum+=matrix[r][c];check(ArrayFamilies.rectangleSum(prefix,r1,c1,r2,c2)==sum);
            }
            int[][] sorted=new int[rows][cols];for(int r=0;r<rows;r++)for(int c=0;c<cols;c++)sorted[r][c]=r*cols+c;
            for(int target=-1;target<=rows*cols;target++)check(ArrayFamilies.searchRowMajor(sorted,target)==(target>=0&&target<rows*cols));
            int[][] monotone=new int[rows][cols];
            for(int r=0;r<rows;r++)for(int c=0;c<cols;c++)monotone[r][c]=Math.max(r==0?0:monotone[r-1][c],c==0?0:monotone[r][c-1])+random.nextInt(3);
            for(int target=-1;target<=25;target++){
                boolean present=false;for(int[] row:monotone)for(int value:row)if(value==target)present=true;
                check(ArrayFamilies.searchRowsAndColumns(monotone,target)==present);
            }
            int[][] copyRotation=ArrayFamilies.rotateClockwiseCopy(matrix);check(copyRotation.length==cols);
            for(int r=0;r<rows;r++)for(int c=0;c<cols;c++)check(copyRotation[c][rows-1-r]==matrix[r][c]);
            int n=random.nextInt(6);int[][] square=new int[n][n],rotated=new int[n][n];
            for(int r=0;r<n;r++)for(int c=0;c<n;c++){square[r][c]=r*n+c;rotated[c][n-1-r]=r*n+c;}
            ArrayFamilies.rotateClockwise(square);check(Arrays.deepEquals(square,rotated));
        }
        check(ArrayFamilies.firstMissingPositive(new int[]{Integer.MIN_VALUE,Integer.MAX_VALUE})==1);
        check(ArrayFamilies.trappedWater(new int[]{Integer.MAX_VALUE,0,0,Integer.MAX_VALUE})==4294967294L);
        check(ArrayFamilies.maxSumSegment(new int[]{0,0,0}).equals(new ArrayFamilies.Segment(0,1,0)));
        check(ArrayFamilies.maxSumSegment(new int[]{0,1}).equals(new ArrayFamilies.Segment(1,2,1)));
        check(ArrayFamilies.maxSumSegment(new int[]{-3,-1,-1}).equals(new ArrayFamilies.Segment(1,2,-1)));
        System.out.println("Array family assertions: "+checks+"; random arrays 500, matrices 100, permutations through 6");
    }
}
