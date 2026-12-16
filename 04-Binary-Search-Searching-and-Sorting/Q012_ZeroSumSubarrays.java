/*
 * Problem   : print all subarrays with 0 sum
 * Sheets    : Love Babbar 450 #104 (Searching & Sorting)
 *
 * QUESTION
 * Print all subarrays with sum 0 (as [start, end] pairs).
 *
 * APPROACH
 * Prefix sums: a subarray (i, j] sums to 0 iff prefix[i] == prefix[j]. Map each prefix sum to the list of indexes where it occurred (with −1 for the empty prefix) and pair the current index with all earlier ones.
 *
 * COMPLEXITY: Time O(n + output), Space O(n)
 *
 * Run: java Q012_ZeroSumSubarrays.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q012_ZeroSumSubarrays {
    static List<int[]> zeroSumSubarrays(int[] a) {
        Map<Long, List<Integer>> seen = new HashMap<>();
        seen.put(0L, new ArrayList<>(List.of(-1)));
        List<int[]> out = new ArrayList<>();
        long sum = 0;
        for (int j = 0; j < a.length; j++) {
            sum += a[j];
            List<Integer> starts = seen.computeIfAbsent(sum, k -> new ArrayList<>());
            for (int i : starts) out.add(new int[]{i + 1, j});
            starts.add(j);
        }
        return out;
    }

    public static void main(String[] args) {
        int[] a = {6, 3, -1, -3, 4, -2, 2, 4, 6, -12, -7};
        List<int[]> res = zeroSumSubarrays(a);
        check(res.size(), 5);
        for (int[] p : res) { int s = 0; for (int i = p[0]; i <= p[1]; i++) s += a[i]; if (s != 0) throw new AssertionError(); }
        check(res.get(0), new int[]{2, 4});
        check(zeroSumSubarrays(new int[]{0, 0, 5, 5, 0, 0}).size(), 6);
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
