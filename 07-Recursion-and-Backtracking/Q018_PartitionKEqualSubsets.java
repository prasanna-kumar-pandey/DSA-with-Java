/*
 * Problem   : Partition of a set intoK subsets with equal sum
 * Sheets    : Love Babbar 450 #271 (BackTracking)
 *
 * QUESTION
 * Can the array be partitioned into k subsets with equal sums?
 *
 * APPROACH
 * Target = total / k (must divide). Sort descending (big numbers first fail faster) and place each number into a bucket that still has room, backtracking. Skip buckets with the same current sum as a previous bucket (symmetry pruning).
 *
 * COMPLEXITY: Time O(k^n) worst, heavily pruned; Space O(n)
 *
 * Run: java Q018_PartitionKEqualSubsets.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q018_PartitionKEqualSubsets {
    static boolean place(int[] a, int i, int[] bucket, int target) {
        if (i == a.length) return true;
        Set<Integer> tried = new HashSet<>();
        for (int b = 0; b < bucket.length; b++) {
            if (bucket[b] + a[i] > target || !tried.add(bucket[b])) continue;
            bucket[b] += a[i];
            if (place(a, i + 1, bucket, target)) return true;
            bucket[b] -= a[i];
        }
        return false;
    }

    static boolean isKPartitionPossible(int[] arr, int k) {
        int total = Arrays.stream(arr).sum();
        if (total % k != 0) return false;
        int[] a = Arrays.stream(arr).boxed().sorted(Comparator.reverseOrder()).mapToInt(Integer::intValue).toArray();
        return place(a, 0, new int[k], total / k);
    }

    public static void main(String[] args) {
        check(isKPartitionPossible(new int[]{2, 1, 4, 5, 6}, 3), true);
        check(isKPartitionPossible(new int[]{2, 1, 5, 5, 6}, 3), false);
        check(isKPartitionPossible(new int[]{4, 3, 2, 3, 5, 2, 1}, 4), true);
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
