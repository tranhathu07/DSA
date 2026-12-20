package MST;

import edu.princeton.cs.algs4.UF;

import java.util.Iterator;
import java.util.LinkedList;

public class Kruskal {
    private LinkedList<Edge> mst = new LinkedList<>();
    public Kruskal(Graph g){
        Minpq pq = new Minpq(g.V());
        for(int v = 0; v<g.V();v++){
            for(Edge e : g.adj(v)){
                if(e.other(v)>v){
                    pq.insert(e);
                }
            }
        }
        UF uf = new UF(g.V());
        while(!pq.isEmpty() && mst.size()<g.V() - 1){
            Edge e = pq.delMin();
            int v = e.either(); int w = e.other(v);
            if(!uf.connected(v,w)){
                uf.union(v,w);
                mst.add(e);
            }
        }
    }
    public LinkedList<Edge> edges(){
        return mst;
    }
    public static void main(String[] args) {
        Graph g = new Graph(8);
        g.addEdge(4, 5, 0.35);
        g.addEdge(4, 7, 0.37);
        g.addEdge(5, 7, 0.28);
        g.addEdge(0, 7, 0.16);
        g.addEdge(1, 5, 0.32);
        g.addEdge(0, 4, 0.38);
        g.addEdge(2, 3, 0.17);
        g.addEdge(1, 7, 0.19);
        g.addEdge(0, 2, 0.26);
        g.addEdge(1, 2, 0.36);
        g.addEdge(1, 3, 0.29);
        g.addEdge(2, 7, 0.34);
        g.addEdge(6, 2, 0.40);
        g.addEdge(3, 6, 0.52);
        g.addEdge(6, 0, 0.58);
        g.addEdge(6, 4, 0.93);

        Kruskal kruskal = new Kruskal(g);

        double totalWeight = 0.0;
        System.out.println("Cac canh trong Cay khung nho nhat (Kruskal):");
        for (Edge e : kruskal.edges()) {
            System.out.println(e);
            totalWeight += e.getWeight();
        }
        System.out.printf("Tong trong so MST: %.2f\n", totalWeight);
    }
}
