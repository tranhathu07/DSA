import java.util.*;
public class DFS {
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
    static class Stack{
        private int[] s = new int[10];
        int N = 0;

        public void resize(int m){
            int[] temp = new int[m];
            for(int i = 0; i<Math.min(m,s.length);i++){
                temp[i] = s[i];
            }
            s= temp;
        }
        public void push(int v){
            if(N==s.length){
                resize(N*2);
            }
            s[N++] = v;

        }
        public boolean isEmpty(){
            return N==0;
        }
        public int pop(){
            int v = s[--N];
            if(N==s.length/4){
                resize(s.length/2);
            }
            return v;
        }
    }
    static class ConnectedComponentDFS{
        private int[] id;
        private int[] path;
        private boolean[] visited;
        private int count = 0;

        public ConnectedComponentDFS(Graph g){
            id = new int[g.V()];
            path = new int[g.V()];
            visited = new boolean[g.V()];
            for(int i = 0;i<g.V();i++){
                if(!visited[i]){
                    dfs(g,i);
                    count++;
                }
            }
        }
        private void dfs(Graph g, int x){
            Stack s = new Stack();
            visited[x]= true;
            path[x] = -1;
            id[x] = count;
            s.push(x);
            while(!s.isEmpty()){
                int v = s.pop();
                for(int w:g.adj(v)){
                    if(!visited[w]){
                        visited[w] = true;
                        id[w] = count;
                        path[w] = v;
                        s.push(w);
                    }
                }
            }
        }
        public boolean connected(int v,int w){
            return id[v] == id[w];
        }
        public int count(){
            return count;
        }
        public List<Integer>  pathTo(int v){
            if(!visited[v]) return null;
            List<Integer> p = new ArrayList<>();
            for(int x=v; x!=-1;x=path[x]){
                p.addFirst(x);
            }
            return p;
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
        for (int x : cc.pathTo(5)) {
            System.out.print(x + " "); // 3 4 5
        }
    }
}
