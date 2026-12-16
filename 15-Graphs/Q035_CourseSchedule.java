/*
 * Problem   : Course Schedule –I
 * Sheets    : Striver A2Z #352 (Step 15.3: Topo Sort and Problems) · Striver A2Z #353 (Step 15.3: Topo Sort and Problems) · Love Babbar 450 #344 (Graph)
 * Practice  : https://leetcode.com/problems/course-schedule/
 *
 * QUESTION
 * (I) Can all courses be finished given prerequisite pairs [course, prerequisite]? (II) Return one valid order (empty if impossible).
 *
 * APPROACH
 * Courses are vertices, prerequisite → course is an edge. Kahn's algorithm: the order is valid iff all courses are output (no cycle).
 *
 * COMPLEXITY: Time O(V + E), Space O(V + E)
 *
 * Run: java Q035_CourseSchedule.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q035_CourseSchedule {
    static int[] findOrder(int n, int[][] pre) {
        List<List<Integer>> g = new ArrayList<>();
        for (int i = 0; i < n; i++) g.add(new ArrayList<>());
        int[] indeg = new int[n];
        for (int[] p : pre) { g.get(p[1]).add(p[0]); indeg[p[0]]++; }
        Deque<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) if (indeg[i] == 0) q.offer(i);
        int[] order = new int[n];
        int k = 0;
        while (!q.isEmpty()) {
            int u = q.poll();
            order[k++] = u;
            for (int v : g.get(u)) if (--indeg[v] == 0) q.offer(v);
        }
        return k == n ? order : new int[0];
    }

    static boolean canFinish(int n, int[][] pre) { return findOrder(n, pre).length == n; }

    public static void main(String[] args) {
        check(canFinish(2, new int[][]{{1, 0}}), true);
        check(canFinish(2, new int[][]{{1, 0}, {0, 1}}), false);
        check(findOrder(4, new int[][]{{1, 0}, {2, 0}, {3, 1}, {3, 2}}), new int[]{0, 1, 2, 3});
        check(findOrder(1, new int[][]{}), new int[]{0});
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
