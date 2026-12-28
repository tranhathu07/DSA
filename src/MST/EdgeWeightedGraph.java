import java.util.*;

public class EdgeWeightedGraph {
    private int V;
    private List<List<Edge>> adj = new ArrayList<>();
    private int edges = 0;
    public EdgeWeightedGraph(int V){
        this.V = V;
        for(int i = 0; i<V;i++){
            adj.add(new ArrayList<>());
        }
    }
    public void addEdge(Edge e){
        int v = e.either(); int w = e.other(v);
        adj.get(v).add(e);
        adj.get(w).add(e);
        edges ++;
    }
    public List<Edge> adj(int v){
        return adj.get(v);
    }
    public int V(){
        return V;
    }
    public int edges(){
        return edges;
    }
}
