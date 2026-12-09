import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** In-memory B+ unique int set: data only in linked leaves, right-child minimum separators. */
public final class BPlusSet {
    private static final class Node {
        private final boolean leaf;
        private final List<Integer> keys=new ArrayList<>();
        private final List<Node> children=new ArrayList<>();
        private int minimum;
        private Node next;
        private Node(boolean leaf){this.leaf=leaf;}
    }
    private final int degree;
    private Node root;
    private int size;
    public BPlusSet(int degree){if(degree<2||degree>64)throw new IllegalArgumentException("degree2..64");this.degree=degree;}
    public int size(){return size;}
    public int height(){int height=0;for(Node node=root;node!=null;node=node.leaf?null:node.children.get(0))height++;return height;}
    private static void refresh(Node node){if(node.leaf)node.minimum=node.keys.isEmpty()?0:node.keys.get(0);else{node.keys.clear();for(int i=1;i<node.children.size();i++)node.keys.add(node.children.get(i).minimum);node.minimum=node.children.get(0).minimum;}}
    private static int childIndex(Node node,int key){int low=0,high=node.keys.size();while(low<high){int middle=low+(high-low)/2;if(node.keys.get(middle)<=key)low=middle+1;else high=middle;}return low;}
    private Node findLeaf(int key){Node node=root;while(node!=null&&!node.leaf)node=node.children.get(childIndex(node,key));return node;}
    public boolean contains(int key){Node leaf=findLeaf(key);return leaf!=null&&Collections.binarySearch(leaf.keys,key)>=0;}
    /** Return new right sibling on overflow; otherwise null. */
    private Node insert(Node node,int key){
        if(node.leaf){int at=Collections.binarySearch(node.keys,key);node.keys.add(-at-1,key);refresh(node);if(node.keys.size()<=2*degree-1)return null;Node right=new Node(true);right.keys.addAll(node.keys.subList(degree,node.keys.size()));node.keys.subList(degree,node.keys.size()).clear();right.next=node.next;node.next=right;refresh(node);refresh(right);return right;}
        int index=childIndex(node,key);Node right=insert(node.children.get(index),key);if(right!=null)node.children.add(index+1,right);refresh(node);if(node.children.size()<=2*degree)return null;
        Node sibling=new Node(false);sibling.children.addAll(node.children.subList(degree,node.children.size()));node.children.subList(degree,node.children.size()).clear();refresh(node);refresh(sibling);return sibling;
    }
    public boolean add(int key){if(contains(key))return false;int nextSize=Math.incrementExact(size);if(root==null)root=new Node(true);Node right=insert(root,key);if(right!=null){Node next=new Node(false);next.children.add(root);next.children.add(right);refresh(next);root=next;}size=nextSize;return true;}
    private int occupancy(Node node){return node.leaf?node.keys.size():node.children.size();}
    private int minimumOccupancy(Node node){return node.leaf?degree-1:degree;}
    private static void merge(Node left,Node right){if(left.leaf){left.keys.addAll(right.keys);left.next=right.next;}else left.children.addAll(right.children);refresh(left);}
    private void repair(Node parent,int index){
        Node child=parent.children.get(index);if(occupancy(child)>=minimumOccupancy(child))return;
        if(index>0){Node previous=parent.children.get(index-1);if(occupancy(previous)>minimumOccupancy(previous)){if(child.leaf)child.keys.add(0,previous.keys.remove(previous.keys.size()-1));else child.children.add(0,previous.children.remove(previous.children.size()-1));refresh(previous);refresh(child);return;}}
        if(index+1<parent.children.size()){Node next=parent.children.get(index+1);if(occupancy(next)>minimumOccupancy(next)){if(child.leaf)child.keys.add(next.keys.remove(0));else child.children.add(next.children.remove(0));refresh(next);refresh(child);return;}}
        if(index>0){merge(parent.children.get(index-1),child);parent.children.remove(index);}else{merge(child,parent.children.get(index+1));parent.children.remove(index+1);}
    }
    private void delete(Node node,int key){if(node.leaf){int at=Collections.binarySearch(node.keys,key);if(at<0)throw new AssertionError("prechecked member missing");node.keys.remove(at);refresh(node);return;}int index=childIndex(node,key);delete(node.children.get(index),key);repair(node,index);refresh(node);}
    public boolean remove(int key){if(!contains(key))return false;delete(root,key);size--;if(!root.leaf&&root.children.size()==1)root=root.children.get(0);if(root.leaf&&root.keys.isEmpty())root=null;return true;}
    public List<Integer> range(int low,int high){if(low>high)return List.of();List<Integer> output=new ArrayList<>();for(Node leaf=findLeaf(low);leaf!=null;leaf=leaf.next)for(int key:leaf.keys){if(key>high)return List.copyOf(output);if(key>=low)output.add(key);}return List.copyOf(output);}
    public List<Integer> keys(){return range(Integer.MIN_VALUE,Integer.MAX_VALUE);}
    private record Check(boolean valid,int height,int count,int minimum) { }
    private Check audit(Node node,long low,long high,boolean isRoot,List<Node> leaves){
        boolean valid=true;long previous=low;for(int i=0;i<node.keys.size();i++){int key=node.keys.get(i);valid&=(i==0?key>=low:key>previous)&&key<high;previous=key;}
        if(node.leaf){valid&=node.children.isEmpty()&&node.keys.size()>=(isRoot?1:degree-1)&&node.keys.size()<=2*degree-1;leaves.add(node);int min=node.keys.isEmpty()?0:node.keys.get(0);return new Check(valid&&min==node.minimum,1,node.keys.size(),min);}
        valid&=node.children.size()>=(isRoot?2:degree)&&node.children.size()<=2*degree&&node.keys.size()==node.children.size()-1&&node.next==null;int height=0,count=0,min=0;
        for(int i=0;i<node.children.size();i++){Check child=audit(node.children.get(i),i==0?low:node.keys.get(i-1),i==node.keys.size()?high:node.keys.get(i),false,leaves);valid&=child.valid()&&(i==0||height==child.height())&&(i==0||node.keys.get(i-1)==child.minimum());if(i==0)min=child.minimum();height=child.height();count+=child.count();}
        return new Check(valid&&min==node.minimum,height+1,count,min);
    }
    public boolean valid(){if(root==null)return size==0;List<Node> leaves=new ArrayList<>();Check check=audit(root,Long.MIN_VALUE,Long.MAX_VALUE,true,leaves);boolean links=true;for(int i=0;i<leaves.size();i++)links&=leaves.get(i).next==(i+1<leaves.size()?leaves.get(i+1):null);return check.valid()&&check.count()==size&&links;}
    /** Read-only levels: internal separators, then actual leaf data. */
    public List<List<List<Integer>>> levels(){List<List<List<Integer>>> output=new ArrayList<>();java.util.ArrayDeque<Node> queue=new java.util.ArrayDeque<>();if(root!=null)queue.add(root);while(!queue.isEmpty()){int width=queue.size();List<List<Integer>> level=new ArrayList<>();for(int i=0;i<width;i++){Node node=queue.removeFirst();level.add(List.copyOf(node.keys));if(!node.leaf)queue.addAll(node.children);}output.add(List.copyOf(level));}return List.copyOf(output);}
    public static void main(String[] args){BPlusSet set=new BPlusSet(2);for(int key=1;key<=8;key++)set.add(key);System.out.println(set.levels());System.out.println(set.keys()+" height="+set.height()+" range3..6="+set.range(3,6));for(int key:new int[]{1,4,8})set.remove(key);System.out.println(set.levels());System.out.println(set.keys()+" valid="+set.valid());}
}
