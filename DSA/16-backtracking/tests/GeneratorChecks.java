import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TreeMap;

public final class GeneratorChecks {
    private static int checks;
    private static final BacktrackingGenerators.Limits LIMITS=BacktrackingGenerators.Limits.standard();
    private GeneratorChecks() { }
    private static void check(boolean condition){checks++;if(!condition)throw new AssertionError("check "+checks);}
    private static void rejects(Runnable action){boolean failed=false;try{action.run();}catch(IllegalArgumentException e){failed=true;}check(failed);}
    private static void limit(Runnable action){boolean failed=false;try{action.run();}catch(IllegalStateException e){failed=true;}check(failed);}
    private static boolean nextPermutation(int[] indices){int i=indices.length-2;while(i>=0&&indices[i]>=indices[i+1])i--;if(i<0)return false;int j=indices.length-1;while(indices[j]<=indices[i])j--;int swap=indices[i];indices[i]=indices[j];indices[j]=swap;for(int a=i+1,b=indices.length-1;a<b;a++,b--){swap=indices[a];indices[a]=indices[b];indices[b]=swap;}return true;}
    private static Set<List<Integer>> countSums(int[] values,int target,boolean reuse){Map<Integer,Integer> frequencies=new TreeMap<>();for(int value:values)frequencies.merge(value,1,Integer::sum);List<Integer> keys=new ArrayList<>(frequencies.keySet());Set<List<Integer>> output=new HashSet<>();countSums(keys,frequencies,0,target,reuse,new ArrayList<>(),output);return output;}
    private static void countSums(List<Integer> keys,Map<Integer,Integer> counts,int at,int remaining,boolean reuse,List<Integer> path,Set<List<Integer>> output){if(at==keys.size()){if(remaining==0)output.add(List.copyOf(path));return;}int value=keys.get(at),maximum=reuse?remaining/value:Math.min(counts.get(value),remaining/value),old=path.size();for(int count=0;count<=maximum;count++){countSums(keys,counts,at+1,remaining-count*value,reuse,path,output);path.add(value);}while(path.size()>old)path.remove(path.size()-1);}
    private static boolean palindrome(String s){for(int a=0,b=s.length()-1;a<b;a++,b--)if(s.charAt(a)!=s.charAt(b))return false;return true;}
    public static void main(String[] args){
        Random random=new Random(1601);
        for(int trial=0;trial<500;trial++){
            int[] values=new int[random.nextInt(11)];for(int i=0;i<values.length;i++)values[i]=random.nextInt(5)-2;int[] saved=values.clone();List<List<Integer>> positional=new ArrayList<>();Set<List<Integer>> unique=new HashSet<>();
            for(int mask=0;mask<(1<<values.length);mask++){List<Integer> path=new ArrayList<>();for(int i=0;i<values.length;i++)if((mask&(1<<(values.length-1-i)))!=0)path.add(values[i]);positional.add(List.copyOf(path));Collections.sort(path);unique.add(List.copyOf(path));}
            check(BacktrackingGenerators.subsets(values,false,LIMITS).equals(positional));List<List<Integer>> got=BacktrackingGenerators.subsets(values,true,LIMITS);check(new HashSet<>(got).equals(unique));check(got.size()==unique.size());check(Arrays.equals(values,saved));
        }
        for(int trial=0;trial<200;trial++){
            int[] values=new int[random.nextInt(8)];for(int i=0;i<values.length;i++)values[i]=random.nextInt(5)-2;int[] saved=values.clone(),indices=new int[values.length];for(int i=0;i<indices.length;i++)indices[i]=i;List<List<Integer>> expected=new ArrayList<>();do{List<Integer> permutation=new ArrayList<>();for(int index:indices)permutation.add(values[index]);expected.add(List.copyOf(permutation));}while(nextPermutation(indices));
            check(BacktrackingGenerators.permutations(values,false,LIMITS).equals(expected));List<List<Integer>> unique=BacktrackingGenerators.permutations(values,true,LIMITS);check(new HashSet<>(unique).equals(new HashSet<>(expected)));check(unique.size()==new HashSet<>(expected).size());check(Arrays.equals(values,saved));
        }
        for(int n=0;n<=10;n++)for(int k=0;k<=n+1;k++){Set<List<Integer>> expected=new HashSet<>();for(int mask=0;mask<(1<<n);mask++)if(Integer.bitCount(mask)==k){List<Integer> path=new ArrayList<>();for(int i=0;i<n;i++)if((mask&(1<<i))!=0)path.add(i+1);expected.add(List.copyOf(path));}List<List<Integer>> actual=BacktrackingGenerators.combinations(n,k,LIMITS);check(new HashSet<>(actual).equals(expected));check(actual.size()==expected.size());}
        for(int trial=0;trial<200;trial++){int[] values=new int[random.nextInt(6)];for(int i=0;i<values.length;i++)values[i]=1+random.nextInt(5);int[] saved=values.clone();for(int target=0;target<=12;target++)for(boolean reuse:new boolean[]{false,true}){Set<List<Integer>> expected=countSums(values,target,reuse);List<List<Integer>> actual=BacktrackingGenerators.combinationSums(values,target,reuse,LIMITS);check(new HashSet<>(actual).equals(expected));check(actual.size()==expected.size());}check(Arrays.equals(values,saved));}
        for(int k=0;k<=10;k++)for(int target=0;target<=50;target++){Set<List<Integer>> expected=new HashSet<>();for(int mask=0;mask<512;mask++)if(Integer.bitCount(mask)==k){List<Integer> path=new ArrayList<>();int sum=0;for(int i=0;i<9;i++)if((mask&(1<<i))!=0){path.add(i+1);sum+=i+1;}if(sum==target)expected.add(List.copyOf(path));}List<List<Integer>> actual=BacktrackingGenerators.digitSums(k,target,LIMITS);check(new HashSet<>(actual).equals(expected));check(actual.size()==expected.size());}
        for(int n=0;n<=6;n++){List<String> expected=new ArrayList<>();for(int mask=0;mask<(1<<(2*n));mask++){StringBuilder path=new StringBuilder();int balance=0;boolean valid=true;for(int i=0;i<2*n;i++){boolean open=(mask&(1<<(2*n-1-i)))==0;path.append(open?'(':')');balance+=open?1:-1;if(balance<0)valid=false;}if(valid&&balance==0)expected.add(path.toString());}check(BacktrackingGenerators.parentheses(n,LIMITS).equals(expected));}
        for(int trial=0;trial<500;trial++){int n=random.nextInt(9);StringBuilder s=new StringBuilder();for(int i=0;i<n;i++)s.append((char)('a'+random.nextInt(3)));String text=s.toString();Set<List<String>> expected=new HashSet<>();if(n==0)expected.add(List.of());else for(int mask=0;mask<(1<<(n-1));mask++){int start=0;List<String> parts=new ArrayList<>();for(int end=1;end<=n;end++)if(end==n||(mask&(1<<(end-1)))!=0){parts.add(text.substring(start,end));start=end;}if(parts.stream().allMatch(GeneratorChecks::palindrome))expected.add(List.copyOf(parts));}List<List<String>> actual=BacktrackingGenerators.palindromePartitions(text,LIMITS);check(new HashSet<>(actual).equals(expected));check(actual.size()==expected.size());}
        check(BacktrackingGenerators.subsets(new int[]{Integer.MIN_VALUE,Integer.MAX_VALUE},true,LIMITS).size()==4);check(BacktrackingGenerators.palindromePartitions("\ud83d\ude00",LIMITS).equals(List.of(List.of("\ud83d","\ude00"))));
        rejects(()->new BacktrackingGenerators.Limits(0,1,1));rejects(()->new BacktrackingGenerators.Limits(1,-1,1));rejects(()->new BacktrackingGenerators.Limits(1,1,-1));rejects(()->BacktrackingGenerators.combinations(-1,0,LIMITS));rejects(()->BacktrackingGenerators.combinationSums(new int[]{0,1},2,true,LIMITS));rejects(()->BacktrackingGenerators.combinationSums(new int[]{1},-1,false,LIMITS));rejects(()->BacktrackingGenerators.parentheses(-1,LIMITS));
        limit(()->BacktrackingGenerators.subsets(new int[]{},false,new BacktrackingGenerators.Limits(1,0,0)));limit(()->BacktrackingGenerators.permutations(new int[]{1,2},false,new BacktrackingGenerators.Limits(1,10,2)));limit(()->BacktrackingGenerators.combinations(Integer.MAX_VALUE,1,new BacktrackingGenerators.Limits(3,100,2)));limit(()->BacktrackingGenerators.combinationSums(new int[]{1},Long.MAX_VALUE,true,new BacktrackingGenerators.Limits(100,100,3)));limit(()->BacktrackingGenerators.parentheses(3,new BacktrackingGenerators.Limits(100,100,5)));
        List<List<Integer>> immutable=BacktrackingGenerators.subsets(new int[]{1},true,LIMITS);boolean outer=false,inner=false;try{immutable.add(List.of());}catch(UnsupportedOperationException e){outer=true;}try{immutable.get(1).add(2);}catch(UnsupportedOperationException e){inner=true;}check(outer&&inner);
        int[] repeats=new int[100];Arrays.fill(repeats,1);List<List<Integer>> compressed=BacktrackingGenerators.subsets(repeats,true,LIMITS);check(compressed.size()==101);check(BacktrackingGenerators.permutations(repeats,true,LIMITS).equals(List.of(Collections.nCopies(100,1))));
        System.out.println("Generator mask / index permutation / frequency-count / cut-mask / limits checks passed: "+checks);
    }
}
