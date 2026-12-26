import java.lang.reflect.Field;
import java.util.*;

class Graph{
    private int V;
    private List<Integer>[] adj;

    public Graph(int V){
        this.V = V;
        adj = (List<Integer>[]) new ArrayList[V];
        for(int i = 0; i<V;i++){
            adj[i] = new ArrayList<>();
        }
    }
    public int V(){
        return V;
    }
    public void addEdge(int v, int w){
        adj[v].add(w);
        adj[w].add(v);
    }
    public List<Integer> adj(int v){
        return adj[v];
    }
}
public class DFS_Recur {
    private boolean[] marked;
    private int[] edgeTo;
    private int s;

    public DFS_Recur(Graph G, int s) {
        if(s<0 ||s>=G.V()){
            throw new IllegalArgumentException();
        }
        marked = new boolean[G.V()];
        edgeTo= new int[G.V()];
        dfs_re(G,s);
    }

    private void dfs_re(Graph G, int v) {
        marked[v] = true;
        for (int w : G.adj(v)) {
            if (!marked[w]) {
                dfs_re(G, w);
                edgeTo[w] = v;
            }
        }
    }
    public static void main(String[] args) {
        runCase("Test 1: 1 đỉnh, 0 cạnh",
                1, new int[][]{}, 0,
                new boolean[]{true},
                new int[]{-1});

        runCase("Test 2: Đồ thị đường thẳng",
                4, new int[][]{{0, 1}, {1, 2}, {2, 3}}, 0,
                new boolean[]{true, true, true, true},
                new int[]{-1, 0, 1, 2});

        runCase("Test 3: Đồ thị tam giác",
                3, new int[][]{{0, 1}, {0, 2}, {1, 2}}, 0,
                new boolean[]{true, true, true},
                new int[]{-1, 0, 0});

        runCase("Test 4: Vòng 4 đỉnh có đường tắt",
                4, new int[][]{{0, 1}, {0, 2}, {1, 3}, {3, 2}}, 0,
                new boolean[]{true, true, true, true},
                new int[]{-1, 0, 0, 1});

        runCase("Test 5: Hai nhánh độ dài khác nhau",
                6, new int[][]{{0, 1}, {1, 2}, {2, 3}, {0, 4}, {4, 3}, {3, 5}}, 0,
                new boolean[]{true, true, true, true, true, true},
                new int[]{-1, 0, 1, 4, 0, 3});

        runCase("Test 6: Đỉnh bắt đầu s khác 0",
                5, new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 4}, {1, 4}}, 2,
                new boolean[]{true, true, true, true, true},
                new int[]{1, 2, -1, 2, 1});

        runCase("Test 7: Đồ thị không liên thông",
                5, new int[][]{{0, 1}, {1, 2}, {3, 4}}, 0,
                new boolean[]{true, true, true, false, false},
                new int[]{-1, 0, 1, -1, -1});

        runCase("Test 8: Khuyên và cạnh song song",
                3, new int[][]{{0, 0}, {0, 1}, {0, 1}, {1, 2}}, 0,
                new boolean[]{true, true, true},
                new int[]{-1, 0, 1});

        runLargePathTest("Test 9: Đường thẳng lớn (V = 20000)", 20000, 0);

        runInvalidCase("Test 10: Đồ thị rỗng (V = 0, s = 0)", 0, 0);
        runInvalidCase("Test 11: Đỉnh s âm (V = 3, s = -1)", 3, -1);
        runInvalidCase("Test 12: Đỉnh s >= V (V = 3, s = 3)", 3, 3);
    }

    private static void runCase(String name, int V, int[][] edges, int s,
                                boolean[] expectedMarked, int[] expectedEdgeTo) {
        try {
            Graph g = new Graph(V);
            for (int[] e : edges) {
                g.addEdge(e[0], e[1]);
            }
            DFS_Recur bfs = new DFS_Recur(g, s);

            boolean[] marked = (boolean[]) getField(bfs, "marked");
            int[] edgeTo = (int[]) getField(bfs, "edgeTo");
            int actualS = (Integer) getField(bfs, "s");

            boolean ok = true;
            StringBuilder msg = new StringBuilder();

            if (actualS != s) {
                ok = false;
                msg.append(" | s=").append(actualS).append(" (kỳ vọng ").append(s).append(")");
            }
            if (marked == null || !Arrays.equals(marked, expectedMarked)) {
                ok = false;
                msg.append(" | marked=").append(Arrays.toString(marked))
                        .append(" (kỳ vọng ").append(Arrays.toString(expectedMarked)).append(")");
            }
            if (edgeTo == null || edgeTo.length != V) {
                ok = false;
                msg.append(" | edgeTo=").append(Arrays.toString(edgeTo));
            } else {
                for (int v = 0; v < V; v++) {
                    if (expectedEdgeTo[v] != -1 && edgeTo[v] != expectedEdgeTo[v]) {
                        ok = false;
                        msg.append(" | edgeTo[").append(v).append("]=").append(edgeTo[v])
                                .append(" (kỳ vọng ").append(expectedEdgeTo[v]).append(")");
                    }
                }
            }

            System.out.println((ok ? "[PASS] " : "[FAIL] ") + name + msg);
        } catch (Throwable t) {
            System.out.println("[ERROR] " + name + " -> " + t.getClass().getSimpleName() + ": " + t.getMessage());
        }
    }

    private static void runLargePathTest(String name, int V, int s) {
        try {
            Graph g = new Graph(V);
            for (int i = 0; i < V - 1; i++) {
                g.addEdge(i, i + 1);
            }
            DFS_Recur bfs = new DFS_Recur(g, s);
            boolean[] marked = (boolean[]) getField(bfs, "marked");
            int[] edgeTo = (int[]) getField(bfs, "edgeTo");

            boolean ok = marked != null && edgeTo != null && marked.length == V && edgeTo.length == V;
            if (ok) {
                for (int i = 0; i < V; i++) {
                    if (!marked[i] || (i != s && edgeTo[i] != i - 1)) {
                        ok = false;
                        break;
                    }
                }
            }
            System.out.println((ok ? "[PASS] " : "[FAIL] ") + name);
        } catch (Throwable t) {
            System.out.println("[ERROR] " + name + " -> " + t.getClass().getSimpleName() + ": " + t.getMessage());
        }
    }

    private static void runInvalidCase(String name, int V, int s) {
        try {
            Graph g = new Graph(V);
            new DFS_Recur(g, s);
            System.out.println("[FAIL] " + name + " -> không ném ngoại lệ");
        } catch (IllegalArgumentException | IndexOutOfBoundsException e) {
            System.out.println("[PASS] " + name + " -> ném " + e.getClass().getSimpleName());
        } catch (Throwable t) {
            System.out.println("[ERROR] " + name + " -> " + t.getClass().getSimpleName() + ": " + t.getMessage());
        }
    }

    private static Object getField(Object target, String fieldName) throws Exception {
        Field f = target.getClass().getDeclaredField(fieldName);
        f.setAccessible(true);
        return f.get(target);
    }
}





