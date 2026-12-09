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
    /** Distinct suggestions in lowercase lexicographic order, including empty word if stored. */
    public java.util.List<String> autocomplete(String prefix,int limit){
        if(limit<0)throw new IllegalArgumentException("negative limit");
        Node node=walk(prefix);java.util.List<String> result=new java.util.ArrayList<>();
        if(node!=null&&limit>0)collect(node,new StringBuilder(prefix),limit,result);
        return java.util.List.copyOf(result);
    }
    private static void collect(Node node,StringBuilder word,int limit,java.util.List<String> result){
        if(result.size()==limit)return;
        if(node.ending>0)result.add(word.toString());
        for(int edge=0;edge<26&&result.size()<limit;edge++)if(node.children[edge]!=null){
            word.append((char)('a'+edge));collect(node.children[edge],word,limit,result);word.setLength(word.length()-1);
        }
    }
    /** Dot matches exactly one lowercase character; there is no star/regex syntax. */
    public boolean matches(String pattern){
        if(pattern==null)throw new IllegalArgumentException("null pattern");
        for(int i=0;i<pattern.length();i++){
            char symbol=pattern.charAt(i);
            if(symbol!='.'&&(symbol<'a'||symbol>'z'))throw new IllegalArgumentException("invalid wildcard pattern");
        }
        return match(root,pattern,0);
    }
    private static boolean match(Node node,String pattern,int index){
        if(index==pattern.length())return node.ending>0;
        char symbol=pattern.charAt(index);
        if(symbol!='.'){
            Node next=node.children[symbol-'a'];return next!=null&&match(next,pattern,index+1);
        }
        for(Node next:node.children)if(next!=null&&match(next,pattern,index+1))return true;
        return false;
    }
    public static void main(String[] args){
        CountingTrie trie=new CountingTrie();trie.insert("cat");trie.insert("cap");trie.insert("cat");
        System.out.println(trie.prefixCount("ca"));System.out.println(trie.wordCount("cat"));
        trie.deleteOne("cat");System.out.println(trie.wordCount("cat"));
    }
}
