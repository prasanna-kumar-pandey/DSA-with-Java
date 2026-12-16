/*
 * Problem   : Print unique rows in a given boolean matrix
 * Sheets    : Love Babbar 450 #378 (Trie)
 *
 * QUESTION
 * Print the unique rows of a boolean matrix in the order of their first appearance.
 *
 * APPROACH
 * Insert each row into a binary trie (one level per column); if the row's path ends at a node that was not a row end before, the row is new.
 *
 * COMPLEXITY: Time O(R·C), Space O(R·C)
 *
 * Run: java Q008_UniqueRowsBooleanMatrix.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q008_UniqueRowsBooleanMatrix {
    static class Node { Node[] child = new Node[2]; boolean end; }

    static List<List<Integer>> uniqueRows(int[][] m) {
        Node root = new Node();
        List<List<Integer>> res = new ArrayList<>();
        for (int[] row : m) {
            Node cur = root;
            for (int b : row) { if (cur.child[b] == null) cur.child[b] = new Node(); cur = cur.child[b]; }
            if (!cur.end) { cur.end = true; res.add(Arrays.stream(row).boxed().collect(Collectors.toList())); }
        }
        return res;
    }

    public static void main(String[] args) {
        check(uniqueRows(new int[][]{{1, 1, 0, 1}, {1, 0, 0, 1}, {1, 1, 0, 1}}), List.of(List.of(1, 1, 0, 1), List.of(1, 0, 0, 1)));
        check(uniqueRows(new int[][]{{0, 1, 0, 0, 1}, {1, 0, 1, 1, 0}, {0, 1, 0, 0, 1}, {1, 1, 1, 0, 0}}).size(), 3);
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
