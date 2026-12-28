import java.util.ArrayList;
import java.util.List;

public class LazyPrimMST {
    private boolean[] marked;
    private QueueArray<Edge> mst;
    private MinPQ<Edge> pq;
    public LazyPrimMST(EdgeWeightedGraph G){
        pq = new MinPQ<Edge>();
        mst = new QueueArray<Edge>();
        marked = new boolean[G.V()];
        visit(G,0);

        while(!pq.isEmpty() && mst.size()<G.V()-1){
            Edge e = pq.delMin();
            int v = e.either(); int w = e.other(v);
            if(marked[v] &&marked[w]) continue;
            mst.enqueue(e);
            if(!marked[v]) visit(G,v);
            if(!marked[w]) visit(G,w);
        }
    }
    private void visit(EdgeWeightedGraph G, int v){
        marked[v] = true;
        for(Edge e: G.adj(v)){
            if(!marked[e.other(v)]){
                pq.insert(e);
            }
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
