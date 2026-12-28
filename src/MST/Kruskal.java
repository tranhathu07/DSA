import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

public class Kruskal {
    private QueueArray<Edge> mst = new QueueArray<Edge>();
    private int[] parent;
    public Kruskal(EdgeWeightedGraph G){
        parent = new int[G.V()];
        for(int i = 0; i<G.V(); i++){
            parent[i] = i;
        }
        MinPQ<Edge> pq = new MinPQ<Edge>(G.edges());
        while(!pq.isEmpty() && mst.size()<G.V()-1){
            Edge e = pq.delMin();
            int v = e.either(); int w = e.other(v);
            if(find(v)!= find(w)){
                union(v,w);
                mst.enqueue(e);
            }
        }
    }
    private int find(int v){
        if(parent[v] == v){
            return v;
        }
        return parent[v] = find(parent[v]);
    }
    private void union(int v, int w){
        int rootV = find(v);
        int rootW = find(w);
        if(rootV != rootW){
            parent[rootV] = rootW;
        }
    }
    public List<Edge> edges(){
        List<Edge> lst = new ArrayList<>();
        while(!mst.isEmpty()){
            lst.add(mst.dequeue());
        }
        return lst;
    }
}
