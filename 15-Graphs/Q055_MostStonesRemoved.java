/*
 * Problem   : Most stones removed with same rows or columns
 * Sheets    : Striver A2Z #375 (Step 15.5: MinimumSpanningTree/Disjoint Set and Problems)
 * Practice  : https://leetcode.com/problems/most-stones-removed-with-same-row-or-column/
 *
 * QUESTION
 * A stone can be removed if another stone shares its row or column. Return the maximum number of stones removable.
 *
 * APPROACH
 * Stones connected through shared rows/columns form components; each component can be reduced to one stone. Union row r with column c (offset columns by 10001); answer = stones − number of components.
 *
 * COMPLEXITY: Time O(n α(n)), Space O(n)
 *
 * Run: java Q055_MostStonesRemoved.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q055_MostStonesRemoved {
    static Map<Integer, Integer> parent = new HashMap<>();
    static int find(int x) {
        parent.putIfAbsent(x, x);
        int p = parent.get(x);
        if (p != x) { p = find(p); parent.put(x, p); }
        return p;
    }

    static int removeStones(int[][] stones) {
        parent = new HashMap<>();
        for (int[] s : stones) parent.put(find(s[0]), find(s[1] + 10001));
        Set<Integer> roots = new HashSet<>();
        for (int k : parent.keySet()) roots.add(find(k));
        return stones.length - roots.size();
    }

    public static void main(String[] args) {
        check(removeStones(new int[][]{{0, 0}, {0, 1}, {1, 0}, {1, 2}, {2, 1}, {2, 2}}), 5);
        check(removeStones(new int[][]{{0, 0}, {0, 2}, {1, 1}, {2, 0}, {2, 2}}), 3);
        check(removeStones(new int[][]{{0, 0}}), 0);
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
