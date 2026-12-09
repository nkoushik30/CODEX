import java.util.Arrays;

/** Union by size or rank with iterative full path compression; fixed universe0..n-1. */
public final class DisjointSets {
    public enum Policy {SIZE,RANK}
    private final int[] parent,size,rank;
    private final Policy policy;
    private int components;
    public DisjointSets(int n,Policy policy){if(n<0||policy==null)throw new IllegalArgumentException("nonnegative size and policy required");this.policy=policy;parent=new int[n];size=new int[n];rank=new int[n];for(int i=0;i<n;i++){parent[i]=i;size[i]=1;}components=n;}
    private void vertex(int v){if(v<0||v>=parent.length)throw new IllegalArgumentException("invalid element");}
    public int find(int v){vertex(v);int root=v;while(parent[root]!=root)root=parent[root];while(parent[v]!=v){int next=parent[v];parent[v]=root;v=next;}return root;}
    public boolean connected(int a,int b){vertex(a);vertex(b);return find(a)==find(b);}
    public boolean union(int a,int b){vertex(a);vertex(b);int x=find(a),y=find(b);if(x==y)return false;boolean swap=policy==Policy.SIZE?size[x]<size[y]:rank[x]<rank[y];if(swap){int t=x;x=y;y=t;}parent[y]=x;size[x]+=size[y];if(policy==Policy.RANK&&rank[x]==rank[y])rank[x]++;components--;return true;}
    public int size(int v){return size[find(v)];}
    public int components(){return components;}
    public int[] parents(){return parent.clone();}
    public int[] ranks(){return rank.clone();}
    /** Audit represented ownership, root sizes and rank ordering; does not compress paths. */
    public boolean valid(){int[] counts=new int[parent.length];int roots=0;for(int v=0;v<parent.length;v++){int r=v,steps=0;while(parent[r]!=r){int next=parent[r];if(next<0||next>=parent.length||++steps>parent.length)return false;if(policy==Policy.RANK&&rank[next]<=rank[r])return false;r=next;}counts[r]++;}for(int v=0;v<parent.length;v++)if(parent[v]==v){roots++;if(size[v]!=counts[v])return false;}return roots==components;}
    public static void main(String[] args){DisjointSets sets=new DisjointSets(5,Policy.RANK);sets.union(0,1);sets.union(2,3);sets.union(0,2);System.out.println(sets.connected(1,3)+" "+sets.size(0)+" "+sets.components());System.out.println(Arrays.toString(sets.parents()));}
}
