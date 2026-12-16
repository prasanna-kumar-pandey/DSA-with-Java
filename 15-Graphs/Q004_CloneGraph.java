/*
 * Problem   : Clone a graph
 * Sheets    : Love Babbar 450 #338 (Graph)
 *
 * QUESTION
 * Return a deep copy of a connected undirected graph given a reference to one node.
 *
 * APPROACH
 * DFS/BFS with a map original → copy: create the copy the first time a node is seen, then copy its neighbour list using the map (cycles are handled because the map is filled before recursing).
 *
 * COMPLEXITY: Time O(V + E), Space O(V)
 *
 * Run: java Q004_CloneGraph.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q004_CloneGraph {
    static class Node {
        int val;
        List<Node> neighbors = new ArrayList<>();
        Node(int v) { val = v; }
    }

    static Node cloneGraph(Node node, Map<Node, Node> copies) {
        if (node == null) return null;
        if (copies.containsKey(node)) return copies.get(node);
        Node c = new Node(node.val);
        copies.put(node, c);
        for (Node nb : node.neighbors) c.neighbors.add(cloneGraph(nb, copies));
        return c;
    }

    static Map<Integer, List<Integer>> describe(Node start, Set<Node> seen) {
        Map<Integer, List<Integer>> m = new TreeMap<>();
        Deque<Node> q = new ArrayDeque<>(List.of(start));
        seen.add(start);
        while (!q.isEmpty()) {
            Node n = q.poll();
            m.put(n.val, n.neighbors.stream().map(x -> x.val).collect(Collectors.toList()));
            for (Node nb : n.neighbors) if (seen.add(nb)) q.offer(nb);
        }
        return m;
    }

    public static void main(String[] args) {
        Node[] n = new Node[5];
        for (int i = 1; i <= 4; i++) n[i] = new Node(i);
        int[][] adj = {{}, {2, 4}, {1, 3}, {2, 4}, {1, 3}};
        for (int i = 1; i <= 4; i++) for (int j : adj[i]) n[i].neighbors.add(n[j]);
        Node c = cloneGraph(n[1], new HashMap<>());
        Set<Node> origNodes = new HashSet<>(), copyNodes = Collections.newSetFromMap(new IdentityHashMap<>());
        check(describe(c, copyNodes), describe(n[1], origNodes));
        copyNodes.retainAll(origNodes);
        check(copyNodes.isEmpty(), true);                     // no node is shared with the original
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
