/*
 * Problem   : Evaluate Boolean Expression to True|(DP-52)
 * Sheets    : Striver A2Z #434 (Step 16.8: MCM DP | Partition DP) · Love Babbar 450 #432 (Dynamic Programming)
 * Practice  : https://leetcode.com/problems/parsing-a-boolean-expression/
 *
 * QUESTION
 * An expression of T/F joined by &, | and ^: count the ways to parenthesise it so it evaluates to true (mod 1003 in the GFG version; here exact counts with long).
 *
 * APPROACH
 * For each sub-expression [i, j] keep (ways true, ways false). Split at each operator k and combine the left/right counts according to the operator's truth table.
 *
 * COMPLEXITY: Time O(n³), Space O(n²)
 *
 * Run: java Q083_BooleanParenthesization.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q083_BooleanParenthesization {
    static long countWays(String s) {
        int n = s.length();
        long[][] t = new long[n][n], f = new long[n][n];
        for (int i = 0; i < n; i += 2) { t[i][i] = s.charAt(i) == 'T' ? 1 : 0; f[i][i] = s.charAt(i) == 'F' ? 1 : 0; }
        for (int len = 3; len <= n; len += 2)
            for (int i = 0; i + len - 1 < n; i += 2) {
                int j = i + len - 1;
                for (int k = i + 1; k < j; k += 2) {
                    long lt = t[i][k - 1], lf = f[i][k - 1], rt = t[k + 1][j], rf = f[k + 1][j];
                    char op = s.charAt(k);
                    if (op == '&') { t[i][j] += lt * rt; f[i][j] += lt * rf + lf * rt + lf * rf; }
                    else if (op == '|') { t[i][j] += lt * rt + lt * rf + lf * rt; f[i][j] += lf * rf; }
                    else { t[i][j] += lt * rf + lf * rt; f[i][j] += lt * rt + lf * rf; }
                }
            }
        return t[0][n - 1];
    }

    public static void main(String[] args) {
        check(countWays("T|T&F^T"), 4L);
        check(countWays("T^F|F"), 2L);
        check(countWays("T"), 1L);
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
