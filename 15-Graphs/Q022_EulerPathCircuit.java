/*
 * Problem   : Paths to travel each nodes using each edge(Seven Bridges)
 * Sheets    : Love Babbar 450 #367 (Graph)
 *
 * QUESTION
 * (Seven Bridges of Königsberg) Can we travel every edge of an undirected graph exactly once? Return 2 for an Euler circuit, 1 for an Euler path, 0 otherwise — and construct the walk.
 *
 * APPROACH
 * All vertices with edges must be in one connected component. 0 odd-degree vertices → circuit; exactly 2 → path (start at an odd vertex); otherwise none. Hierholzer's algorithm builds the walk: follow unused edges with a stack, appending a vertex when it has no unused edges left.
 *
 * COMPLEXITY: Time O(V + E), Space O(V + E)
 *
 * Run: java Q022_EulerPathCircuit.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q022_EulerPathCircuit {
    static int eulerType(int n, int[][] edges) {
        int[] deg = new int[n];
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
        for (int[] e : edges) { deg[e[0]]++; deg[e[1]]++; union(parent, e[0], e[1]); }
        int root = -1;
        for (int v = 0; v < n; v++) if (deg[v] > 0) { if (root == -1) root = find(parent, v); else if (find(parent, v) != root) return 0; }
        int odd = 0;
        for (int d : deg) if (d % 2 == 1) odd++;
        return odd == 0 ? 2 : odd == 2 ? 1 : 0;
    }

    static int find(int[] p, int x) { return p[x] == x ? x : (p[x] = find(p, p[x])); }
    static void union(int[] p, int a, int b) { p[find(p, a)] = find(p, b); }

    static List<Integer> eulerWalk(int n, int[][] edges) {
        List<List<int[]>> g = new ArrayList<>();
        for (int i = 0; i < n; i++) g.add(new ArrayList<>());
        for (int i = 0; i < edges.length; i++) { g.get(edges[i][0]).add(new int[]{edges[i][1], i}); g.get(edges[i][1]).add(new int[]{edges[i][0], i}); }
        int start = edges[0][0];
        for (int v = 0; v < n; v++) if (g.get(v).size() % 2 == 1) { start = v; break; }
        boolean[] used = new boolean[edges.length];
        int[] ptr = new int[n];
        Deque<Integer> st = new ArrayDeque<>(List.of(start));
        LinkedList<Integer> walk = new LinkedList<>();
        while (!st.isEmpty()) {
            int u = st.peek();
            while (ptr[u] < g.get(u).size() && used[g.get(u).get(ptr[u])[1]]) ptr[u]++;
            if (ptr[u] == g.get(u).size()) { walk.addFirst(st.pop()); continue; }
            int[] e = g.get(u).get(ptr[u]);
            used[e[1]] = true;
            st.push(e[0]);
        }
        return walk;
    }

    static boolean validWalk(List<Integer> walk, int[][] edges) {
        if (walk.size() != edges.length + 1) return false;
        Map<String, Integer> cnt = new HashMap<>();
        for (int[] e : edges) cnt.merge(Math.min(e[0], e[1]) + "-" + Math.max(e[0], e[1]), 1, Integer::sum);
        for (int i = 0; i + 1 < walk.size(); i++) {
            String k = Math.min(walk.get(i), walk.get(i + 1)) + "-" + Math.max(walk.get(i), walk.get(i + 1));
            if (cnt.merge(k, -1, Integer::sum) < 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        int[][] konigsberg = {{0, 1}, {0, 1}, {0, 2}, {0, 2}, {0, 3}, {1, 3}, {2, 3}};
        check(eulerType(4, konigsberg), 0);                       // all four land masses have odd degree
        int[][] path = {{1, 0}, {0, 2}, {2, 1}, {0, 3}, {3, 4}};
        check(eulerType(5, path), 1);
        check(validWalk(eulerWalk(5, path), path), true);
        int[][] circuit = {{1, 0}, {0, 2}, {2, 1}, {0, 3}, {3, 4}, {4, 0}};
        check(eulerType(5, circuit), 2);
        List<Integer> w = eulerWalk(5, circuit);
        check(validWalk(w, circuit) && w.get(0).equals(w.get(w.size() - 1)), true);
        System.out.println("  Euler circuit: " + w);
    }

    // ===== test helper: prints each result and stops with an error if an answer is wrong =====
    static void check(Object got, Object expected) {
        String g = show(got), e = show(expected);
        if (!g.equals(e)) throw new AssertionError("expected " + e + " but got " + g);
        System.out.println("  -> " + g + "   [OK]");
    }
    static void checkNear(double got, double expected) {
        if (Math.abs(got - expected) > 1e-6 * Math.max(1, Math.abs(expected))) throw new AssertionError("expected " + expected + " but got " + got);
        System.out.println("  -> " + got + "   [OK]");
    }
    static String show(Object o) {
        if (o == null) return "null";
        if (o instanceof int[] a) return Arrays.toString(a);
        if (o instanceof long[] a) return Arrays.toString(a);
        if (o instanceof double[] a) return Arrays.toString(a);
        if (o instanceof char[] a) return Arrays.toString(a);
        if (o instanceof boolean[] a) return Arrays.toString(a);
        if (o instanceof Object[] a) return Arrays.deepToString(a);
        return String.valueOf(o);
    }
}
