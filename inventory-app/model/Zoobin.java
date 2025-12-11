import java.util.*;
public class Zoobin {
    static List<List<Integer>> adj = new ArrayList<>();
    static boolean[] vis;
    static void dfs(int u, List<Integer> comp) {
        vis[u] = true;
        comp.add(u);
        for (int v : adj.get(u))
            if (!vis[v]) dfs(v, comp);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int e1 = sc.nextInt();
        List<int[]> edges1 = new ArrayList<>();
        for (int i = 0; i < e1; i++) edges1.add(new int[]{sc.nextInt(), sc.nextInt()});
        int e2 = sc.nextInt();
        List<int[]> edges2 = new ArrayList<>();
        for (int i = 0; i < e2; i++) edges2.add(new int[]{sc.nextInt(), sc.nextInt()});
        int n = 0;
        for (int[] x : edges1) n = Math.max(n, Math.max(x[0], x[1]));
        for (int[] x : edges2) n = Math.max(n, Math.max(x[0], x[1]));
        for (int i = 0; i <= n; i++) adj.add(new ArrayList<>());
        for (int[] x : edges1) {
            adj.get(x[0]).add(x[1]);
            adj.get(x[1]).add(x[0]);
        }
        vis = new boolean[n + 1];
        List<List<Integer>> comps1 = new ArrayList<>();
        for (int i = 1; i <= n; i++)
            if (!vis[i]) {
                List<Integer> comp = new ArrayList<>();
                dfs(i, comp);
                comps1.add(comp);
            }
        adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) adj.add(new ArrayList<>());
        for (int[] x : edges2) {
            adj.get(x[0]).add(x[1]);
            adj.get(x[1]).add(x[0]);
        }
        vis = new boolean[n + 1];
        List<List<Integer>> comps2 = new ArrayList<>();
        for (int i = 1; i <= n; i++)
            if (!vis[i]) {
                List<Integer> comp = new ArrayList<>();
                dfs(i, comp);
                comps2.add(comp);
            }
        System.out.println(Math.max(comps1.size(), comps2.size()));
    }
}
