package MST;
import java.util.*;
import java.util.LinkedList;

class Edge{
    private int v;
    private int w;
    private double weight;
    public Edge(int v, int w,double weight){
        this.v = v;
        this.w = w;
        this.weight = weight;
    }
    public int other(int k){
        if(k == v) return w;
        else if (k == w) return v;
        else throw new IllegalArgumentException("Đỉnh không hợp lệ");
    }

    public int either(){
        return v;
    }
    public double getWeight(){
        return weight;
    }
    @Override
    public String toString() {
        return String.format("%d - %d (%.2f)", v, w, weight);
    }

}

class Minpq implements Iterable<Edge>{
    private int initcapacity;
    private Comparator<Edge> comparator;
    private int N = 0;
    private Edge[] keys;
    public Minpq(int initcapacity) {
        this.initcapacity = initcapacity;
        this.keys = new Edge[initcapacity];
    }
    public Minpq(int initcapacity,Comparator<Edge> comparator){
        this.keys = new Edge[initcapacity];
        this.initcapacity=initcapacity;
        this.comparator = comparator;
    }
    public boolean isEmpty(){
        return N == 0;
    }
    public int size(){
        return N;
    }
    public void insert(Edge e){
        if(N==keys.length-1) resize(Math.max(2,keys.length*2));
        keys[++N] = e;
        swim(N);
    }
    public Edge delMin(){
        Edge min = keys[1];
        exch(1,N);
        keys[N--]=null;
        sink(1);
        if(N > 0 &&N==(keys.length-1)/4) resize(keys.length/2);
        return min;
    }
    @Override
    public Iterator<Edge> iterator() {return new HeapIterator();}
    private class HeapIterator implements Iterator<Edge>{
        private Minpq copy;
        public HeapIterator(){
            if (comparator == null){
                copy = new Minpq(size()+1);
            }
            else{
                copy = new Minpq(size()+1,comparator);
            }
            for(int i = 1;i<=N;i++){
                copy.insert(keys[i]);
            }
        }
        @Override
        public boolean hasNext(){ return !copy.isEmpty();}

        @Override
        public Edge next(){
            if(!hasNext()){
                throw new NoSuchElementException("PQ is null");
            }
            return copy.delMin();
        }
        @Override
        public void remove(){
            throw new UnsupportedOperationException("PQ not supported");
        }
    }
    @Override
    public String toString(){
        StringBuilder s = new StringBuilder("[");
        for (int i = 1; i <= N; i++) {
            s.append(keys[i]).append(", ");
        }
        if(N>0) s.setLength(s.length() - 2);
        s.append("]");
        return s.toString();
    }
    private boolean more(int i, int j) {
        if (comparator != null) {
            return comparator.compare(keys[i], keys[j]) > 0;
        }
        // Nếu không truyền comparator thì so sánh trực tiếp weight
        return keys[i].getWeight() > keys[j].getWeight();
    }
    private void resize(int n){
        Edge[] temp = new Edge[n];
        for(int i = 0; i<Math.min(keys.length,n); i++){
            temp[i] = keys[i];
        }
        keys = temp;
    }
    private void exch(int i , int j){
        Edge temp = keys[i];
        keys[i] = keys[j];
        keys[j] = temp;
    }
    private void swim(int i){
        while(i>1 && more(i/2,i)){
            exch(i,i/2);
            i/=2;
        }
    }
    private void sink(int i){
        while(2*i<=N){
            int j = 2*i;
            if(j<N && more(j,j+1)) j++;
            if(!more(i,j)) break;
            exch(i,j);
            i=j;
        }
    }

}
class Graph{
    private int V;
    List<Edge>[] adj;


    public Graph(int V){
        this.V = V;
        adj = (List<Edge>[]) new ArrayList[V];

        for(int i = 0;i<V;i++){
            adj[i] = new ArrayList<>();
        }
    }
    public void addEdge(int v, int w, double weight) {
        Edge e = new Edge(v, w, weight);
        adj[v].add(e);
        adj[w].add(e);
    }
    public int V(){
        return V;
    }
    public List<Edge> adj(int v){
        return adj[v];
    }
}
public class LazyPrim {
    private boolean[] marked;
    private Minpq pq;
    private LinkedList<Edge> mst;
    public LazyPrim(Graph g){
        pq = new Minpq(g.V());
        mst = new LinkedList<>();
        marked = new boolean[g.V()];
        visit(g,0);
        while(pq.size()>0 && mst.size()<g.V() - 1){
            Edge e = pq.delMin();
            int v = e.either(); int w = e.other(v);
            if(marked[v] && marked[w]) continue;
            mst.add(e);
            if(!marked[v]) visit(g,v);
            if(!marked[w]) visit(g,w);
        }
    }
    public LinkedList<Edge> mst(){
        return mst;
    }
    private void visit(Graph g, int v){
        marked[v] = true;
        for(Edge e:g.adj(v)){
            if(!marked[e.other(v)]){
                pq.insert(e);
            }
        }
    }

    public static void main(String[] args) {
        // 1. Tạo đồ thị gồm 8 đỉnh (0 đến 7) - ví dụ kinh điển trong sách Sedgewick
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

        // 2. Chạy thuật toán LazyPrim
        LazyPrim prim = new LazyPrim(g);

        // 3. In ra các cạnh của MST và tính tổng trọng số
        double totalWeight = 0.0;
        System.out.println("Cac canh trong Cay khung nho nhat (MST):");
        for (Edge e : prim.mst()) {
            System.out.println(e);
            totalWeight += e.getWeight();
        }
        System.out.printf("Tong trong so MST: %.2f\n", totalWeight);
    }
}
