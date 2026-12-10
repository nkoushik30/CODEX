import java.util.*;
/** Generated without execution checks at the user request. */
public final class WordDictionary {
 private static final class Node {final Node[] child=new Node[26];boolean end;}
 private final Node root=new Node();
 public void addWord(String word){for(int i=0;i<word.length();i++)if(word.charAt(i)<'a'||word.charAt(i)>'z')throw new IllegalArgumentException("lowercase required");Node node=root;for(int i=0;i<word.length();i++){int c=word.charAt(i)-'a';if(node.child[c]==null)node.child[c]=new Node();node=node.child[c];}node.end=true;}
 public boolean search(String pattern){for(int i=0;i<pattern.length();i++){char c=pattern.charAt(i);if(c!='.'&&(c<'a'||c>'z'))throw new IllegalArgumentException("dot/lowercase required");}return match(root,pattern,0);}
 private boolean match(Node node,String pattern,int at){if(at==pattern.length())return node.end;char c=pattern.charAt(at);if(c!='.'){Node next=node.child[c-'a'];return next!=null&&match(next,pattern,at+1);}for(Node next:node.child)if(next!=null&&match(next,pattern,at+1))return true;return false;}
}
