/*
 * Problem   : Replace every element with the least greater element on its right
 * Sheets    : Love Babbar 450 #213 (Binary Search Trees)
 *
 * QUESTION
 * Replace every element by the least element greater than it on its right side (-1 if none).
 *
 * APPROACH
 * Scan from the right inserting values into a BST (here a TreeSet, a self-balancing BST); before inserting a[i], its inorder successor among the inserted values is `higher(a[i])`.
 *
 * COMPLEXITY: Time O(n log n), Space O(n)
 *
 * Run: java Q012_ReplaceLeastGreaterRight.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q012_ReplaceLeastGreaterRight {
    static int[] findLeastGreater(int[] a) {
        int[] res = new int[a.length];
        TreeSet<Integer> set = new TreeSet<>();
        for (int i = a.length - 1; i >= 0; i--) {
            Integer h = set.higher(a[i]);
            res[i] = h == null ? -1 : h;
            set.add(a[i]);
        }
        return res;
    }

    public static void main(String[] args) {
        check(findLeastGreater(new int[]{8, 58, 71, 18, 31, 32, 63, 92, 43, 3, 91, 93, 25, 80, 28}),
              new int[]{18, 63, 80, 25, 32, 43, 80, 93, 80, 25, 93, -1, 28, -1, -1});
        check(findLeastGreater(new int[]{2, 6, 9, 1, 3, 2}), new int[]{3, 9, -1, 2, -1, -1});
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
