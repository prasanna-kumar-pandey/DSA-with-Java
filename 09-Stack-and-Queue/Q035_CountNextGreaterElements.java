/*
 * Problem   : Number of NGEs to the right
 * Sheets    : Striver A2Z #214 (Step 9.3: Monotonic Stack/Queue Problems [VVV. Imp])
 *
 * QUESTION
 * For each query index i, count how many elements to the right of i are strictly greater than a[i].
 *
 * APPROACH
 * Direct counting per query is O(n) each. For many queries over all indexes, process values from largest to smallest with a Fenwick tree over positions: when handling a[i], the tree already contains all greater values, so query the count of positions > i.
 *
 * COMPLEXITY: Per query O(n) directly; all indexes O(n log n) with a Fenwick tree
 *
 * Run: java Q035_CountNextGreaterElements.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q035_CountNextGreaterElements {
    static int countGreaterRight(int[] a, int i) {
        int c = 0;
        for (int j = i + 1; j < a.length; j++) if (a[j] > a[i]) c++;
        return c;
    }

    static int[] allCounts(int[] a) {
        int n = a.length;
        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;
        Arrays.sort(idx, (x, y) -> Integer.compare(a[y], a[x]));       // by value, largest first
        int[] bit = new int[n + 1], res = new int[n];
        for (int k = 0; k < n; ) {
            int j = k;
            while (j < n && a[idx[j]] == a[idx[k]]) j++;                  // equal values are not "greater"
            for (int t = k; t < j; t++) {
                int i = idx[t], total = 0, prefix = 0;
                for (int p = n; p > 0; p -= p & -p) total += bit[p];
                for (int p = i + 1; p > 0; p -= p & -p) prefix += bit[p];
                res[i] = total - prefix;
            }
            for (int t = k; t < j; t++) for (int p = idx[t] + 1; p <= n; p += p & -p) bit[p]++;
            k = j;
        }
        return res;
    }

    public static void main(String[] args) {
        int[] a = {3, 4, 2, 7, 5, 8, 10, 6};
        check(countGreaterRight(a, 0), 6);
        check(countGreaterRight(a, 5), 1);
        check(allCounts(a), new int[]{6, 5, 5, 2, 3, 1, 0, 0});
        Random r = new Random(1);
        for (int t = 0; t < 200; t++) {
            int[] b = r.ints(r.nextInt(20) + 1, 0, 10).toArray();
            int[] c = allCounts(b);
            for (int i = 0; i < b.length; i++) if (c[i] != countGreaterRight(b, i)) throw new AssertionError();
        }
        System.out.println("  200 random arrays match the direct count   [OK]");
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
