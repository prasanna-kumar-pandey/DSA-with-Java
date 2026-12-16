/*
 * Problem   : Kth smallest number again
 * Sheets    : Love Babbar 450 #110 (Searching & Sorting)
 *
 * QUESTION
 * (HackerEarth) N ranges [A, B] define the set of all integers lying in at least one range. Answer queries: the K-th smallest number of the set (or -1).
 *
 * APPROACH
 * Sort and merge overlapping ranges. For a query walk the merged ranges subtracting their sizes until K falls inside one (prefix counts + binary search for many queries).
 *
 * COMPLEXITY: Time O(N log N + Q log N), Space O(N)
 *
 * Run: java Q024_KthSmallestNumberAgain.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q024_KthSmallestNumberAgain {
    static long[] kthSmallest(long[][] ranges, long[] queries) {
        long[][] r = ranges.clone();
        Arrays.sort(r, Comparator.comparingLong(x -> x[0]));
        List<long[]> merged = new ArrayList<>();
        for (long[] x : r) {
            if (!merged.isEmpty() && x[0] <= merged.get(merged.size() - 1)[1] + 1) merged.get(merged.size() - 1)[1] = Math.max(merged.get(merged.size() - 1)[1], x[1]);
            else merged.add(new long[]{x[0], x[1]});
        }
        long[] pre = new long[merged.size() + 1];
        for (int i = 0; i < merged.size(); i++) pre[i + 1] = pre[i] + merged.get(i)[1] - merged.get(i)[0] + 1;
        long[] ans = new long[queries.length];
        for (int q = 0; q < queries.length; q++) {
            long k = queries[q];
            if (k < 1 || k > pre[merged.size()]) { ans[q] = -1; continue; }
            int lo = 0, hi = merged.size() - 1;
            while (lo < hi) { int mid = (lo + hi) >>> 1; if (pre[mid + 1] >= k) hi = mid; else lo = mid + 1; }
            ans[q] = merged.get(lo)[0] + (k - pre[lo]) - 1;
        }
        return ans;
    }

    public static void main(String[] args) {
        check(kthSmallest(new long[][]{{1, 5}}, new long[]{1, 3, 6}), new long[]{1, 3, -1});
        check(kthSmallest(new long[][]{{10, 12}, {1, 3}, {2, 5}}, new long[]{1, 5, 6, 8, 9}), new long[]{1, 5, 10, 12, -1});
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
