package MST;
import java.util.*;
import java.util.LinkedList;

class IndexMinPQ implements Iterable<Integer>{
    private int initcapacity;
    private Comparator<Integer> comparator;
    private int N = 0;
    private double[] keys;
    private int[] pq;
    private int[] qp;
    public IndexMinPQ(int initcapacity) {
        this.initcapacity = initcapacity;
        this.keys = new double[initcapacity];
        pq = new int[initcapacity];
        qp = new int[initcapacity];
        Arrays.fill(qp, -1);
    }
    public IndexMinPQ(int initcapacity,Comparator<Integer> comparator){
        this.keys = new double[initcapacity];
        this.initcapacity=initcapacity;
        this.comparator = comparator;
        pq = new int[initcapacity];
        qp = new int[initcapacity];
        Arrays.fill(qp, -1);
    }
    public boolean isEmpty(){
        return N == 0;
    }
    public int size(){
        return N;
    }
    public boolean contains(int i) {
        return qp[i] != -1;
    }
    public void insert(int i,double key){
        N++;
        qp[i] = N;
        pq[N]=i;
        keys[i] = key;
        swim(N);
    }
    public int delMin(){
        int min = pq[1];
        exch(1,N--);
        sink(1);
        qp[min] = -1;
        if(N > 0 &&N==(keys.length-1)/4) resize(keys.length/2);
        pq[N+1] = -1;
        return min;
    }
    @Override
    public Iterator<Integer> iterator() {return new HeapIterator();}
    private class HeapIterator implements Iterator<Integer>{
        private IndexMinPQ copy;
        public HeapIterator(){
            if (comparator == null){
                copy = new IndexMinPQ(size()+1);
            }
            else{
                copy = new IndexMinPQ(size()+1,comparator);
            }
            for(int i = 1;i<=N;i++){
                copy.insert(pq[i],keys[pq[i]]);
            }
        }
        @Override
        public boolean hasNext(){ return !copy.isEmpty();}

        @Override
        public Integer next(){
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
        return keys[pq[i]]>keys[pq[j]];
    }
    private void resize(int n){
        double[] temp = new double[n];
        for(int i = 0; i<Math.min(keys.length,n); i++){
            temp[i] = keys[i];
        }
        keys = temp;
    }
    private void exch(int i , int j){
        int swap = pq[i];
        pq[i] = pq[j];
        pq[j] = swap;
        qp[pq[i]] = i;
        qp[pq[j]] = j;
    }
    public void decreaseKey(int i, double key) {
        keys[i] = key;
        swim(qp[i]);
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

public class EagerPrim {
    private Edge[] edgeTo;
    private double[] distTo;
    private boolean[] marked;
    private IndexMinPQ pq;

    public EagerPrim(Graph g){
        edgeTo = new Edge[g.V()];
        distTo = new double[g.V()];
        marked = new boolean[g.V()];
        pq = new IndexMinPQ(g.V());

        for (int v = 0; v < g.V(); v++) {
            distTo[v] = Double.POSITIVE_INFINITY;
        }
        distTo[0] = 0;
        pq.insert(0,0.0);
        while(!pq.isEmpty()){
            visit(g,pq.delMin());
        }
    }
    public Iterable<Edge> edges() {
        List<Edge> mst = new ArrayList<>();
        for (int v = 0; v < edgeTo.length; v++) {
            if (edgeTo[v] != null) mst.add(edgeTo[v]);
        }
        return mst;
    }
    private void visit(Graph g, int v){
        marked[v] = true;
        for(Edge e:g.adj(v)){
            int w = e.other(v);
            if(marked[w]) continue;

            if(e.getWeight()<distTo[w]){
                edgeTo[w] =e;
                distTo[w] =e.getWeight();
                if (pq.contains(w)) pq.decreaseKey(w, distTo[w]); // Cập nhật giá trị trong pq
                else                pq.insert(w, distTo[w]);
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

