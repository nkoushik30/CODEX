import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Enumerate all results or throw on an explicit search limit; never silently truncate. */
public final class BacktrackingGenerators {
    private BacktrackingGenerators() { }
    public record Limits(long visited,int results,int depth) {
        public Limits {if(visited<=0||results<0||depth<0)throw new IllegalArgumentException("positive visited, nonnegative results/depth required");}
        public static Limits standard(){return new Limits(1_000_000,100_000,128);}
    }
    static final class Guard {
        private final Limits limits;
        private long visited;
        private int results;
        Guard(Limits limits){this.limits=limits;}
        void enter(int depth){if(depth>limits.depth()||visited==limits.visited())throw new IllegalStateException("search node/depth limit exceeded");visited++;}
        void result(){if(results==limits.results())throw new IllegalStateException("search result limit exceeded");results++;}
    }
    private static void depth(int needed,Limits limits){if(needed>limits.depth())throw new IllegalStateException("required depth exceeds limit");}
    public static List<List<Integer>> subsets(int[] values,boolean unique,Limits limits){
        depth(values.length,limits);int[] source=values.clone();if(unique)Arrays.sort(source);List<List<Integer>> output=new ArrayList<>();Guard guard=new Guard(limits);
        if(unique)uniqueSubsets(source,0,new ArrayList<>(),output,guard);else positionalSubsets(source,0,new ArrayList<>(),output,guard);return List.copyOf(output);
    }
    private static void positionalSubsets(int[] values,int at,List<Integer> path,List<List<Integer>> output,Guard guard){
        guard.enter(at);if(at==values.length){guard.result();output.add(List.copyOf(path));return;}positionalSubsets(values,at+1,path,output,guard);path.add(values[at]);try{positionalSubsets(values,at+1,path,output,guard);}finally{path.remove(path.size()-1);}
    }
    private static void uniqueSubsets(int[] values,int start,List<Integer> path,List<List<Integer>> output,Guard guard){
        guard.enter(path.size());guard.result();output.add(List.copyOf(path));for(int i=start;i<values.length;i++){if(i>start&&values[i]==values[i-1])continue;path.add(values[i]);try{uniqueSubsets(values,i+1,path,output,guard);}finally{path.remove(path.size()-1);}}
    }
    public static List<List<Integer>> permutations(int[] values,boolean unique,Limits limits){depth(values.length,limits);int[] source=values.clone();if(unique)Arrays.sort(source);List<List<Integer>> output=new ArrayList<>();permutations(source,new boolean[source.length],unique,new ArrayList<>(),output,new Guard(limits));return List.copyOf(output);}
    private static void permutations(int[] values,boolean[] used,boolean unique,List<Integer> path,List<List<Integer>> output,Guard guard){
        guard.enter(path.size());if(path.size()==values.length){guard.result();output.add(List.copyOf(path));return;}
        for(int i=0;i<values.length;i++){if(used[i]||unique&&i>0&&values[i]==values[i-1]&&!used[i-1])continue;used[i]=true;path.add(values[i]);try{permutations(values,used,unique,path,output,guard);}finally{path.remove(path.size()-1);used[i]=false;}}
    }
    public static List<List<Integer>> combinations(int n,int k,Limits limits){if(n<0||k<0)throw new IllegalArgumentException("nonnegative n/k");if(k>n)return List.of();depth(k,limits);List<List<Integer>> output=new ArrayList<>();combinations(n,k,1,new ArrayList<>(),output,new Guard(limits));return List.copyOf(output);}
    private static void combinations(int n,int k,long start,List<Integer> path,List<List<Integer>> output,Guard guard){
        guard.enter(path.size());int needed=k-path.size();if(needed==0){guard.result();output.add(List.copyOf(path));return;}long last=(long)n-needed+1;
        for(long value=start;value<=last;value++){path.add((int)value);try{combinations(n,k,value+1,path,output,guard);}finally{path.remove(path.size()-1);}}
    }
    /** Positive candidates; reuse=true unbounded, false each input occurrence at most once. */
    public static List<List<Integer>> combinationSums(int[] candidates,long target,boolean reuse,Limits limits){
        if(target<0)throw new IllegalArgumentException("negative target");for(int value:candidates)if(value<=0)throw new IllegalArgumentException("positive candidates required");int[] source=candidates.clone();Arrays.sort(source);List<List<Integer>> output=new ArrayList<>();sums(source,0,target,reuse,new ArrayList<>(),output,new Guard(limits));return List.copyOf(output);
    }
    private static void sums(int[] values,int start,long remaining,boolean reuse,List<Integer> path,List<List<Integer>> output,Guard guard){
        guard.enter(path.size());if(remaining==0){guard.result();output.add(List.copyOf(path));return;}for(int i=start;i<values.length&&values[i]<=remaining;i++){if(i>start&&values[i]==values[i-1])continue;path.add(values[i]);try{sums(values,reuse?i:i+1,remaining-values[i],reuse,path,output,guard);}finally{path.remove(path.size()-1);}}
    }
    public static List<List<Integer>> digitSums(int k,long target,Limits limits){if(k<0||target<0)throw new IllegalArgumentException("nonnegative k/target");if(k>9)return List.of();depth(k,limits);List<List<Integer>> output=new ArrayList<>();digits(k,target,1,new ArrayList<>(),output,new Guard(limits));return List.copyOf(output);}
    private static void digits(int k,long remaining,int start,List<Integer> path,List<List<Integer>> output,Guard guard){
        guard.enter(path.size());int needed=k-path.size();if(needed==0){if(remaining==0){guard.result();output.add(List.copyOf(path));}return;}if(10-start<needed)return;int minimum=needed*(2*start+needed-1)/2,maximum=needed*(19-needed)/2;if(remaining<minimum||remaining>maximum)return;
        for(int value=start;value<=9;value++){path.add(value);try{digits(k,remaining-value,value+1,path,output,guard);}finally{path.remove(path.size()-1);}}
    }
    public static List<String> parentheses(int pairs,Limits limits){if(pairs<0)throw new IllegalArgumentException("negative pairs");if(2L*pairs>limits.depth())throw new IllegalStateException("required depth exceeds limit");List<String> output=new ArrayList<>();parentheses(pairs,0,0,new StringBuilder(),output,new Guard(limits));return List.copyOf(output);}
    private static void parentheses(int pairs,int opens,int closes,StringBuilder path,List<String> output,Guard guard){
        guard.enter(path.length());if(closes==pairs){guard.result();output.add(path.toString());return;}int length=path.length();if(opens<pairs){path.append('(');try{parentheses(pairs,opens+1,closes,path,output,guard);}finally{path.setLength(length);}}if(closes<opens){path.append(')');try{parentheses(pairs,opens,closes+1,path,output,guard);}finally{path.setLength(length);}}
    }
    /** UTF-16 unit palindromes; raw units may split surrogate pairs. */
    public static List<List<String>> palindromePartitions(String text,Limits limits){depth(text.length(),limits);int n=text.length();boolean[][] palindrome=new boolean[n][n];for(int i=n-1;i>=0;i--)for(int j=i;j<n;j++)palindrome[i][j]=text.charAt(i)==text.charAt(j)&&(j-i<2||palindrome[i+1][j-1]);List<List<String>> output=new ArrayList<>();partitions(text,0,palindrome,new ArrayList<>(),output,new Guard(limits));return List.copyOf(output);}
    private static void partitions(String text,int start,boolean[][] palindrome,List<String> path,List<List<String>> output,Guard guard){
        guard.enter(path.size());if(start==text.length()){guard.result();output.add(List.copyOf(path));return;}for(int end=start;end<text.length();end++)if(palindrome[start][end]){path.add(text.substring(start,end+1));try{partitions(text,end+1,palindrome,path,output,guard);}finally{path.remove(path.size()-1);}}
    }
    public static void main(String[] args){Limits limits=Limits.standard();System.out.println(subsets(new int[]{1,2,2},true,limits));System.out.println(permutations(new int[]{1,1,2},true,limits));System.out.println(combinationSums(new int[]{2,3,6,7},7,true,limits));System.out.println(parentheses(3,limits));System.out.println(palindromePartitions("aab",limits));}
}
