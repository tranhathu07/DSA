import java.util.*;
public class DFS {
    static class Graph{
        private int V;
        private List<Integer>[] adj;
        public Graph(int V){
            this.V = V;
            adj = (List<Integer>[]) new ArrayList[V];
            for(int v=0;v<V;v++){
                adj[v]  = new ArrayList<>();
            }
        }
        public void addEdge(int v, int w){
            adj[v].add(w);
            adj[w].add(v);
        }
        public Iterable<Integer> adj(int v){
            return adj[v];
        }
        public int V(){
            return V;
        }
    }
    static class Stack{
        private int[] s = new int[10];
        private int N=0;
        public void resize(int n) {
            int[] temp = new int[n];
            for(int i = 0; i<Math.min(n,s.length);i++){
                temp[i] = s[i];
            }
            s=temp;
        }
        public void push(int v){
            if(N==s.length){
                resize(N*2);
            }
            s[N++] = v;

        }
        public int pop(){
            int ans = s[--N];
            if (N > 0 && N == s.length / 4) {
                resize(s.length / 2);
            }
            return ans;
        }
        public boolean isEmpty(){
            return N==0;
        }
    }
    static class ConnectedComponentDFS{
        private boolean[] marked;
        private int[] id;
        private int[] edgeTo;
        private int count = 0;
        public ConnectedComponentDFS(Graph g){
            marked = new boolean[g.V()];
            id = new int[g.V()];
            edgeTo = new int[g.V()];
            for (int v = 0; v<g.V();v++){
                if (!marked[v]) {
                    dfs(g, v);
                    count++;
                }
            }
        }
        private void dfs(Graph g, int v){
            Stack s = new Stack();
            marked[v] = true;
            edgeTo[v] = -1;
            id[v] = count;
            s.push(v);
            while(!s.isEmpty()){
                int x = s.pop();
                for(int w: g.adj(x)){
                    if(!marked[w]){
                        marked[w] = true;
                        edgeTo[w] = x;
                        id[w] = count;
                        s.push(w);

                    }
                }


            }
        }
        public int count(){
            return count;

        }
        public boolean connected(int v, int w){
            return id[v] == id[w];
        }
        public int id(int v){
                return id[v];
        }
        public Iterable<Integer>  path(int v){
            if(!marked[v]) return null;
            List<Integer> path = new ArrayList<>();
            for(int x = v; x!=-1;x=edgeTo[x]){
                path.addFirst(x);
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

        ConnectedComponentDFS cc = new ConnectedComponentDFS(g);
        System.out.println("So thanh phan lien thong: " + cc.count()); // 2
        System.out.println("2 va 5 co noi voi nhau khong? " + cc.connected(2, 5)); // false

        System.out.print("Duong di tu goc cum den dinh 5: ");
        for (int x : cc.path(5)) {
            System.out.print(x + " "); // 3 4 5
        }
    }
}
