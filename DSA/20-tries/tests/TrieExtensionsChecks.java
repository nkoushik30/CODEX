import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.TreeSet;

public final class TrieExtensionsChecks {
    private static int checks;
    private TrieExtensionsChecks() { }
    private static void equal(Object actual,Object expected){checks++;if(!actual.equals(expected))throw new AssertionError(actual+" != "+expected);}
    private static boolean patternMatches(String word,String pattern){
        if(word.length()!=pattern.length())return false;
        for(int i=0;i<word.length();i++)if(pattern.charAt(i)!='.'&&pattern.charAt(i)!=word.charAt(i))return false;
        return true;
    }
    public static void main(String[] args){
        CountingTrie trie=new CountingTrie();TreeSet<String> words=new TreeSet<>();Random random=new Random(884466L);
        for(int i=0;i<500;i++){
            StringBuilder word=new StringBuilder();for(int j=random.nextInt(7);j>0;j--)word.append((char)('a'+random.nextInt(4)));
            String s=word.toString();trie.insert(s);words.add(s);trie.insert(s); // suggestions must remain distinct
        }
        for(int trial=0;trial<500;trial++){
            StringBuilder builder=new StringBuilder();for(int j=random.nextInt(7);j>0;j--)builder.append((char)('a'+random.nextInt(4)));
            String probe=builder.toString();String prefix=probe.substring(0,random.nextInt(probe.length()+1));int limit=random.nextInt(7);
            List<String> expected=new ArrayList<>();
            for(String word:words)if(word.startsWith(prefix)&&expected.size()<limit)expected.add(word);
            equal(trie.autocomplete(prefix,limit),expected);
            char[] pattern=probe.toCharArray();for(int j=0;j<pattern.length;j++)if(random.nextBoolean())pattern[j]='.';
            String wildcard=new String(pattern);boolean match=false;for(String word:words)if(patternMatches(word,wildcard))match=true;
            equal(trie.matches(wildcard),match);
        }
        CountingTrie sample=new CountingTrie();sample.insert("car");sample.insert("cap");sample.insert("cat");sample.insert("cat");
        equal(sample.autocomplete("ca",2),List.of("cap","car"));equal(sample.matches("c.t"),true);equal(sample.matches("c..s"),false);
        equal(sample.matches(""),false);sample.insert("");equal(sample.matches(""),true);equal(sample.autocomplete("",1),List.of(""));
        boolean bad=false;try{sample.matches("*");}catch(IllegalArgumentException expected){bad=true;}equal(bad,true);
        System.out.println("Trie extension assertions: "+checks+"; generated query pairs: 500");
    }
}
