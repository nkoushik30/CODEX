import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Unicode-scalar multiset trie. Generated without further execution checks at user request. */
public final class MapTrie {
    private static final class Node {final Map<Integer,Node> children=new HashMap<>();long passing,ending;}
    private record Visit(Node node,String word,int length) { }
    private final Node root=new Node();
    private static int[] points(String word){if(word==null)throw new IllegalArgumentException("nonnull word");for(int i=0;i<word.length();i++){char c=word.charAt(i);if(Character.isHighSurrogate(c)){if(i+1==word.length()||!Character.isLowSurrogate(word.charAt(++i)))throw new IllegalArgumentException("unpaired surrogate");}else if(Character.isLowSurrogate(c))throw new IllegalArgumentException("unpaired surrogate");}return word.codePoints().toArray();}
    private Node walk(int[] symbols){Node node=root;for(int symbol:symbols){node=node.children.get(symbol);if(node==null)return null;}return node;}
    public void insert(String word){int[] symbols=points(word);root.passing=Math.addExact(root.passing,1);Node node=root;for(int symbol:symbols){node=node.children.computeIfAbsent(symbol,key->new Node());node.passing++;}node.ending++;}
    public long wordCount(String word){Node node=walk(points(word));return node==null?0:node.ending;}
    public long prefixCount(String prefix){Node node=walk(points(prefix));return node==null?0:node.passing;}
    public boolean deleteOne(String word){int[] symbols=points(word);List<Node> path=new ArrayList<>();path.add(root);Node node=root;for(int symbol:symbols){node=node.children.get(symbol);if(node==null)return false;path.add(node);}if(node.ending==0)return false;node.ending--;for(Node part:path)part.passing--;for(int i=symbols.length-1;i>=0;i--){if(path.get(i+1).passing!=0)break;path.get(i).children.remove(symbols[i]);}return true;}
    /** Distinct suggestions in code-point lexicographic order, not Java UTF-16 String order. */
    public List<String> autocomplete(String prefix,int limit){if(limit<0)throw new IllegalArgumentException("nonnegative limit");int[] symbols=points(prefix);Node node=walk(symbols);List<String> output=new ArrayList<>();if(node==null||limit==0)return List.of();ArrayDeque<Visit> stack=new ArrayDeque<>();stack.push(new Visit(node,prefix,symbols.length));while(!stack.isEmpty()&&output.size()<limit){Visit visit=stack.pop();if(visit.node().ending>0)output.add(visit.word());List<Integer> keys=new ArrayList<>(visit.node().children.keySet());keys.sort(Collections.reverseOrder());for(int key:keys)stack.push(new Visit(visit.node().children.get(key),visit.word()+new String(Character.toChars(key)),visit.length()+1));}return List.copyOf(output);}
    public String longestWithAllPrefixes(){String best="";int length=0;ArrayDeque<Visit> stack=new ArrayDeque<>();stack.push(new Visit(root,"",0));while(!stack.isEmpty()){Visit visit=stack.pop();if(visit.length()>length){length=visit.length();best=visit.word();}List<Integer> keys=new ArrayList<>(visit.node().children.keySet());keys.sort(Collections.reverseOrder());for(int key:keys){Node child=visit.node().children.get(key);if(child.ending>0)stack.push(new Visit(child,visit.word()+new String(Character.toChars(key)),visit.length()+1));}}return best;}
    public String longestCommonPrefix(){if(root.passing==0)return "";StringBuilder prefix=new StringBuilder();Node node=root;while(node.ending==0&&node.children.size()==1){Map.Entry<Integer,Node> edge=node.children.entrySet().iterator().next();prefix.appendCodePoint(edge.getKey());node=edge.getValue();}return prefix.toString();}
    /** One segmentation into stored nonempty words; empty text has one empty segmentation. */
    public Optional<List<String>> wordBreak(String text){int[] symbols=points(text),offset=new int[symbols.length+1],parent=new int[symbols.length+1];java.util.Arrays.fill(parent,-1);parent[0]=0;for(int i=0;i<symbols.length;i++)offset[i+1]=offset[i]+Character.charCount(symbols[i]);for(int start=0;start<symbols.length;start++)if(parent[start]>=0){Node node=root;for(int end=start;end<symbols.length;end++){node=node.children.get(symbols[end]);if(node==null)break;if(node.ending>0&&parent[end+1]<0)parent[end+1]=start;}}if(parent[symbols.length]<0)return Optional.empty();List<String> words=new ArrayList<>();for(int end=symbols.length;end>0;end=parent[end])words.add(text.substring(offset[parent[end]],offset[end]));Collections.reverse(words);return Optional.of(List.copyOf(words));}
    public static void main(String[] args){MapTrie trie=new MapTrie();for(String w:List.of("a","ap","app","appl","apple","apply"))trie.insert(w);System.out.println(trie.autocomplete("app",3));System.out.println(trie.longestWithAllPrefixes());System.out.println(trie.longestCommonPrefix());MapTrie words=new MapTrie();words.insert("leet");words.insert("code");System.out.println(words.wordBreak("leetcode"));}
}
