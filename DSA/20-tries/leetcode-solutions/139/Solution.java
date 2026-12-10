import java.util.*;
/** Generated without execution checks at the user request. */
public final class Solution {
public boolean wordBreak(String s,List<String> words){Dictionary dictionary=new Dictionary();for(String word:words)dictionary.insert(word);return dictionary.wordBreak(s).isPresent();}
private static final class Dictionary {
    private static final class Node {final Map<Integer,Node> children=new HashMap<>();long passing,ending;}
    private record Visit(Node node,String word,int length) { }
    private final Node root=new Node();
    private static int[] points(String word){if(word==null)throw new IllegalArgumentException("nonnull word");for(int i=0;i<word.length();i++){char c=word.charAt(i);if(Character.isHighSurrogate(c)){if(i+1==word.length()||!Character.isLowSurrogate(word.charAt(++i)))throw new IllegalArgumentException("unpaired surrogate");}else if(Character.isLowSurrogate(c))throw new IllegalArgumentException("unpaired surrogate");}return word.codePoints().toArray();}
    public void insert(String word){int[] symbols=points(word);root.passing=Math.addExact(root.passing,1);Node node=root;for(int symbol:symbols){node=node.children.computeIfAbsent(symbol,key->new Node());node.passing++;}node.ending++;}
    public Optional<List<String>> wordBreak(String text){int[] symbols=points(text),offset=new int[symbols.length+1],parent=new int[symbols.length+1];java.util.Arrays.fill(parent,-1);parent[0]=0;for(int i=0;i<symbols.length;i++)offset[i+1]=offset[i]+Character.charCount(symbols[i]);for(int start=0;start<symbols.length;start++)if(parent[start]>=0){Node node=root;for(int end=start;end<symbols.length;end++){node=node.children.get(symbols[end]);if(node==null)break;if(node.ending>0&&parent[end+1]<0)parent[end+1]=start;}}if(parent[symbols.length]<0)return Optional.empty();List<String> words=new ArrayList<>();for(int end=symbols.length;end>0;end=parent[end])words.add(text.substring(offset[parent[end]],offset[end]));Collections.reverse(words);return Optional.of(List.copyOf(words));}
}

}
