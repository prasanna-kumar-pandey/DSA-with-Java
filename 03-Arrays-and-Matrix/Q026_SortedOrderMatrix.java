/*
 * Problem   : Print elements in sorted order using row-column wise sorted matrix
 * Sheets    : Love Babbar 450 #41 (Matrix)
 *
 * QUESTION
 * Print all elements of an n×n matrix whose rows and columns are sorted, in sorted order.
 *
 * APPROACH
 * K-way merge of the rows: a min-heap holds (value, row, col) starting with every row's first element; pop the smallest and push its right neighbour.
 *
 * COMPLEXITY: Time O(n² log n), Space O(n)
 *
 * Run: java Q026_SortedOrderMatrix.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q026_SortedOrderMatrix {
    static List<Integer> sortedOrder(int[][] m) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((x, y) -> x[0] - y[0]);
        for (int r = 0; r < m.length; r++) pq.offer(new int[]{m[r][0], r, 0});
        List<Integer> out = new ArrayList<>();
        while (!pq.isEmpty()) {
            int[] t = pq.poll();
            out.add(t[0]);
            if (t[2] + 1 < m[t[1]].length) pq.offer(new int[]{m[t[1]][t[2] + 1], t[1], t[2] + 1});
        }
        return out;
    }

    public static void main(String[] args) {
        check(sortedOrder(new int[][]{{10, 20, 30, 40}, {15, 25, 35, 45}, {27, 29, 37, 48}, {32, 33, 39, 50}}),
              List.of(10, 15, 20, 25, 27, 29, 30, 32, 33, 35, 37, 39, 40, 45, 48, 50));
        check(sortedOrder(new int[][]{{1, 3}, {2, 4}}), List.of(1, 2, 3, 4));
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
