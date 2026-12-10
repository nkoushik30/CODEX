import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Compressed radix SET over raw UTF-16 units; no execution checks performed. */
public final class RadixDictionary {
    private static final class Node {boolean terminal;final Map<Character,Edge> edges=new HashMap<>();}
    private record Edge(String label,Node child) { }
    private record Step(Node parent,char first) { }
    private final Node root=new Node();private long size;
    public long size(){return size;}
    private static int common(String word,int start,String label){int length=0;while(start+length<word.length()&&length<label.length()&&word.charAt(start+length)==label.charAt(length))length++;return length;}
    public boolean add(String word){Node node=root;int at=0;while(at<word.length()){char first=word.charAt(at);Edge edge=node.edges.get(first);if(edge==null){Node leaf=new Node();leaf.terminal=true;node.edges.put(first,new Edge(word.substring(at),leaf));size++;return true;}int shared=common(word,at,edge.label());if(shared==edge.label().length()){at+=shared;node=edge.child();continue;}Node middle=new Node();String oldSuffix=edge.label().substring(shared);middle.edges.put(oldSuffix.charAt(0),new Edge(oldSuffix,edge.child()));node.edges.put(first,new Edge(edge.label().substring(0,shared),middle));at+=shared;if(at==word.length())middle.terminal=true;else{Node leaf=new Node();leaf.terminal=true;String suffix=word.substring(at);middle.edges.put(suffix.charAt(0),new Edge(suffix,leaf));}size++;return true;}if(node.terminal)return false;node.terminal=true;size++;return true;}
    public boolean contains(String word){Node node=root;int at=0;while(at<word.length()){Edge edge=node.edges.get(word.charAt(at));if(edge==null)return false;int shared=common(word,at,edge.label());if(shared!=edge.label().length())return false;at+=shared;node=edge.child();}return node.terminal;}
    public boolean hasPrefix(String prefix){if(prefix.isEmpty())return size>0;Node node=root;int at=0;while(at<prefix.length()){Edge edge=node.edges.get(prefix.charAt(at));if(edge==null)return false;int shared=common(prefix,at,edge.label());if(at+shared==prefix.length())return true;if(shared!=edge.label().length())return false;at+=shared;node=edge.child();}return true;}
    public boolean remove(String word){Node node=root;int at=0;List<Step> path=new ArrayList<>();while(at<word.length()){char first=word.charAt(at);Edge edge=node.edges.get(first);if(edge==null||common(word,at,edge.label())!=edge.label().length())return false;path.add(new Step(node,first));at+=edge.label().length();node=edge.child();}if(!node.terminal)return false;node.terminal=false;size--;for(int i=path.size()-1;i>=0;i--){Step step=path.get(i);Edge edge=step.parent().edges.get(step.first());Node child=edge.child();if(child.terminal)continue;if(child.edges.isEmpty())step.parent().edges.remove(step.first());else if(child.edges.size()==1){Edge only=child.edges.values().iterator().next();step.parent().edges.put(step.first(),new Edge(edge.label()+only.label(),only.child()));}}return true;}
    public static void main(String[] args){RadixDictionary trie=new RadixDictionary();trie.add("car");trie.add("cart");trie.add("cat");System.out.println(trie.hasPrefix("ca"));System.out.println(trie.contains("ca"));trie.remove("car");System.out.println(trie.contains("cart"));}
}
