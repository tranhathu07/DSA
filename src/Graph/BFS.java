import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class BFS {
    static class Graph {
        private final int V;
        private List<Integer>[] adj;

        @SuppressWarnings("unchecked")
        public Graph(int V) {
            this.V = V;
            adj = (List<Integer>[]) new ArrayList[V];
            for (int v = 0; v < V; v++) {
                adj[v] = new ArrayList<>();
            }
        }

        public void addEdge(int v, int w) {
            adj[v].add(w);
            adj[w].add(v);
        }

        public Iterable<Integer> adj(int v) {
            return adj[v];
        }

        public int V() {
            return V;
        }
    }

    static class Queue<T> {
        @SuppressWarnings("unchecked")
        private T[] lst = (T[]) new Object[10];
        private int N = 0;
        private int front = 0;
        private int back = 0;

        public boolean isEmpty() {
            return N == 0;
        }

        @SuppressWarnings("unchecked")
        public void resize(int n) {
            T[] new_lst = (T[]) new Object[n];
            for (int i = 0; i < N; i++) {
                new_lst[i] = lst[(front + i) % lst.length];
            }
            lst = new_lst;
            front = 0;
            back = N;
        }

        public void enqueue(T data) {
            if (N == lst.length) {
                resize(lst.length * 2);
            }
            lst[back] = data;
            back = (back + 1) % lst.length;
            N++;
        }

        public T dequeue() {
            T item = lst[front];
            lst[front] = null;
            front = (front + 1) % lst.length;
            N--;
            if (N > 0 && N == lst.length / 4) {
                resize(lst.length / 2);
            }
            return item;
        }
    }

    static class ConnectedComponentsBFS {
        private boolean[] marked;
        private int[] id;
        private int[] edgeTo;
        private int count = 0;

        public ConnectedComponentsBFS(Graph g) {
            marked = new boolean[g.V()];
            id = new int[g.V()];
            edgeTo = new int[g.V()];
            for (int v = 0; v < g.V(); v++) {
                if (!marked[v]) {
                    bfs(g, v);
                    count++;
                }
            }
        }

        private void bfs(Graph g, int s) {
            Queue<Integer> q = new Queue<>();
            marked[s] = true;
            id[s] = count;
            edgeTo[s] = -1;
            q.enqueue(s);

            while (!q.isEmpty()) {
                int v = q.dequeue();
                for (int w : g.adj(v)) {
                    if (!marked[w]) {
                        marked[w] = true;
                        edgeTo[w] = v;
                        id[w] = count;
                        q.enqueue(w);
                    }
                }
            }
        }

        public int count() {
            return count;
        }

        public boolean connected(int v, int w) {
            return id[v] == id[w];
        }

        public int id(int v) {
            return id[v];
        }

        public Iterable<Integer> pathTo(int v) {
            if (!marked[v]) return null;
            LinkedList<Integer> path = new LinkedList<>();
            for (int x = v; x != -1; x = edgeTo[x]) {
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

        ConnectedComponentsBFS cc = new ConnectedComponentsBFS(g);
        System.out.println("So thanh phan lien thong: " + cc.count()); // 2
        System.out.println("2 va 5 co noi voi nhau khong? " + cc.connected(2, 5)); // false

        System.out.print("Duong di tu goc cum den dinh 5: ");
        for (int x : cc.pathTo(5)) {
            System.out.print(x + " "); // 3 4 5
        }
    }
}