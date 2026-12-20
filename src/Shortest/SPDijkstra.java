
import edu.princeton.cs.algs4.*;

public class SPDijkstra {
    private DirectedEdge[] edgeTo;
    private double[] distTo;
    private IndexMinPQ<Double> queue;
    public SPDijkstra(EdgeWeightedDigraph g, int s){
        int V = g.V();
        edgeTo = new DirectedEdge[V];
        distTo = new double[V];
        queue = new IndexMinPQ<>(V);

        for (int v = 0; v < V; v++) {
            distTo[v] = Double.POSITIVE_INFINITY;
        }
        distTo[s] = 0.0;
        queue.insert(s, distTo[s]);
        while (!queue.isEmpty()){
            int w = queue.delMin();
            for(DirectedEdge e: g.adj(w)){
                relax(e);
            }
        }
    }

    private void relax(DirectedEdge e){
        int v = e.from();
        int w = e.to();
        if(distTo[w]>distTo[v] +e.weight()){
            distTo[w]= distTo[v]+e.weight();
            edgeTo[w] = e;
            if(queue.contains(w)) {
                queue.decreaseKey(w,distTo[w]);
            }
            else {
                queue.insert(w,distTo[w]);
            }
        }
    }
}
