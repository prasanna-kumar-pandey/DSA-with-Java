/*
 * Problem   : find common elements In 3 sorted arrays
 * Sheets    : Love Babbar 450 #19 (Array)
 *
 * QUESTION
 * Return the elements common to three sorted arrays (each common value once).
 *
 * APPROACH
 * Three pointers: if all three values are equal record it (skip duplicates); otherwise advance the pointer with the smallest value.
 *
 * COMPLEXITY: Time O(n1 + n2 + n3), Space O(1) extra
 *
 * Run: java Q010_CommonInThreeSorted.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q010_CommonInThreeSorted {
    static List<Integer> commonElements(int[] a, int[] b, int[] c) {
        List<Integer> res = new ArrayList<>();
        int i = 0, j = 0, k = 0;
        while (i < a.length && j < b.length && k < c.length) {
            if (a[i] == b[j] && b[j] == c[k]) {
                if (res.isEmpty() || res.get(res.size() - 1) != a[i]) res.add(a[i]);
                i++; j++; k++;
            } else if (a[i] < b[j]) i++;
            else if (b[j] < c[k]) j++;
            else k++;
        }
        return res;
    }

    public static void main(String[] args) {
        check(commonElements(new int[]{1, 5, 10, 20, 40, 80}, new int[]{6, 7, 20, 80, 100}, new int[]{3, 4, 15, 20, 30, 70, 80, 120}), List.of(20, 80));
        check(commonElements(new int[]{3, 3, 3}, new int[]{3, 3, 3}, new int[]{3, 3, 3}), List.of(3));
        check(commonElements(new int[]{1, 2}, new int[]{3}, new int[]{4}), List.of());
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
