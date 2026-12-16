/*
 * Problem   : Z-Function
 * Sheets    : Striver A2Z #450 (Step 18.1: Hard Problems)
 *
 * QUESTION
 * Compute the Z-array of a string and use it to find all occurrences of a pattern in a text.
 *
 * APPROACH
 * Maintain the window [l, r) of the rightmost prefix match found so far. Inside it, z[i] starts from min(r − i, z[i − l]); then extend by direct comparison. Every comparison moves r forward, so the total is linear. For search, positions in `pat + "$" + txt` with z == |pat| are matches.
 *
 * COMPLEXITY: Time O(n + m), Space O(n + m)
 *
 * Run: java Q005_ZFunction.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q005_ZFunction {
    static int[] zFunction(String s) {
        int n = s.length();
        int[] z = new int[n];
        for (int i = 1, l = 0, r = 0; i < n; i++) {
            if (i < r) z[i] = Math.min(r - i, z[i - l]);
            while (i + z[i] < n && s.charAt(z[i]) == s.charAt(i + z[i])) z[i]++;
            if (i + z[i] > r) { l = i; r = i + z[i]; }
        }
        return z;
    }

    static List<Integer> search(String pat, String txt) {
        int[] z = zFunction(pat + "$" + txt);
        List<Integer> res = new ArrayList<>();
        for (int i = pat.length() + 1; i < z.length; i++) if (z[i] == pat.length()) res.add(i - pat.length() - 1);
        return res;
    }

    public static void main(String[] args) {
        check(zFunction("aabxaab"), new int[]{0, 1, 0, 0, 3, 1, 0});
        check(search("aab", "baabaa"), List.of(1));
        check(search("aa", "aaaa"), List.of(0, 1, 2));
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
