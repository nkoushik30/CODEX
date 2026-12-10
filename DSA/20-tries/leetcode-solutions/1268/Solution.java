import java.util.*;
/** Generated without execution checks at the user request. */
public final class Solution {
public List<List<String>> suggestedProducts(String[] products,String searchWord){Dictionary dictionary=new Dictionary();for(String word:products)dictionary.insert(word);List<List<String>> output=new ArrayList<>();for(int i=1;i<=searchWord.length();i++)output.add(dictionary.autocomplete(searchWord.substring(0,i),3));return List.copyOf(output);}
private static final class Dictionary {
    private static final class Node {final Map<Integer,Node> children=new HashMap<>();long passing,ending;}
    private record Visit(Node node,String word,int length) { }
    private final Node root=new Node();
    private static int[] points(String word){if(word==null)throw new IllegalArgumentException("nonnull word");for(int i=0;i<word.length();i++){char c=word.charAt(i);if(Character.isHighSurrogate(c)){if(i+1==word.length()||!Character.isLowSurrogate(word.charAt(++i)))throw new IllegalArgumentException("unpaired surrogate");}else if(Character.isLowSurrogate(c))throw new IllegalArgumentException("unpaired surrogate");}return word.codePoints().toArray();}
    private Node walk(int[] symbols){Node node=root;for(int symbol:symbols){node=node.children.get(symbol);if(node==null)return null;}return node;}
    public void insert(String word){int[] symbols=points(word);root.passing=Math.addExact(root.passing,1);Node node=root;for(int symbol:symbols){node=node.children.computeIfAbsent(symbol,key->new Node());node.passing++;}node.ending++;}
    public List<String> autocomplete(String prefix,int limit){if(limit<0)throw new IllegalArgumentException("nonnegative limit");int[] symbols=points(prefix);Node node=walk(symbols);List<String> output=new ArrayList<>();if(node==null||limit==0)return List.of();ArrayDeque<Visit> stack=new ArrayDeque<>();stack.push(new Visit(node,prefix,symbols.length));while(!stack.isEmpty()&&output.size()<limit){Visit visit=stack.pop();if(visit.node().ending>0)output.add(visit.word());List<Integer> keys=new ArrayList<>(visit.node().children.keySet());keys.sort(Collections.reverseOrder());for(int key:keys)stack.push(new Visit(visit.node().children.get(key),visit.word()+new String(Character.toChars(key)),visit.length()+1));}return List.copyOf(output);}
}

}
