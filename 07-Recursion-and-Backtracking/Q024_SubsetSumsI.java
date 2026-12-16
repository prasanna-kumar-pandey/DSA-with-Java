/*
 * Problem   : Subset Sum-I
 * Sheets    : Striver A2Z #167 (Step 7.2: Subsequences Pattern) · Love Babbar 450 #122 (Searching & Sorting)
 * Practice  : https://takeuforward.org/data-structure/subset-sum-sum-of-all-subsets/
 *
 * QUESTION
 * Return the sums of all 2ⁿ subsets of an array, sorted in increasing order.
 *
 * APPROACH
 * Pick / not-pick passing the running sum; add it at every leaf, then sort.
 *
 * COMPLEXITY: Time O(2ⁿ log 2ⁿ), Space O(2ⁿ)
 *
 * Run: java Q024_SubsetSumsI.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q024_SubsetSumsI {
    static void solve(int[] a, int i, int sum, List<Integer> out) {
        if (i == a.length) { out.add(sum); return; }
        solve(a, i + 1, sum + a[i], out);
        solve(a, i + 1, sum, out);
    }

    static List<Integer> subsetSums(int[] a) {
        List<Integer> out = new ArrayList<>();
        solve(a, 0, 0, out);
        Collections.sort(out);
        return out;
    }

    public static void main(String[] args) {
        check(subsetSums(new int[]{2, 3}), List.of(0, 2, 3, 5));
        check(subsetSums(new int[]{5, 2, 1}), List.of(0, 1, 2, 3, 5, 6, 7, 8));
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
