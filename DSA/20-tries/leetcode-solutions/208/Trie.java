import java.util.*;
/** Generated without execution checks at the user request. */
public final class Trie {
 private static final class Node {final Node[] child=new Node[26];boolean end;}
 private final Node root=new Node();
 private static void valid(String text){for(int i=0;i<text.length();i++)if(text.charAt(i)<'a'||text.charAt(i)>'z')throw new IllegalArgumentException("lowercase required");}
 private Node walk(String text){valid(text);Node node=root;for(int i=0;i<text.length();i++){node=node.child[text.charAt(i)-'a'];if(node==null)return null;}return node;}
 public void insert(String word){valid(word);Node node=root;for(int i=0;i<word.length();i++){int c=word.charAt(i)-'a';if(node.child[c]==null)node.child[c]=new Node();node=node.child[c];}node.end=true;}
 public boolean search(String word){Node node=walk(word);return node!=null&&node.end;}
 public boolean startsWith(String prefix){return walk(prefix)!=null;}
}
