/*
 * Problem   : Candy
 * Sheets    : Striver A2Z #268 (Step 12.2: Medium/Hard)
 * Practice  : https://leetcode.com/problems/candy/
 *
 * QUESTION
 * Children stand in a line with ratings. Each gets at least one candy; a child with a higher rating than a neighbour gets more than that neighbour. Minimise the total.
 *
 * APPROACH
 * Left pass: if rating rises, candy = left + 1. Right pass: if rating rises to the left, candy = max(candy, right + 1). Sum.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q021_Candy.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q021_Candy {
    static int candy(int[] r) {
        int n = r.length;
        int[] c = new int[n];
        Arrays.fill(c, 1);
        for (int i = 1; i < n; i++) if (r[i] > r[i - 1]) c[i] = c[i - 1] + 1;
        for (int i = n - 2; i >= 0; i--) if (r[i] > r[i + 1]) c[i] = Math.max(c[i], c[i + 1] + 1);
        return Arrays.stream(c).sum();
    }

    public static void main(String[] args) {
        check(candy(new int[]{1, 0, 2}), 5);
        check(candy(new int[]{1, 2, 2}), 4);
        check(candy(new int[]{1, 3, 4, 5, 2}), 11);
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
