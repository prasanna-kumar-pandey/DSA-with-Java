/*
 * Problem   : Power Set
 * Sheets    : Striver A2Z #189 (Step 8.2: Interview Problems) · Love Babbar 450 #448 (Bit Manipulation)
 * Practice  : https://leetcode.com/problems/subsets/
 *
 * QUESTION
 * Generate the power set of a string or array using bit masks.
 *
 * APPROACH
 * Every number mask from 0 to 2ⁿ - 1 describes one subset: element i is included if bit i of mask is set.
 *
 * COMPLEXITY: Time O(2ⁿ · n), Space O(n) per subset
 *
 * Run: java Q013_PowerSetBitmask.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q013_PowerSetBitmask {
    static List<String> powerSet(String s) {
        int n = s.length();
        List<String> res = new ArrayList<>();
        for (int mask = 0; mask < (1 << n); mask++) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) if ((mask & (1 << i)) != 0) sb.append(s.charAt(i));
            res.add(sb.toString());
        }
        return res;
    }

    public static void main(String[] args) {
        check(powerSet("abc"), List.of("", "a", "b", "ab", "c", "ac", "bc", "abc"));
        List<String> sorted = new ArrayList<>(powerSet("abc"));
        Collections.sort(sorted);
        check(sorted, List.of("", "a", "ab", "abc", "ac", "b", "bc", "c"));
        check(powerSet("abcdefghij").size(), 1024);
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
