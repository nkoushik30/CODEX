import java.util.ArrayList;
import java.util.List;

/** In-memory B-tree unique int set, minimum degree2..64. No disk-page claims. */
public final class BTreeSet {
    private static final class Node {
        private final int[] keys;
        private final Node[] children;
        private final boolean leaf;
        private int count;
        private Node(boolean leaf,int degree){this.leaf=leaf;keys=new int[2*degree-1];children=new Node[2*degree];}
    }
    private final int degree;
    private Node root;
    private int size;
    public BTreeSet(int degree){if(degree<2||degree>64)throw new IllegalArgumentException("degree2..64");this.degree=degree;}
    public int size(){return size;}
    public int height(){int height=0;for(Node node=root;node!=null;node=node.leaf?null:node.children[0])height++;return height;}
    private static int position(Node node,int key){int i=0;while(i<node.count&&node.keys[i]<key)i++;return i;}
    public boolean contains(int key){Node node=root;while(node!=null){int i=position(node,key);if(i<node.count&&node.keys[i]==key)return true;if(node.leaf)return false;node=node.children[i];}return false;}
    private void split(Node parent,int index){
        Node full=parent.children[index],next=new Node(full.leaf,degree);int middle=full.keys[degree-1];next.count=degree-1;
        for(int i=0;i<degree-1;i++)next.keys[i]=full.keys[i+degree];
        if(!full.leaf)for(int i=0;i<degree;i++){next.children[i]=full.children[i+degree];full.children[i+degree]=null;}
        full.count=degree-1;for(int i=parent.count;i>index;i--)parent.children[i+1]=parent.children[i];parent.children[index+1]=next;
        for(int i=parent.count-1;i>=index;i--)parent.keys[i+1]=parent.keys[i];parent.keys[index]=middle;parent.count++;
    }
    private void insert(Node node,int key){
        int i=node.count-1;if(node.leaf){while(i>=0&&key<node.keys[i]){node.keys[i+1]=node.keys[i];i--;}node.keys[i+1]=key;node.count++;}
        else{while(i>=0&&key<node.keys[i])i--;i++;if(node.children[i].count==2*degree-1){split(node,i);if(key>node.keys[i])i++;}insert(node.children[i],key);}
    }
    public boolean add(int key){
        if(contains(key))return false;int nextSize=Math.incrementExact(size);
        if(root==null)root=new Node(true,degree);else if(root.count==2*degree-1){Node next=new Node(false,degree);next.children[0]=root;split(next,0);root=next;}
        insert(root,key);size=nextSize;return true;
    }
    private static int minimum(Node node){while(!node.leaf)node=node.children[0];return node.keys[0];}
    private static int maximum(Node node){while(!node.leaf)node=node.children[node.count];return node.keys[node.count-1];}
    private static void merge(Node parent,int index){
        Node a=parent.children[index],b=parent.children[index+1];int before=a.count;a.keys[before]=parent.keys[index];
        for(int i=0;i<b.count;i++)a.keys[before+1+i]=b.keys[i];if(!a.leaf)for(int i=0;i<=b.count;i++)a.children[before+1+i]=b.children[i];a.count+=b.count+1;
        for(int i=index;i<parent.count-1;i++)parent.keys[i]=parent.keys[i+1];for(int i=index+1;i<parent.count;i++)parent.children[i]=parent.children[i+1];parent.children[parent.count]=null;parent.count--;
    }
    private static void borrowPrevious(Node parent,int index){
        Node child=parent.children[index],sibling=parent.children[index-1];
        for(int i=child.count;i>0;i--)child.keys[i]=child.keys[i-1];if(!child.leaf)for(int i=child.count+1;i>0;i--)child.children[i]=child.children[i-1];
        child.keys[0]=parent.keys[index-1];if(!child.leaf){child.children[0]=sibling.children[sibling.count];sibling.children[sibling.count]=null;}parent.keys[index-1]=sibling.keys[sibling.count-1];sibling.count--;child.count++;
    }
    private static void borrowNext(Node parent,int index){
        Node child=parent.children[index],sibling=parent.children[index+1];child.keys[child.count]=parent.keys[index];if(!child.leaf)child.children[child.count+1]=sibling.children[0];parent.keys[index]=sibling.keys[0];
        for(int i=0;i<sibling.count-1;i++)sibling.keys[i]=sibling.keys[i+1];if(!sibling.leaf){for(int i=0;i<sibling.count;i++)sibling.children[i]=sibling.children[i+1];sibling.children[sibling.count]=null;}child.count++;sibling.count--;
    }
    private void delete(Node node,int key){
        int index=position(node,key);
        if(index<node.count&&node.keys[index]==key){
            if(node.leaf){for(int i=index;i<node.count-1;i++)node.keys[i]=node.keys[i+1];node.count--;}
            else if(node.children[index].count>=degree){int previous=maximum(node.children[index]);node.keys[index]=previous;delete(node.children[index],previous);}
            else if(node.children[index+1].count>=degree){int next=minimum(node.children[index+1]);node.keys[index]=next;delete(node.children[index+1],next);}
            else{merge(node,index);delete(node.children[index],key);}return;
        }
        if(node.leaf)throw new AssertionError("prechecked member missing");
        if(node.children[index].count==degree-1){
            if(index>0&&node.children[index-1].count>=degree)borrowPrevious(node,index);
            else if(index<node.count&&node.children[index+1].count>=degree)borrowNext(node,index);
            else if(index<node.count)merge(node,index);else{merge(node,index-1);index--;}
        }
        delete(node.children[index],key);
    }
    public boolean remove(int key){if(!contains(key))return false;delete(root,key);size--;if(root.count==0)root=root.leaf?null:root.children[0];return true;}
    private static void collect(Node node,List<Integer> output){for(int i=0;i<node.count;i++){if(!node.leaf)collect(node.children[i],output);output.add(node.keys[i]);}if(!node.leaf)collect(node.children[node.count],output);}
    public List<Integer> keys(){List<Integer> output=new ArrayList<>(size);if(root!=null)collect(root,output);return List.copyOf(output);}
    private record Check(boolean valid,int height,int count) { }
    private Check audit(Node node,long low,long high,boolean isRoot){
        if(node==null)return new Check(false,0,0);boolean valid=node.count>=(isRoot?1:degree-1)&&node.count<=2*degree-1;long previous=low;for(int i=0;i<node.count;i++){valid&=node.keys[i]>previous&&node.keys[i]<high;previous=node.keys[i];}
        int height=0,count=node.count;
        if(node.leaf){for(Node child:node.children)valid&=child==null;return new Check(valid,1,count);}
        for(int i=0;i<=node.count;i++){Check child=audit(node.children[i],i==0?low:node.keys[i-1],i==node.count?high:node.keys[i],false);valid&=child.valid()&&(i==0||child.height()==height);height=child.height();count+=child.count();}
        for(int i=node.count+1;i<node.children.length;i++)valid&=node.children[i]==null;return new Check(valid,height+1,count);
    }
    public boolean valid(){if(root==null)return size==0;Check check=audit(root,Long.MIN_VALUE,Long.MAX_VALUE,true);return check.valid()&&check.count()==size;}
    /** Read-only node-key levels for teaching split/merge traces. */
    public List<List<List<Integer>>> levels(){List<List<List<Integer>>> output=new ArrayList<>();java.util.ArrayDeque<Node> queue=new java.util.ArrayDeque<>();if(root!=null)queue.add(root);while(!queue.isEmpty()){int width=queue.size();List<List<Integer>> level=new ArrayList<>();for(int i=0;i<width;i++){Node node=queue.removeFirst();List<Integer> keys=new ArrayList<>();for(int j=0;j<node.count;j++)keys.add(node.keys[j]);level.add(List.copyOf(keys));if(!node.leaf)for(int j=0;j<=node.count;j++)queue.addLast(node.children[j]);}output.add(List.copyOf(level));}return List.copyOf(output);}
    public static void main(String[] args){BTreeSet set=new BTreeSet(2);for(int key=1;key<=8;key++)set.add(key);System.out.println(set.levels());System.out.println(set.keys()+" height="+set.height());for(int key:new int[]{1,4,8})set.remove(key);System.out.println(set.levels());System.out.println(set.keys()+" valid="+set.valid());}
}
