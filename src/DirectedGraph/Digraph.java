import java.util.*;

public class Digraph {
    private int V;
    private int E;
    private List<Integer>[] adj;
    public Digraph(int V){
        this.V = V;
        adj = (List<Integer>[]) new ArrayList[V];
        for(int i = 0;i<V;i++){
            adj[i] = new ArrayList<>();
        }
    }
    public Digraph(Scanner in){
        this.V = in.nextInt();
        int E = in.nextInt();
        for(int i = 0;i<E;i++){
            int v = in.nextInt();
            int w = in.nextInt();
            addEdge(v,w);
        }
    }
    public void addEdge(int v, int w){
        adj[v].add(w);
    }
    public int V(){
        return V;

    }
    public List<Integer> adj(int v){
        return adj[v];
    }
    @Override
    public String toString(){
        StringBuilder s = new StringBuilder();
        s.append(V + " vertices, "+ E + " edges\n");
        for(int v = 0 ;v<V;v++){
            s.append(v+": ");
            for(int w : adj[v]){
                s.append(w+ " ");
            }
            s.append('\n');
        }
        return s.toString();
    }
}
