import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class BFS {
   static class Graph{
       private int V;
       private List<Integer>[] adj;
       public Graph(int V){
           this.V = V;
           adj = (List<Integer>[]) new ArrayList[V];
           for(int i = 0;i<V;i++){
               adj[i] = new ArrayList<>();
           }

       }
       public void addEdge(int v, int w){
           adj[v].add(w);
           adj[w].add(v);

       }
       public int V(){
           return V;
       }
       public List<Integer> adj(int v){
           return adj[v];
       }
   }
   static class Queue{
       private int N=0;
       private int front = 0;
       private int back = 0;
       private int[] q = new int[10];
       public void resize(int m){
           int[] temp = new int[m];
           for (int i = 0; i<Math.min(m,q.length);i++){
               temp[i] = q[i];
           }
           q = temp;
           front = 0;
           back = N;
       }
       public boolean isEmpty(){
           return N==0;
       }
       public void enqueue(int v){

           if (N == q.length){
                resize(N*2);
           }
           q[back] = v;
           back = (back+1) %q.length;
           N++;
       }
       public int dequeue(){
           if (isEmpty()) throw new NullPointerException("Queue is empty") ;
           int v = q[front];
           front = (front+1)%q.length;
           N--;
           if (N==q.length/4){
               resize(q.length/2);
           }
           return v;
       }
   }
   static class ConnectedComponentBFS{

       private int[] id;
       private int count;

       private int[] paths;
       private boolean[] visited;
       public ConnectedComponentBFS(Graph g) {
           paths = new int[g.V()];
           visited = new boolean[g.V()];
           id = new int[g.V()];
           for (int i = 0; i < g.V(); i++) {
               if (!visited[i]) {
                   bfs(g, i);
                   count++;
               }
           }
       }
       private void bfs(Graph g, int x){
           Queue q = new Queue();
           visited[x] = true;
           id[x]=count;
           paths[x] = -1;
           q.enqueue(x);
           while(!q.isEmpty()){
               int v = q.dequeue();
               for(int w:g.adj(v)){
                   if (!visited[w]){
                       paths[w]=v;
                       visited[w] = true;
                       id[w] = count;
                       q.enqueue(w);
                   }
               }
           }

       }
       public int count(){
           return count;
       }
       public boolean connected(int v,int w){
           return id[v] == id[w];
       }

       public List<Integer> pathTo(int v){
           if(!visited[v]) return null;
           List<Integer> path  = new ArrayList<>();
           for(int i=v; i!=-1; i=paths[i]){
               path.addFirst(i);

           }
           return path;
       }

   }

    public static void main(String[] args) {
        Graph g = new Graph(7);
        // Cụm 0: 0 - 1 - 2
        g.addEdge(0, 1);
        g.addEdge(1, 2);
        // Cụm 1: 3 - 4 - 5 - 6
        g.addEdge(3, 4);
        g.addEdge(4, 5);
        g.addEdge(3, 6);

        ConnectedComponentBFS cc = new ConnectedComponentBFS(g);
        System.out.println("So thanh phan lien thong: " + cc.count()); // 2
        System.out.println("2 va 5 co noi voi nhau khong? " + cc.connected(2, 5)); // false

        System.out.print("Duong di tu goc cum den dinh 5: ");
        for (int x : cc.pathTo(5)) {
            System.out.print(x + " "); // 3 4 5
        }
    }
}