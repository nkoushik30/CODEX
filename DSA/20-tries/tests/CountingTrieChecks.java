import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public final class CountingTrieChecks {
    private static int checks;
    private CountingTrieChecks() { }
    private static void equal(long actual,long expected){checks++;if(actual!=expected)throw new AssertionError(actual+" != "+expected);}
    public static void main(String[] args){
        CountingTrie trie=new CountingTrie();Map<String,Long> oracle=new HashMap<>();Random random=new Random(202617L);
        for(int operation=0;operation<3000;operation++){
            int length=random.nextInt(7);StringBuilder builder=new StringBuilder();
            for(int i=0;i<length;i++)builder.append((char)('a'+random.nextInt(3)));String word=builder.toString();
            if(random.nextBoolean()){trie.insert(word);oracle.merge(word,1L,Long::sum);}
            else{
                long count=oracle.getOrDefault(word,0L);boolean removed=trie.deleteOne(word);equal(removed?1:0,count>0?1:0);
                if(count>0)oracle.put(word,count-1);
            }
            equal(trie.wordCount(word),oracle.getOrDefault(word,0L));
            for(int i=0;i<=word.length();i++){
                String prefix=word.substring(0,i);long count=0;
                for(var entry:oracle.entrySet())if(entry.getKey().startsWith(prefix))count+=entry.getValue();
                equal(trie.prefixCount(prefix),count);
            }
        }
        long before=trie.prefixCount("");boolean rejected=false;
        try{trie.insert("abZ");}catch(IllegalArgumentException expected){rejected=true;}
        equal(rejected?1:0,1);equal(trie.prefixCount(""),before);
        CountingTrie empty=new CountingTrie();equal(empty.deleteOne("")?1:0,0);empty.insert("");equal(empty.wordCount(""),1);equal(empty.prefixCount(""),1);equal(empty.deleteOne("")?1:0,1);equal(empty.prefixCount(""),0);
        System.out.println("Counting trie assertions: "+checks+"; generated operations: 3000");
    }
}
