import java.util.*;
public final class Solution {
public List<List<Integer>> criticalConnections(int n,List<List<Integer>> connections){List<GraphCore.Edge> edges=new ArrayList<>();for(List<Integer> pair:connections){if(pair.size()!=2)throw new IllegalArgumentException("pair required");edges.add(new GraphCore.Edge(pair.get(0),pair.get(1),1));}Cuts found=cuts(new GraphCore(n,false,edges));List<List<Integer>> result=new ArrayList<>();for(int id:found.bridgeEdges()){GraphCore.Edge edge=edges.get(id);result.add(List.of(edge.from(),edge.to()));}return List.copyOf(result);}
private static final class GraphCore {
    public record Edge(int from,int to,long weight) { }
    public record Arc(int to,int edge,long weight) { }
    private final boolean directed;
    private final List<Edge> edges;
    private final List<List<Arc>> adjacency;
    public GraphCore(int vertices,boolean directed,List<Edge> edges){if(vertices<0)throw new IllegalArgumentException("negative vertices");this.directed=directed;this.edges=List.copyOf(edges);List<List<Arc>> rows=new ArrayList<>();for(int i=0;i<vertices;i++)rows.add(new ArrayList<>());for(int id=0;id<this.edges.size();id++){Edge e=this.edges.get(id);if(e.from()<0||e.from()>=vertices||e.to()<0||e.to()>=vertices)throw new IllegalArgumentException("invalid endpoint");rows.get(e.from()).add(new Arc(e.to(),id,e.weight()));if(!directed)rows.get(e.to()).add(new Arc(e.from(),id,e.weight()));}List<List<Arc>> frozen=new ArrayList<>();for(List<Arc> row:rows)frozen.add(List.copyOf(row));adjacency=List.copyOf(frozen);}
    public int vertices(){return adjacency.size();}
    public boolean directed(){return directed;}
    public List<Edge> edges(){return edges;}
    public List<Arc> neighbors(int vertex){vertex(vertex);return adjacency.get(vertex);}
    private void vertex(int vertex){if(vertex<0||vertex>=vertices())throw new IllegalArgumentException("invalid vertex");}
    private void undirected(){if(directed)throw new IllegalArgumentException("undirected graph required");}

}

    private static final class Frame {final int vertex,parent,parentEdge;int next,children;Frame(int v,int p,int e){vertex=v;parent=p;parentEdge=e;}}
    public record Cuts(List<Integer> bridgeEdges,List<Integer> articulationVertices){public Cuts {bridgeEdges=List.copyOf(bridgeEdges);articulationVertices=List.copyOf(articulationVertices);}}
    public static Cuts cuts(GraphCore g){if(g.directed())throw new IllegalArgumentException("undirected graph required");int n=g.vertices(),time=0;int[] entered=new int[n],low=new int[n];Arrays.fill(entered,-1);boolean[] articulation=new boolean[n];List<Integer> bridges=new ArrayList<>();ArrayDeque<Frame> stack=new ArrayDeque<>();for(int root=0;root<n;root++)if(entered[root]<0){entered[root]=low[root]=time++;stack.push(new Frame(root,-1,-1));while(!stack.isEmpty()){Frame f=stack.peek();List<GraphCore.Arc> row=g.neighbors(f.vertex);if(f.next<row.size()){GraphCore.Arc a=row.get(f.next++);if(a.edge()==f.parentEdge)continue;if(entered[a.to()]<0){f.children++;entered[a.to()]=low[a.to()]=time++;stack.push(new Frame(a.to(),f.vertex,a.edge()));}else low[f.vertex]=Math.min(low[f.vertex],entered[a.to()]);continue;}stack.pop();if(f.parent<0){if(f.children>1)articulation[f.vertex]=true;}else{Frame parent=stack.peek();low[f.parent]=Math.min(low[f.parent],low[f.vertex]);if(low[f.vertex]>entered[f.parent])bridges.add(f.parentEdge);if(parent.parent>=0&&low[f.vertex]>=entered[f.parent])articulation[f.parent]=true;}}}Collections.sort(bridges);List<Integer> points=new ArrayList<>();for(int v=0;v<n;v++)if(articulation[v])points.add(v);return new Cuts(bridges,points);}
}
