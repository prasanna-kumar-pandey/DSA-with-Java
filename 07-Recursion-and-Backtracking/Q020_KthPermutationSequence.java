/*
 * Problem   : Find the K-th Permutation Sequence of first N natural numbers
 * Sheets    : Love Babbar 450 #272 (BackTracking)
 *
 * QUESTION
 * Return the k-th permutation (1-based, lexicographic) of 1..n.
 *
 * APPROACH
 * Factorial number system: with (n−1)! permutations per leading digit, the first digit is the ((k−1) / (n−1)!)-th remaining number; continue with k = (k−1) % (n−1)! + 1 on the remaining numbers.
 *
 * COMPLEXITY: Time O(n²), Space O(n)
 *
 * Run: java Q020_KthPermutationSequence.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q020_KthPermutationSequence {
    static String getPermutation(int n, int k) {
        List<Integer> nums = new ArrayList<>();
        int fact = 1;
        for (int i = 1; i <= n; i++) { nums.add(i); if (i < n) fact *= i; }
        k--;
        StringBuilder sb = new StringBuilder();
        for (int i = n - 1; ; i--) {
            sb.append(nums.remove(k / fact));
            if (nums.isEmpty()) break;
            k %= fact;
            fact /= i;
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        check(getPermutation(4, 9), "2314");
        check(getPermutation(3, 3), "213");
        check(getPermutation(1, 1), "1");
        check(getPermutation(3, 6), "321");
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
