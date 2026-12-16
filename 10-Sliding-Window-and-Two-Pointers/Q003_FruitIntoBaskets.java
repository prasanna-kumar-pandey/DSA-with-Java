/*
 * Problem   : Fruit Into Baskets
 * Sheets    : Striver A2Z #231 (Step 10.1: Medium Problems)
 *
 * QUESTION
 * Trees in a row bear fruit types fruits[i]. With two baskets (each holds one type), pick from a contiguous run of trees; return the maximum number of fruits — the longest subarray with at most 2 distinct values.
 *
 * APPROACH
 * Sliding window with a count map; shrink while the map has more than 2 types.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q003_FruitIntoBaskets.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q003_FruitIntoBaskets {
    static int totalFruit(int[] f) {
        Map<Integer, Integer> cnt = new HashMap<>();
        int l = 0, best = 0;
        for (int r = 0; r < f.length; r++) {
            cnt.merge(f[r], 1, Integer::sum);
            while (cnt.size() > 2) {
                if (cnt.merge(f[l], -1, Integer::sum) == 0) cnt.remove(f[l]);
                l++;
            }
            best = Math.max(best, r - l + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        check(totalFruit(new int[]{1, 2, 1}), 3);
        check(totalFruit(new int[]{0, 1, 2, 2}), 3);
        check(totalFruit(new int[]{1, 2, 3, 2, 2}), 4);
        check(totalFruit(new int[]{3, 3, 3, 1, 2, 1, 1, 2, 3, 3, 4}), 5);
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
