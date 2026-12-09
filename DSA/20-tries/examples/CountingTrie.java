/** Multiset trie over ASCII lowercase letters; empty string is supported. */
public final class CountingTrie {
    private static final class Node {
        final Node[] children=new Node[26];
        long passing;
        long ending;
    }
    private final Node root=new Node();
    private static void validate(String word){
        if(word==null)throw new IllegalArgumentException("null word");
        for(int i=0;i<word.length();i++)if(word.charAt(i)<'a'||word.charAt(i)>'z')throw new IllegalArgumentException("requires lowercase a-z");
    }
    public void insert(String word){
        validate(word);root.passing=Math.addExact(root.passing,1);
        Node current=root;
        for(int i=0;i<word.length();i++){
            int edge=word.charAt(i)-'a';
            if(current.children[edge]==null)current.children[edge]=new Node();
            current=current.children[edge];current.passing++;
        }
        current.ending++;
    }
    private Node walk(String text){
        validate(text);Node current=root;
        for(int i=0;i<text.length();i++){current=current.children[text.charAt(i)-'a'];if(current==null)return null;}
        return current;
    }
    public long wordCount(String word){Node node=walk(word);return node==null?0:node.ending;}
    public long prefixCount(String prefix){Node node=walk(prefix);return node==null?0:node.passing;}
    public boolean contains(String word){return wordCount(word)>0;}
    public boolean startsWith(String prefix){return prefixCount(prefix)>0;}
    public boolean deleteOne(String word){
        validate(word);Node[] path=new Node[word.length()+1];path[0]=root;
        for(int i=0;i<word.length();i++){
            path[i+1]=path[i].children[word.charAt(i)-'a'];
            if(path[i+1]==null)return false;
        }
        Node terminal=path[word.length()];if(terminal.ending==0)return false;
        terminal.ending--;for(Node node:path)node.passing--;
        for(int i=word.length()-1;i>=0;i--){
            if(path[i+1].passing!=0)break;
            path[i].children[word.charAt(i)-'a']=null;
        }
        return true;
    }
    public static void main(String[] args){
        CountingTrie trie=new CountingTrie();trie.insert("cat");trie.insert("cap");trie.insert("cat");
        System.out.println(trie.prefixCount("ca"));System.out.println(trie.wordCount("cat"));
        trie.deleteOne("cat");System.out.println(trie.wordCount("cat"));
    }
}
