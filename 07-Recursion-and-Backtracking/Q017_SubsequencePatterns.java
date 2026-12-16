/*
 * Problem   : Learn All Patterns of Subsequences (Theory)
 * Sheets    : Striver A2Z #162 (Step 7.2: Subsequences Pattern)
 *
 * QUESTION
 * Learn the three variations of the subsequence pattern on one example — subsequences with sum K: (1) print all of them, (2) print only the first one, (3) count them.
 *
 * APPROACH
 * Same pick / not-pick tree in all three. (1) record at every leaf where sum == K. (2) return a boolean and stop the recursion as soon as a branch returns true. (3) return 1 / 0 from the leaf and return left + right.
 *
 * COMPLEXITY: Time O(2ⁿ), Space O(n)
 *
 * Run: java Q017_SubsequencePatterns.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q017_SubsequencePatterns {
    static void printAll(int[] a, int i, int sum, int k, List<Integer> cur, List<List<Integer>> out) {
        if (i == a.length) { if (sum == k) out.add(new ArrayList<>(cur)); return; }
        cur.add(a[i]);
        printAll(a, i + 1, sum + a[i], k, cur, out);
        cur.remove(cur.size() - 1);
        printAll(a, i + 1, sum, k, cur, out);
    }

    static boolean printFirst(int[] a, int i, int sum, int k, List<Integer> cur) {
        if (i == a.length) return sum == k;
        cur.add(a[i]);
        if (printFirst(a, i + 1, sum + a[i], k, cur)) return true;
        cur.remove(cur.size() - 1);
        return printFirst(a, i + 1, sum, k, cur);
    }

    static int count(int[] a, int i, int sum, int k) {
        if (i == a.length) return sum == k ? 1 : 0;
        return count(a, i + 1, sum + a[i], k) + count(a, i + 1, sum, k);
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 1};
        List<List<Integer>> all = new ArrayList<>();
        printAll(a, 0, 0, 2, new ArrayList<>(), all);
        check(all, List.of(List.of(1, 1), List.of(2)));
        List<Integer> first = new ArrayList<>();
        check(printFirst(a, 0, 0, 2, first), true);
        check(first, List.of(1, 1));
        check(count(a, 0, 0, 2), 2);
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
